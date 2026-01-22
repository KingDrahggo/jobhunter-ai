# JobHunter AI - Deployment Guide 🚀

## Deploy to Render (Free Tier)

### Prerequisites
- GitHub account with your code pushed
- Render account (sign up at https://render.com)

### Option 1: One-Click Deploy (Recommended)

1. **Go to Render Dashboard:** https://dashboard.render.com
2. **Click "New" → "Blueprint"**
3. **Connect your GitHub repository:** `KingDrahggo/jobhunter-ai`
4. **Render will auto-detect `render.yaml`** and create both services
5. **Set environment variable:**
   - Service: `jobhunter-api`
   - Key: `GEMINI_API_KEY`
   - Value: `AIzaSyD9qv6wOX_kFpIxwLrgd2n8oPg-ae89Tig` (or your key)
6. **Click "Apply"** - Render will build and deploy both services!

### Option 2: Manual Deploy

#### Backend (Spring Boot API)
1. Click **"New" → "Web Service"**
2. Connect GitHub repo: `KingDrahggo/jobhunter-ai`
3. Configure:
   - **Name:** `jobhunter-api`
   - **Region:** Oregon (US West)
   - **Branch:** `main`
   - **Root Directory:** `jobhunter-api`
   - **Runtime:** Java
   - **Build Command:** `mvn clean package -DskipTests`
   - **Start Command:** `java -jar target/jobhunter-api-1.0.0.jar`
4. **Environment Variables:**
   - `PORT` = `8080`
   - `GEMINI_API_KEY` = `your-api-key`
5. Click **"Create Web Service"**

#### Frontend (React App)
1. Click **"New" → "Static Site"**
2. Connect GitHub repo: `KingDrahggo/jobhunter-ai`
3. Configure:
   - **Name:** `jobhunter-web`
   - **Branch:** `main`
   - **Root Directory:** `jobhunter-web`
   - **Build Command:** `npm install && npm run build`
   - **Publish Directory:** `dist`
4. **Environment Variables:**
   - `VITE_API_URL` = `https://jobhunter-api.onrender.com/api` (use your backend URL)
5. Click **"Create Static Site"**

### After Deployment

Your app will be live at:
- **Frontend:** `https://jobhunter-web.onrender.com`
- **Backend API:** `https://jobhunter-api.onrender.com`

### Important Notes

⚠️ **Free Tier Limitations:**
- Services spin down after 15 minutes of inactivity
- First request after spin-down takes ~30 seconds
- 750 hours/month free (enough for one service 24/7)

💡 **Tips:**
- Use the Blueprint (render.yaml) for easiest deployment
- Backend and frontend auto-link via environment variables
- CORS is already configured for cross-origin requests
- Health check endpoint keeps backend alive: `/api/health`

### Updating Your Deployment

Push to GitHub and Render auto-deploys:
```bash
git add .
git commit -m "Update feature"
git push
```

Render will automatically rebuild and redeploy! 🎉

### Troubleshooting

**Backend won't start?**
- Check logs in Render dashboard
- Verify Java 17 is being used
- Ensure `pom.xml` has correct artifact name

**Frontend can't connect to backend?**
- Verify `VITE_API_URL` environment variable
- Check CORS settings in backend
- Ensure backend is running (check health endpoint)

**Build fails?**
- Check build logs for specific errors
- Verify all dependencies in `pom.xml` and `package.json`
- Try building locally first

### Cost Optimization

**Free Tier Strategy:**
- Deploy backend on Render Free (750 hrs/month)
- Deploy frontend on Render Static (unlimited)
- Total cost: **$0/month** ✅

**Upgrade Path:**
- Render Starter: $7/month (no spin-down, better performance)
- Render Standard: $25/month (autoscaling, more resources)

---

**Your app is production-ready!** 🚀
