import './Header.css'

function Header({ tokens }) {
    return (
        <header className="header">
            <div className="container">
                <div className="header-content">
                    <div className="logo-container">
                        <h1 className="logo">
                            <span className="gradient-text">JobHunter</span> AI
                        </h1>
                        <p className="tagline">Beat the ATS. Land the Interview.</p>
                    </div>
                    {tokens !== undefined && (
                        <div className="tokens-display">
                            <span className="token-icon">🪙</span>
                            <span className="token-count">{tokens} Credits</span>
                            <button className="btn-buy-tokens" onClick={() => alert('Development Mode: Unlimited credits!')}>+</button>
                        </div>
                    )}
                </div>
            </div>
        </header>
    )
}

export default Header
