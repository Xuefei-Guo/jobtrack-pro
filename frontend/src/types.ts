export type Status = 'PREP' | 'APPLIED' | 'INTERVIEW' | 'OFFER' | 'REJECTED'

export interface Job { 
  id: number
  company: string
  title: string
  location?: string
  source?: string
  appliedDate: string // ISO date string
  status: Status
  salaryMin?: number
  salaryMax?: number
  jobLink?: string
  notes?: string
}

export interface CreateJobRequest {
  company: string
  title: string
  location?: string
  source?: string
  status: Status
  salaryMin?: number
  salaryMax?: number
  jobLink?: string
  notes?: string
}

export interface UpdateJobRequest extends Partial<CreateJobRequest> {
  id?: number
}

export interface PageResp<T> { 
  content: T[]
  page: number
  size: number
  totalElements: number
  totalPages: number
}

export interface ApiError {
  message: string
  code?: string
  details?: string
}

export interface StatsResponse {
  [status: string]: number
}
