import axios from 'axios'

const API_BASE_URL = (import.meta.env.VITE_API_URL || 'http://localhost:8080/api').replace(/\/$/, '') + '/'

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'multipart/form-data',
  },
})

export const analyzeResume = async (resumeFile, jobDescription) => {
  const formData = new FormData()
  formData.append('resume', resumeFile)
  formData.append('jobDescription', jobDescription)

  try {
    const response = await api.post('analyze', formData)
    return response.data
  } catch (error) {
    throw new Error(error.response?.data?.message || 'Failed to analyze resume')
  }
}

export const generateCoverLetter = async (resumeData, jobDescription) => {
  const formData = new FormData()
  
  if (typeof resumeData === 'string') {
    formData.append('resumeText', resumeData)
  } else {
    formData.append('resume', resumeData)
  }
  
  formData.append('jobDescription', jobDescription)

  try {
    const response = await api.post('cover-letter', formData)
    return response.data
  } catch (error) {
    throw new Error(error.response?.data?.message || 'Failed to generate cover letter')
  }
}

export const rewriteResume = async (resumeFile, jobDescription) => {
  const formData = new FormData()
  formData.append('resume', resumeFile)
  formData.append('jobDescription', jobDescription)

  try {
    const response = await api.post('rewrite', formData)
    return response.data
  } catch (error) {
    throw new Error(error.response?.data?.message || 'Failed to rewrite resume')
  }
}

export default api
