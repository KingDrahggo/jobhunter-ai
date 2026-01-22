import { useState } from 'react'
import './CoverLetterDisplay.css'

function CoverLetterDisplay({ coverLetter }) {
    const [copied, setCopied] = useState(false)

    const handleCopy = () => {
        navigator.clipboard.writeText(coverLetter.text || coverLetter)
        setCopied(true)
        setTimeout(() => setCopied(false), 2000)
    }

    return (
        <div className="cover-letter-section">
            <h2>Your Tailored Cover Letter</h2>
            <p className="section-description">
                AI-generated cover letter based on your resume and the job description
            </p>

            <div className="cover-letter-card card">
                <div className="cover-letter-header">
                    <h3>Cover Letter</h3>
                    <button
                        className={`btn ${copied ? 'btn-success' : 'btn-secondary'}`}
                        onClick={handleCopy}
                    >
                        {copied ? '✓ Copied!' : '📋 Copy to Clipboard'}
                    </button>
                </div>

                <div className="cover-letter-content">
                    <pre>{coverLetter.text || coverLetter}</pre>
                </div>
            </div>

            <div className="tips-card card">
                <h3>💡 Tips</h3>
                <ul>
                    <li>Review and personalize the cover letter before sending</li>
                    <li>Add specific examples from your experience</li>
                    <li>Adjust the tone to match the company culture</li>
                    <li>Proofread for any errors or inconsistencies</li>
                </ul>
            </div>
        </div>
    )
}

export default CoverLetterDisplay
