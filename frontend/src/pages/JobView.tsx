import { useEffect, useState } from 'react'
import type { Status } from '../types'
import { DragDropContext, Droppable, Draggable } from '@hello-pangea/dnd'
import { Stack, Paper, Typography, CircularProgress, Alert, Box } from '@mui/material'
import { useJobs } from '../hooks/useJobs'

const columns: Status[] = ['PREP','APPLIED','INTERVIEW','OFFER','REJECTED']

const statusLabels = {
  PREP: 'Preparing',
  APPLIED: 'Applied',
  INTERVIEW: 'Interview',
  OFFER: 'Offer Received',
  REJECTED: 'Rejected'
}

/**
 * Job View Component (Kanban Board)
 * 
 * This component displays job applications in a kanban board format,
 * organized by application status. Users can drag and drop jobs between
 * different status columns to update their application status.
 */
export default function JobView(){
  const [dragging, setDragging] = useState(false)
  
  const {
    jobs,
    loading,
    error,
    loadJobs,
    updateJobStatus,
    clearError
  } = useJobs()

  useEffect(() => {
    loadJobs()
  }, [loadJobs])

  /**
   * Handle drag and drop completion
   * Updates the job status when a job card is dropped in a new column
   */
  const handleDragEnd = async (result: any) => {
    setDragging(false)
    
    if (!result.destination) return
    
    const jobId = Number(result.draggableId)
    const newStatus = columns[Number(result.destination.droppableId)]
    const job = jobs.find(x => x.id === jobId)
    
    if (!job || job.status === newStatus) return
    
    await updateJobStatus(job, newStatus)
  }

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="400px">
        <CircularProgress />
      </Box>
    )
  }

  if (error) {
    return (
      <Box>
        <Alert severity="error" onClose={clearError}>
          {error}
        </Alert>
      </Box>
    )
  }

  return (
    <Box>
      <Typography variant="h5" gutterBottom>
        Job Board View
      </Typography>
      
      <DragDropContext 
        onDragStart={() => setDragging(true)}
        onDragEnd={handleDragEnd}
      >
        <Stack direction="row" spacing={2} sx={{ overflowX: 'auto', pb: 2 }}>
          {columns.map((status, columnIndex) => (
            <Droppable droppableId={String(columnIndex)} key={status}>
              {(provided, snapshot) => (
                <Stack 
                  ref={provided.innerRef} 
                  {...provided.droppableProps} 
                  sx={{
                    width: 280,
                    minHeight: 400,
                    backgroundColor: snapshot.isDraggingOver ? 'action.hover' : 'background.paper',
                    borderRadius: 1,
                    p: 1,
                    border: '1px solid',
                    borderColor: 'divider'
                  }}
                >
                  <Typography variant="h6" sx={{ mb: 2, textAlign: 'center' }}>
                    {statusLabels[status]}
                    <Typography variant="caption" display="block" color="textSecondary">
                      ({jobs.filter(x => x.status === status).length})
                    </Typography>
                  </Typography>
                  
                  {jobs
                    .filter(x => x.status === status)
                    .map((job, jobIndex) => (
                      <Draggable 
                        draggableId={String(job.id)} 
                        index={jobIndex} 
                        key={job.id}
                        isDragDisabled={dragging}
                      >
                        {(provided, snapshot) => (
                          <Paper 
                            ref={provided.innerRef} 
                            {...provided.draggableProps} 
                            {...provided.dragHandleProps} 
                            sx={{
                              p: 2, 
                              mb: 1,
                              cursor: 'move',
                              backgroundColor: snapshot.isDragging ? 'action.selected' : 'background.paper',
                              boxShadow: snapshot.isDragging ? 4 : 1,
                              '&:hover': {
                                boxShadow: 2
                              }
                            }}
                            elevation={snapshot.isDragging ? 8 : 1}
                          >
                            <Typography variant="subtitle1" fontWeight="medium">
                              {job.company}
                            </Typography>
                            <Typography variant="body2" color="textSecondary">
                              {job.title}
                            </Typography>
                            {job.location && (
                              <Typography variant="caption" display="block" color="textSecondary" sx={{ mt: 0.5 }}>
                                📍 {job.location}
                              </Typography>
                            )}
                          </Paper>
                        )}
                      </Draggable>
                    ))}
                  {provided.placeholder}
                  
                  {jobs.filter(x => x.status === status).length === 0 && (
                    <Box 
                      sx={{ 
                        textAlign: 'center', 
                        color: 'text.secondary', 
                        py: 4,
                        border: '2px dashed',
                        borderColor: 'divider',
                        borderRadius: 1,
                        mt: 1
                      }}
                    >
                      <Typography variant="body2">
                        No {statusLabels[status].toLowerCase()} positions
                      </Typography>
                    </Box>
                  )}
                </Stack>
              )}
            </Droppable>
          ))}
        </Stack>
      </DragDropContext>
    </Box>
  )
}