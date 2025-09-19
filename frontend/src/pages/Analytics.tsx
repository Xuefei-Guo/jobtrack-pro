import { PieChart, Pie, Cell, Tooltip, Legend } from 'recharts'
import { Box, Typography, CircularProgress, Alert, Button } from '@mui/material'
import { useStats } from '../hooks/useStats'

export default function Analytics(){
  const { data, loading, error, refetch } = useStats()

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="280px">
        <CircularProgress />
      </Box>
    )
  }

  if (error) {
    return (
      <Box>
        <Alert 
          severity="error" 
          action={
            <Button color="inherit" size="small" onClick={refetch}>
              Retry
            </Button>
          }
        >
          {error}
        </Alert>
      </Box>
    )
  }

  if (data.length === 0) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="280px">
        <Typography variant="body1" color="textSecondary">
          No data available
        </Typography>
      </Box>
    )
  }

  return (
    <Box>
      <Typography variant="h5" gutterBottom>
        Application Status Statistics
      </Typography>
      <PieChart width={400} height={280}>
        <Pie dataKey="value" data={data} cx={200} cy={130} outerRadius={100}>
          {data.map((entry) => (<Cell key={entry.name} />))}
        </Pie>
        <Tooltip />
        <Legend />
      </PieChart>
    </Box>
  )
}
