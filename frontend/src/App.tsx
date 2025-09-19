import { Routes, Route, Link } from 'react-router-dom'
import { AppBar, Toolbar, Button, Container } from '@mui/material'
import Jobs from './pages/Jobs'
import JobView from './pages/JobView'
import Analytics from './pages/Analytics'

export default function App(){
  return (<>
    <AppBar position="static"><Toolbar>
      <Button color="inherit" component={Link} to="/">List</Button>
      <Button color="inherit" component={Link} to="/board">Board</Button>
      <Button color="inherit" component={Link} to="/analytics">Analytics</Button>
    </Toolbar></AppBar>
    <Container sx={{ mt:3 }}>p
      <Routes>
        <Route path="/" element={<Jobs/>} />
        <Route path="/board" element={<JobView/>} />
        <Route path="/analytics" element={<Analytics/>} />
      </Routes>
    </Container>
  </>)
}
