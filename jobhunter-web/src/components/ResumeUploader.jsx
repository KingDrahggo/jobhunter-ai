import { useState } from 'react'
import './ResumeUploader.css'

function ResumeUploader({ onFileSelect, selectedFile }) {
    const [dragActive, setDragActive] = useState(false)

    const handleDrag = (e) => {
        e.preventDefault()
        e.stopPropagation()
        if (e.type === 'dragenter' || e.type === 'dragover') {
            setDragActive(true)
        } else if (e.type === 'dragleave') {
            setDragActive(false)
        }
    }

    const handleDrop = (e) => {
        e.preventDefault()
        e.stopPropagation()
        setDragActive(false)

        if (e.dataTransfer.files && e.dataTransfer.files[0]) {
            handleFile(e.dataTransfer.files[0])
        }
    }

    const handleChange = (e) => {
        e.preventDefault()
        if (e.target.files && e.target.files[0]) {
            handleFile(e.target.files[0])
        }
    }

    const handleFile = (file) => {
        const validTypes = ['application/pdf', 'application/vnd.openxmlformats-officedocument.wordprocessingml.document']
        if (!validTypes.includes(file.type)) {
            alert('Please upload a PDF or DOCX file')
            return
        }
        onFileSelect(file)
    }

    return (
        <div className="uploader-section">
            <h2>Step 1: Upload Your Resume</h2>
            <p className="section-description">Upload your resume in PDF or DOCX format</p>

            <div
                className={`upload-zone ${dragActive ? 'drag-active' : ''} ${selectedFile ? 'has-file' : ''}`}
                onDragEnter={handleDrag}
                onDragLeave={handleDrag}
                onDragOver={handleDrag}
                onDrop={handleDrop}
            >
                <input
                    type="file"
                    id="resume-upload"
                    className="file-input"
                    accept=".pdf,.docx"
                    onChange={handleChange}
                />

                {selectedFile ? (
                    <div className="file-selected">
                        <div className="file-icon">📄</div>
                        <div className="file-info">
                            <p className="file-name">{selectedFile.name}</p>
                            <p className="file-size">{(selectedFile.size / 1024).toFixed(2)} KB</p>
                        </div>
                        <label htmlFor="resume-upload" className="btn btn-secondary change-file-btn">
                            Change File
                        </label>
                    </div>
                ) : (
                    <label htmlFor="resume-upload" className="upload-prompt">
                        <div className="upload-icon">📁</div>
                        <p className="upload-text">
                            <span className="highlight">Click to upload</span> or drag and drop
                        </p>
                        <p className="upload-hint">PDF or DOCX (Max 10MB)</p>
                    </label>
                )}
            </div>
        </div>
    )
}

export default ResumeUploader
