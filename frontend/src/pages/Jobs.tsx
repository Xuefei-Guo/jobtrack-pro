import { useEffect, useState } from 'react'
import { Button, TextField, Stack, Paper, CircularProgress, Alert, Typography, Box } from '@mui/material'
import CreateJobDialog from '../components/CreateJobDialog'
import { validateKeyword } from '../utils/validation'
import { useJobs } from '../hooks/useJobs'
import type { CreateJobRequest } from '../types'

export default function Jobs(){
  const [kw, setKw] = useState('')
  const [dialogOpen, setDialogOpen] = useState(false)
  const [keywordError, setKeywordError] = useState<string>('')
  
  const {
    jobs,
    loading,
    error,
    actionLoading,
    loadJobs,
    createNewJob,
    updateJobStatus,
    deleteJobById,
    clearError
  } = useJobs()

  const handleSearch = () => {
    const validationError = validateKeyword(kw)
    if (validationError) {
      setKeywordError(validationError)
      return
    }
    setKeywordError('')
    loadJobs(kw)
  }

  const handleKeywordChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    setKw(event.target.value)
    if (keywordError) {
      setKeywordError('')
    }
  }

  const handleCreateJob = async (jobData: CreateJobRequest) => {
    await createNewJob(jobData)
  }

  const handleUpdateStatus = async (job: typeof jobs[0]) => {
    await updateJobStatus(job, 'APPLIED')
  }

  const handleDelete = async (jobId: number) => {
    await deleteJobById(jobId)
  }

  // Load initial data
  useEffect(() => {
    loadJobs()
  }, [loadJobs])

  return (
    <Stack spacing={2}>
      {error && (
        <Alert 
          severity="error" 
          onClose={clearError}
        >
          {error}
        </Alert>
      )}
      
      <Stack direction="row" spacing={2}>
        <TextField 
          label="Keywords" 
          value={kw} 
          onChange={handleKeywordChange}
          error={!!keywordError}
          helperText={keywordError}
          disabled={loading}
          sx={{ flexGrow: 1 }}
        />
        <Button 
          variant="contained" 
          onClick={handleSearch}
          disabled={loading}
        >
          {loading ? 'Searching...' : 'Search'}
        </Button>
        <Button 
          variant="outlined"
          onClick={() => setDialogOpen(true)}
          disabled={loading}
        >
          Add Job
        </Button>
      </Stack>

      {loading && (
        <Box display="flex" justifyContent="center" py={4}>
          <CircularProgress />
        </Box>
      )}

      {!loading && jobs.length === 0 && !error && (
        <Box textAlign="center" py={4}>
          <Typography variant="body1" color="textSecondary">
            {kw ? 'No matching jobs found' : 'No job information available'}
          </Typography>
        </Box>
      )}

      {!loading && jobs.map(job => (
        <Paper key={job.id} sx={{p:2,display:'flex',justifyContent:'space-between', alignItems: 'center'}}>
          <div>
            <Typography variant="h6">
              {job.company} - {job.title}
            </Typography>
            <Typography variant="body2" color="textSecondary">
              Status: {job.status} {job.location && `| Location: ${job.location}`}
            </Typography>
            {Boolean(job.salaryMin || job.salaryMax) && (
              <Typography variant="body2" color="textSecondary">
                Salary: {job.salaryMin ? `${job.salaryMin}k` : ''}
                {job.salaryMin && job.salaryMax ? '-' : ''}
                {job.salaryMax ? `${job.salaryMax}k` : ''}
              </Typography>
            )}
          </div>
          <div>
            <Button 
              onClick={() => handleUpdateStatus(job)}
              disabled={actionLoading === job.id || job.status === 'APPLIED'}
              size="small"
              sx={{ mr: 1 }}
            >
              {actionLoading === job.id ? 'Updating...' : 'Mark Applied'}
            </Button>
            <Button 
              color="error" 
              onClick={() => handleDelete(job.id)}
              disabled={actionLoading === job.id}
              size="small"
            >
              {actionLoading === job.id ? 'Deleting...' : 'Delete'}
            </Button>
          </div>
        </Paper>
      ))}

      <CreateJobDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSubmit={handleCreateJob}
        loading={loading}
      />
    </Stack>
  )
}
