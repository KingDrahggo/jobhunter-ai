# JobHunter AI - Local Development Setup

## Running Locally with API Key

I've set up your API key in local configuration files that are gitignored (safe and won't be pushed to GitHub).

### Backend Setup

The API key is configured in:
- `jobhunter-api/src/main/resources/application-local.properties` (gitignored)

**To run the backend:**
```bash
cd jobhunter-api
mvn spring-boot:run
```

Spring Boot will automatically load `application-local.properties` which contains your API key.

### Alternative: Set Environment Variable

If you prefer environment variables:

**Windows PowerShell:**
```powershell
$env:GEMINI_API_KEY="AIzaSyD9qv6wOX_kFpIxwLrgd2n8oPg-ae89Tig"
cd jobhunter-api
mvn spring-boot:run
```

**Windows CMD:**
```cmd
set GEMINI_API_KEY=AIzaSyD9qv6wOX_kFpIxwLrgd2n8oPg-ae89Tig
cd jobhunter-api
mvn spring-boot:run
```

### For Render Deployment

When deploying to Render, add the environment variable in the dashboard:
- **Key:** `GEMINI_API_KEY`
- **Value:** `AIzaSyD9qv6wOX_kFpIxwLrgd2n8oPg-ae89Tig`

### Note on Smart Mock AI

The app works perfectly without the Gemini API key thanks to the Smart Mock AI system. The key is optional but will use real AI if available.

---

**Your local development is now configured!** ✅
