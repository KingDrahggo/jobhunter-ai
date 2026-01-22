import { useState } from 'react'
import './ResumeRewriter.css'

function ResumeRewriter({ originalResume, rewrittenResume, onAccept, onCancel }) {
    const [activeTab, setActiveTab] = useState('rewritten') // 'original' or 'rewritten'

    return (
        <div className="resume-rewriter-overlay">
            <div className="resume-rewriter-modal">
                <div className="rewriter-header">
                    <h2>✨ AI Resume Rewriter</h2>
                    <div className="tab-switcher">
                        <button
                            className={`tab-btn ${activeTab === 'original' ? 'active' : ''}`}
                            onClick={() => setActiveTab('original')}
                        >
                            Original
                        </button>
                        <button
                            className={`tab-btn ${activeTab === 'rewritten' ? 'active' : ''}`}
                            onClick={() => setActiveTab('rewritten')}
                        >
                            ✨ Improved
                        </button>
                    </div>
                </div>

                <div className="rewriter-content">
                    {activeTab === 'original' ? (
                        <div className="resume-display original">
                            <pre>{originalResume}</pre>
                        </div>
                    ) : (
                        <div className="resume-display rewritten">
                            <pre>{rewrittenResume}</pre>
                        </div>
                    )}
                </div>

                <div className="rewriter-footer">
                    <div className="upgrade-teaser">
                        <span>🔒 Upgrade to PRO to export as PDF</span>
                    </div>
                    <div className="actions">
                        <button className="btn btn-secondary" onClick={onCancel}>
                            Discard
                        </button>
                        <button className="btn btn-primary" onClick={onAccept}>
                            Copy to Clipboard
                        </button>
                    </div>
                </div>
            </div>
        </div>
    )
}

export default ResumeRewriter
