import './AnalysisResults.css'

function AnalysisResults({ results }) {
    const { matchScore, missingKeywords, suggestions } = results

    return (
        <div className="results-section">
            <h2>ATS Analysis Results</h2>

            <div className="score-card card">
                <div className="score-circle">
                    <svg viewBox="0 0 100 100" className="progress-ring">
                        <circle
                            className="progress-ring-bg"
                            cx="50"
                            cy="50"
                            r="45"
                        />
                        <circle
                            className="progress-ring-fill"
                            cx="50"
                            cy="50"
                            r="45"
                            style={{
                                strokeDasharray: `${matchScore * 2.827}, 282.7`,
                            }}
                        />
                    </svg>
                    <div className="score-text">
                        <span className="score-number">{matchScore}%</span>
                        <span className="score-label">Match</span>
                    </div>
                </div>
                <p className="score-description">
                    {matchScore >= 80
                        ? '🎉 Excellent match! Your resume aligns well with this job.'
                        : matchScore >= 60
                            ? '👍 Good match, but there\'s room for improvement.'
                            : '⚠️ Low match. Consider adding more relevant keywords.'}
                </p>
            </div>

            {missingKeywords && missingKeywords.length > 0 && (
                <div className="keywords-card card">
                    <h3>Missing Keywords</h3>
                    <p className="card-description">Add these keywords to improve your ATS score:</p>
                    <div className="keywords-grid">
                        {missingKeywords.map((keyword, index) => (
                            <span key={index} className="keyword-tag">
                                {keyword}
                            </span>
                        ))}
                    </div>
                </div>
            )}

            {suggestions && suggestions.length > 0 && (
                <div className="suggestions-card card">
                    <h3>Improvement Suggestions</h3>
                    <ul className="suggestions-list">
                        {suggestions.map((suggestion, index) => (
                            <li key={index}>{suggestion}</li>
                        ))}
                    </ul>
                </div>
            )}
        </div>
    )
}

export default AnalysisResults
