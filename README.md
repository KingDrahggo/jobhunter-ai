# JobHunter AI 🎯

A full-stack SaaS application that helps job seekers optimize their resumes for Applicant Tracking Systems (ATS) using AI-powered analysis and rewriting.

## 🚀 Features

- **ATS Resume Analysis** - Get a match score and identify missing keywords
- **AI Resume Rewriter** - Automatically enhance your resume to match job descriptions
- **Cover Letter Generator** - Create personalized cover letters based on your resume
- **Token System** - Freemium model with credit-based usage (5 free credits)
- **Smart Mock AI** - Intelligent fallback system that works without external API dependencies

## 🛠️ Tech Stack

### Backend
- **Java 17** with **Spring Boot 3.2.2**
- **Maven** for dependency management
- **Spring DevTools** for hot reloading
- PDF/DOCX parsing with Apache PDFBox & POI
- RESTful API architecture

### Frontend
- **React 18** with **Vite**
- **Axios** for API communication
- Modern CSS with design tokens
- Responsive design with mobile support

## 📁 Project Structure

```
javaspring/
├── jobhunter-api/          # Spring Boot backend
│   ├── src/main/java/
│   │   └── com/jobhunter/
│   │       ├── controller/  # REST endpoints
│   │       ├── service/     # Business logic & AI integration
│   │       ├── model/       # Data models
│   │       └── config/      # Configuration
│   └── pom.xml
└── jobhunter-web/          # React frontend
    ├── src/
    │   ├── components/      # React components
    │   ├── services/        # API client
    │   └── App.jsx
    └── package.json
```

## 🏃 Running Locally

### Prerequisites
- Java 17+
- Node.js 18+
- Maven 3.6+

### Backend
```bash
cd jobhunter-api
mvn spring-boot:run
```
Server runs on `http://localhost:8080`

### Frontend
```bash
cd jobhunter-web
npm install
npm run dev
```
App runs on `http://localhost:5173`

## 🎨 Key Features Explained

### Smart Mock AI System
The application includes an intelligent fallback system that:
- Parses actual resume content (name, experience, skills, education)
- Extracts keywords from job descriptions
- Generates personalized resume rewrites
- Creates custom cover letters
- Works 100% offline without external API calls

### Token System
- Users start with 5 free credits
- Each analysis or rewrite costs 1 credit
- Simulates a freemium SaaS model
- Easily extendable to real payment integration

## 🔧 Configuration

### API Key (Optional)
If you want to use Google Gemini AI instead of the Smart Mock system:

1. Get an API key from [Google AI Studio](https://aistudio.google.com/apikey)
2. Update `jobhunter-api/src/main/resources/application.properties`:
```properties
gemini.api.key=YOUR_API_KEY_HERE
```

## 📝 API Endpoints

- `POST /api/analyze` - Analyze resume against job description
- `POST /api/rewrite` - Rewrite resume with AI enhancement
- `POST /api/cover-letter` - Generate personalized cover letter
- `GET /api/health` - Health check endpoint

## 🎯 Future Enhancements

- [ ] User authentication & accounts
- [ ] Resume history & saved analyses
- [ ] PDF export for rewritten resumes
- [ ] Payment integration (Stripe)
- [ ] Email delivery of results
- [ ] LinkedIn profile optimization
- [ ] Interview preparation tips

## 📄 License

MIT License - feel free to use this for your portfolio or commercial projects!

## 👨‍💻 Author

Built as a full-stack portfolio project demonstrating:
- Spring Boot REST API development
- React frontend with modern hooks
- AI integration (with graceful fallbacks)
- SaaS business model implementation
- Clean architecture & separation of concerns

---

**Note:** This project uses a Smart Mock AI system for demo purposes. In production, you can integrate with Google Gemini, OpenAI, or other AI providers.
