import './JobDescriptionInput.css'

function JobDescriptionInput({ value, onChange, onSubmit, onBack, loading }) {
    const charCount = value.length
    const maxChars = 5000

    return (
        <div className="job-input-section">
            <h2>Step 2: Paste the Job Description</h2>
            <p className="section-description">
                Copy and paste the full job posting you're applying for
            </p>

            <div className="input-wrapper">
                <textarea
                    className="input job-textarea"
                    placeholder="Paste the job description here...

Example:
We are looking for a Senior Software Engineer with 5+ years of experience in Java, Spring Boot, and React. The ideal candidate will have strong problem-solving skills and experience with cloud platforms like AWS..."
                    value={value}
                    onChange={(e) => onChange(e.target.value)}
                    maxLength={maxChars}
                />
                <div className="char-counter">
                    <span className={charCount > maxChars * 0.9 ? 'warning' : ''}>
                        {charCount} / {maxChars}
                    </span>
                </div>
            </div>

            <div className="button-group">
                <button
                    className="btn btn-secondary"
                    onClick={onBack}
                    disabled={loading}
                >
                    ← Back
                </button>
                <button
                    className="btn btn-primary"
                    onClick={onSubmit}
                    disabled={!value.trim() || loading}
                >
                    {loading ? 'Analyzing...' : 'Analyze Resume'}
                </button>
            </div>
        </div>
    )
}

export default JobDescriptionInput
