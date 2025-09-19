export const validateJob = (job: {
  company?: string
  title?: string
  salaryMin?: number
  salaryMax?: number
  jobLink?: string
}) => {
  const errors: Record<string, string> = {}

  if (!job.company?.trim()) {
    errors.company = 'Company name is required'
  } else if (job.company.length > 100) {
    errors.company = 'Company name cannot exceed 100 characters'
  }

  if (!job.title?.trim()) {
    errors.title = 'Job title is required'
  } else if (job.title.length > 100) {
    errors.title = 'Job title cannot exceed 100 characters'
  }

  if (job.salaryMin !== undefined && job.salaryMin < 0) {
    errors.salaryMin = 'Minimum salary cannot be negative'
  }

  if (job.salaryMax !== undefined && job.salaryMax < 0) {
    errors.salaryMax = 'Maximum salary cannot be negative'
  }

  if (job.salaryMin !== undefined && job.salaryMax !== undefined && job.salaryMin > job.salaryMax) {
    errors.salaryMax = 'Maximum salary cannot be less than minimum salary'
  }

  if (job.jobLink && !isValidUrl(job.jobLink)) {
    errors.jobLink = 'Please enter a valid URL'
  }

  return {
    isValid: Object.keys(errors).length === 0,
    errors
  }
}

const isValidUrl = (url: string): boolean => {
  try {
    new URL(url)
    return true
  } catch {
    return false
  }
}

export const validateKeyword = (keyword: string) => {
  if (keyword.length > 100) {
    return 'Search keyword cannot exceed 100 characters'
  }
  return null
}