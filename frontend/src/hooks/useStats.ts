import { useState, useEffect } from 'react'
import { statusStats } from '../api'

export interface UseStatsReturn {
  data: { name: string; value: number }[]
  loading: boolean
  error: string
  refetch: () => Promise<void>
}

export const useStats = (): UseStatsReturn => {
  const [data, setData] = useState<{ name: string; value: number }[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string>('')

  const fetchStats = async () => {
    try {
      setLoading(true)
      setError('')
      const response = await statusStats()
      const statsData = Object.entries(response.data).map(([k, v]) => ({
        name: k,
        value: Number(v)
      }))
      setData(statsData)
    } catch (err) {
      console.error('Failed to load statistics:', err)
      setError('Failed to load statistics data, please try again')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    fetchStats()
  }, [])

  return {
    data,
    loading,
    error,
    refetch: fetchStats
  }
}