import { useState } from 'react'
import Header from './components/Header'
import ResumeUploader from './components/ResumeUploader'
import JobDescriptionInput from './components/JobDescriptionInput'
import AnalysisResults from './components/AnalysisResults'
import LoadingSpinner from './components/LoadingSpinner'
import CoverLetterDisplay from './components/CoverLetterDisplay'
import ResumeRewriter from './components/ResumeRewriter'
import { analyzeResume, generateCoverLetter, rewriteResume } from './services/api'
import './App.css'

function App() {
  const [step, setStep] = useState(1)
  const [resumeFile, setResumeFile] = useState(null)
  const [jobDescription, setJobDescription] = useState('')
  const [analysisResults, setAnalysisResults] = useState(null)
  const [coverLetter, setCoverLetter] = useState('')
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  // SaaS Features State
  const [tokens, setTokens] = useState(5)
  const [isRewriting, setIsRewriting] = useState(false)
  const [rewrittenResume, setRewrittenResume] = useState(null)
  const [showRewriter, setShowRewriter] = useState(false)

  const handleFileSelect = (file) => {
    setResumeFile(file)
    setStep(2)
    setError(null)
  }

  const handleAnalysis = async () => {
    if (!resumeFile || !jobDescription) {
      setError('Please provide both resume and job description')
      return
    }

    if (tokens <= 0) {
      alert("Out of credits! 😱 Please upgrade to Premium.")
      return
    }

    setLoading(true)
    setError(null)

    try {
      // Deduct token for analysis
      setTokens(prev => prev - 1)
      const results = await analyzeResume(resumeFile, jobDescription)
      setAnalysisResults({ ...results, onRewrite: handleRewrite })
      setStep(3)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  const handleRewrite = async () => {
    if (tokens <= 0) {
      alert("Out of credits! 😱 Please upgrade to Premium.")
      return
    }

    setIsRewriting(true)
    try {
      // Deduct token for rewrite
      setTokens(prev => prev - 1)
      const result = await rewriteResume(resumeFile, jobDescription)
      setRewrittenResume(result.text)
      setShowRewriter(true)
    } catch (err) {
      setError(err.message)
    } finally {
      setIsRewriting(false)
    }
  }

  const handleCoverLetter = async () => {
    setLoading(true)
    setError(null)

    try {
      // Use rewritten resume if available, otherwise original file
      const sourceData = rewrittenResume || resumeFile
      const response = await generateCoverLetter(sourceData, jobDescription)
      setCoverLetter(response.text)  // Backend returns { text: "..." }
      setStep(4)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="app">
      <Header tokens={tokens} />

      <main className="main-content">
        {step === 1 && (
          <ResumeUploader
            onFileSelect={handleFileSelect}
            selectedFile={resumeFile}
          />
        )}

        {step === 2 && (
          <JobDescriptionInput
            value={jobDescription}
            onChange={setJobDescription}
            onSubmit={handleAnalysis}
            onBack={() => setStep(1)}
            loading={loading}
          />
        )}

        {loading && <LoadingSpinner message={isRewriting ? "Rewriting your resume..." : "Analyzing your resume..."} />}

        {error && (
          <div className="error-message">
            {error}
            <button onClick={() => setError(null)}>Dismiss</button>
          </div>
        )}

        {!loading && step === 3 && analysisResults && (
          <>
            <AnalysisResults results={analysisResults} />
            <div className="actions-bar">
              <button className="btn btn-secondary" onClick={() => setStep(2)}>
                Back
              </button>
              <button className="btn btn-primary" onClick={handleRewrite}>
                ✨ Rewrite with AI
              </button>
              <button className="btn btn-primary" onClick={handleCoverLetter}>
                Generate Cover Letter
              </button>
            </div>
          </>
        )}

        {!loading && step === 4 && (
          <div className="cover-letter-section">
            <CoverLetterDisplay coverLetter={coverLetter} />
            <button className="btn btn-secondary" onClick={() => setStep(3)}>
              Back to Results
            </button>
          </div>
        )}

        {showRewriter && (
          <ResumeRewriter
            originalResume={"(Original resume text would be extracted here used OCR...)"}
            rewrittenResume={rewrittenResume}
            onAccept={() => {
              navigator.clipboard.writeText(rewrittenResume)
              setShowRewriter(false)
              alert("Rewritten resume copied to clipboard!")
            }}
            onCancel={() => setShowRewriter(false)}
          />
        )}
      </main>
    </div>
  )
}

export default App
