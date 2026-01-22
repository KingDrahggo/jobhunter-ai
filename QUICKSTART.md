# Quick Start Guide

## You're almost ready to run JobHunter AI! 🚀

### What You Need

1. **Gemini API Key** (free)
   - Go to: https://ai.google.dev/
   - Click "Get API key in Google AI Studio"
   - Create a new API key
   - Copy it

### Setup (5 minutes)

#### Backend
```bash
cd jobhunter-api

# Add your API key
echo "GEMINI_API_KEY=paste-your-key-here" > .env

# Start the server
mvn spring-boot:run
```

#### Frontend (in a new terminal)
```bash
cd jobhunter-web

# Create config
echo "VITE_API_URL=http://localhost:8080/api" > .env

# Start the app
npm run dev
```

### Open the App

Visit: **http://localhost:5173**

### Test It

1. Upload a resume (PDF or DOCX)
2. Paste a job description
3. Click "Analyze Resume"
4. View your ATS score and suggestions!

---

**Need help?** Check the full [README.md](file:///c:/Users/gregr/OneDrive/Desktop/coding/portfolio-projects/javaspring/README.md) or [walkthrough.md](file:///C:/Users/gregr/.gemini/antigravity/brain/eac20a2a-bd0b-4987-9fea-f5217181f019/walkthrough.md)
