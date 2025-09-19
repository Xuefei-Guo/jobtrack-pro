import { useState, useCallback } from 'react'
import { listJobs, createJob, updateJob, deleteJob } from '../api'
import type { Job, CreateJobRequest, UpdateJobRequest } from '../types'

export interface UseJobsReturn {
  jobs: Job[]
  loading: boolean
  error: string
  actionLoading: number | null
  loadJobs: (keyword?: string) => Promise<void>
  createNewJob: (job: CreateJobRequest) => Promise<void>
  updateJobStatus: (job: Job, status: Job['status']) => Promise<void>
  deleteJobById: (id: number) => Promise<void>
  clearError: () => void
}

export const useJobs = (): UseJobsReturn => {
  const [jobs, setJobs] = useState<Job[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string>('')
  const [actionLoading, setActionLoading] = useState<number | null>(null)

  const clearError = useCallback(() => {
    setError('')
  }, [])

  const loadJobs = useCallback(async (keyword = '') => {
    try {
      setLoading(true)
      setError('')
      const response = await listJobs(keyword)
      setJobs(response.data.content)
    } catch (err) {
      console.error('Failed to load jobs:', err)
      setError('Failed to load job information, please try again')
    } finally {
      setLoading(false)
    }
  }, [])

  const createNewJob = useCallback(async (jobData: CreateJobRequest) => {
    try {
      await createJob(jobData)
      // Reload jobs after creation
      await loadJobs()
    } catch (err) {
      console.error('Failed to create job:', err)
      throw new Error('Failed to create job position')
    }
  }, [loadJobs])

  const updateJobStatus = useCallback(async (job: Job, status: Job['status']) => {
    try {
      setActionLoading(job.id)
      const updateData: UpdateJobRequest = { ...job, status }
      await updateJob(job.id, updateData)
      
      // Optimistic update
      setJobs(prev => prev.map(item => 
        item.id === job.id ? { ...item, status } : item
      ))
    } catch (err) {
      console.error('Failed to update job:', err)
      setError('Failed to update status')
      // Reload to get correct state
      await loadJobs()
    } finally {
      setActionLoading(null)
    }
  }, [loadJobs])

  const deleteJobById = useCallback(async (id: number) => {
    try {
      setActionLoading(id)
      await deleteJob(id)
      
      // Optimistic update
      setJobs(prev => prev.filter(job => job.id !== id))
    } catch (err) {
      console.error('Failed to delete job:', err)
      setError('Failed to delete')
      // Reload to get correct state
      await loadJobs()
    } finally {
      setActionLoading(null)
    }
  }, [loadJobs])

  return {
    jobs,
    loading,
    error,
    actionLoading,
    loadJobs,
    createNewJob,
    updateJobStatus,
    deleteJobById,
    clearError
  }
}