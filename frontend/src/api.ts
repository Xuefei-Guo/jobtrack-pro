import axios, { AxiosResponse } from 'axios'
import type { Job, PageResp, CreateJobRequest, UpdateJobRequest, StatsResponse } from './types'

export const http = axios.create({ 
  baseURL: '/api', 
  withCredentials: true,
  timeout: 10000 // 10 second timeout
})

// Add response interceptor for error handling
http.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response) {
      // Server responded with error status
      console.error('API Error:', error.response.data)
    } else if (error.request) {
      // Request was made but no response received
      console.error('Network Error:', error.message)
    } else {
      // Something happened in setting up the request
      console.error('Request Error:', error.message)
    }
    return Promise.reject(error instanceof Error ? error : new Error(String(error)))
  }
)

export const listJobs = (kw = '', page = 0, size = 10): Promise<AxiosResponse<PageResp<Job>>> => 
  http.get('/jobs', { params: { kw, page, size } })

export const rangeJobs = (start: string, end: string, page = 0, size = 10): Promise<AxiosResponse<PageResp<Job>>> => 
  http.get('/jobs/range', { params: { start, end, page, size } })

export const createJob = (job: CreateJobRequest): Promise<AxiosResponse<Job>> => 
  http.post('/jobs', job)

export const updateJob = (id: number, job: UpdateJobRequest): Promise<AxiosResponse<Job>> => 
  http.put(`/jobs/${id}`, job)

export const deleteJob = (id: number): Promise<AxiosResponse<void>> => 
  http.delete(`/jobs/${id}`)

export const statusStats = (): Promise<AxiosResponse<StatsResponse>> => 
  http.get('/stats/status')
