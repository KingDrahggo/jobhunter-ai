# JobHunter AI

An AI-powered resume analyzer and cover letter generator built with Spring Boot and React. Helps job seekers beat Applicant Tracking Systems (ATS) by analyzing resume-job matches and generating tailored cover letters using Google's Gemini AI.

## Features

- 📄 **Resume Upload**: Drag-and-drop PDF or DOCX resume files
- 🎯 **ATS Analysis**: AI-powered matching score and keyword analysis
- 💡 **Smart Suggestions**: Personalized recommendations to improve your resume
- ✍️ **Cover Letter Generation**: AI-generated tailored cover letters
- 🎨 **Modern UI**: Dark theme with smooth animations

## Tech Stack

### Backend
- Java 17
- Spring Boot 3.2.2
- Google Gemini AI API
- Apache PDFBox & POI (document parsing)
- Maven

### Frontend
- React 18
- Vite
- Axios
- Vanilla CSS (custom design system)

## Prerequisites

- Java JDK 17+
- Maven 3.9+
- Node.js 20+
- Gemini API Key ([Get one here](https://ai.google.dev/))

## Setup Instructions

### 1. Backend Setup

```bash
cd jobhunter-api

# Create .env file with your Gemini API key
echo "GEMINI_API_KEY=your-api-key-here" > .env

# Build and run
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 2. Frontend Setup

```bash
cd jobhunter-web

# Install dependencies
npm install

# Create .env file
echo "VITE_API_URL=http://localhost:8080/api" > .env

# Run development server
npm run dev
```

The frontend will start on `http://localhost:5173`

## Usage

1. **Upload Resume**: Drag and drop your resume (PDF or DOCX)
2. **Paste Job Description**: Copy the full job posting
3. **Analyze**: Get ATS match score, missing keywords, and suggestions
4. **Generate Cover Letter**: Create a tailored cover letter with one click

## API Endpoints

- `POST /api/analyze` - Analyze resume against job description
- `POST /api/cover-letter` - Generate cover letter
- `GET /api/health` - Health check

## Project Structure

```
javaspring/
├── jobhunter-api/          # Spring Boot backend
│   ├── src/main/java/com/jobhunter/
│   │   ├── config/         # Configuration classes
│   │   ├── controller/     # REST controllers
│   │   ├── model/          # DTOs
│   │   ├── service/        # Business logic
│   │   └── JobHunterApplication.java
│   └── pom.xml
│
└── jobhunter-web/          # React frontend
    ├── src/
    │   ├── components/     # React components
    │   ├── services/       # API client
    │   ├── App.jsx
    │   └── index.css       # Design system
    └── package.json
```

## License

MIT

## Author

Built as a portfolio project to demonstrate Java Spring Boot + React + AI integration skills.
