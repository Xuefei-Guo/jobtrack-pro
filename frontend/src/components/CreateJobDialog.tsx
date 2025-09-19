import React, { useState } from 'react'
import {
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  Button,
  MenuItem,
  Box,
  Stack,
  Alert
} from '@mui/material'
import type { CreateJobRequest, Status } from '../types'
import { validateJob } from '../utils/validation'

interface CreateJobDialogProps {
  open: boolean
  onClose: () => void
  onSubmit: (job: CreateJobRequest) => Promise<void>
  loading?: boolean
}

const statusOptions: { value: Status; label: string }[] = [
  { value: 'PREP', label: 'Preparing' },
  { value: 'APPLIED', label: 'Applied' },
  { value: 'INTERVIEW', label: 'Interviewing' },
  { value: 'OFFER', label: 'Offer Received' },
  { value: 'REJECTED', label: 'Rejected' }
]

export default function CreateJobDialog({ open, onClose, onSubmit, loading = false }: Readonly<CreateJobDialogProps>) {
  const [formData, setFormData] = useState<CreateJobRequest>({
    company: '',
    title: '',
    location: '',
    source: '',
    status: 'PREP',
    salaryMin: undefined,
    salaryMax: undefined,
    jobLink: '',
    notes: ''
  })
  
  const [errors, setErrors] = useState<Record<string, string>>({})
  const [submitError, setSubmitError] = useState<string>('')

  const handleChange = (field: keyof CreateJobRequest) => (
    event: React.ChangeEvent<HTMLInputElement>
  ) => {
    const value = event.target.value
    let processedValue: string | number | undefined = value
    
    if (field === 'salaryMin' || field === 'salaryMax') {
      processedValue = value === '' ? undefined : Number(value)
    }
    
    setFormData(prev => ({
      ...prev,
      [field]: processedValue
    }))
    
    // Clear error for this field when user starts typing
    if (errors[field]) {
      setErrors(prev => {
        const newErrors = { ...prev }
        delete newErrors[field]
        return newErrors
      })
    }
  }

  const handleSubmit = async () => {
    setSubmitError('')
    
    const validation = validateJob(formData)
    if (!validation.isValid) {
      setErrors(validation.errors)
      return
    }

    try {
      await onSubmit(formData)
      handleClose()
    } catch (err) {
      console.error('Create job failed:', err)
      setSubmitError('Creation failed, please try again')
    }
  }

  const handleClose = () => {
    setFormData({
      company: '',
      title: '',
      location: '',
      source: '',
      status: 'PREP',
      salaryMin: undefined,
      salaryMax: undefined,
      jobLink: '',
      notes: ''
    })
    setErrors({})
    setSubmitError('')
    onClose()
  }

  return (
    <Dialog open={open} onClose={handleClose} maxWidth="md" fullWidth>
      <DialogTitle>Add Job Application</DialogTitle>
      <DialogContent>
        {submitError && (
          <Alert severity="error" sx={{ mb: 2 }}>
            {submitError}
          </Alert>
        )}
        
        <Stack spacing={2} sx={{ mt: 1 }}>
          <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2}>
            <TextField
              label="Company Name"
              value={formData.company}
              onChange={handleChange('company')}
              error={!!errors.company}
              helperText={errors.company}
              fullWidth
              required
            />
            
            <TextField
              label="Job Title"
              value={formData.title}
              onChange={handleChange('title')}
              error={!!errors.title}
              helperText={errors.title}
              fullWidth
              required
            />
          </Stack>
          
          <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2}>
            <TextField
              label="Work Location"
              value={formData.location}
              onChange={handleChange('location')}
              fullWidth
            />
            
            <TextField
              label="Source"
              value={formData.source}
              onChange={handleChange('source')}
              fullWidth
            />
          </Stack>
          
          <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2}>
            <TextField
              select
              label="Application Status"
              value={formData.status}
              onChange={handleChange('status')}
              fullWidth
            >
              {statusOptions.map((option) => (
                <MenuItem key={option.value} value={option.value}>
                  {option.label}
                </MenuItem>
              ))}
            </TextField>
            
            <TextField
              label="Minimum Salary"
              type="number"
              value={formData.salaryMin || ''}
              onChange={handleChange('salaryMin')}
              error={!!errors.salaryMin}
              helperText={errors.salaryMin}
              fullWidth
              slotProps={{ htmlInput: { min: 0 } }}
            />
            
            <TextField
              label="Maximum Salary"
              type="number"
              value={formData.salaryMax || ''}
              onChange={handleChange('salaryMax')}
              error={!!errors.salaryMax}
              helperText={errors.salaryMax}
              fullWidth
              slotProps={{ htmlInput: { min: 0 } }}
            />
          </Stack>
          
          <TextField
            label="Job Link"
            value={formData.jobLink}
            onChange={handleChange('jobLink')}
            error={!!errors.jobLink}
            helperText={errors.jobLink}
            fullWidth
          />
          
          <TextField
            label="Notes"
            value={formData.notes}
            onChange={handleChange('notes')}
            multiline
            rows={3}
            fullWidth
          />
        </Stack>
      </DialogContent>
      
      <DialogActions>
        <Button onClick={handleClose} disabled={loading}>
          Cancel
        </Button>
        <Button 
          onClick={handleSubmit} 
          variant="contained" 
          disabled={loading}
        >
          {loading ? 'Creating...' : 'Create'}
        </Button>
      </DialogActions>
    </Dialog>
  )
}