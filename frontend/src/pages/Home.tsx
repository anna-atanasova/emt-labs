import { Box, Typography, Button, Paper } from '@mui/material';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Home() {
  const { isAuthenticated, username } = useAuth();

  return (
    <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', mt: 8, gap: 3 }}>
      <Typography variant="h3" gutterBottom>Accommodation Rental System</Typography>
      <Typography variant="h6" color="text.secondary">
        {isAuthenticated ? `Welcome back, ${username}!` : 'Please log in to get started.'}
      </Typography>
      {isAuthenticated ? (
        <Box sx={{ display: 'flex', gap: 2 }}>
          <Button variant="contained" size="large" component={Link} to="/accommodations">Browse Accommodations</Button>
          <Button variant="outlined" size="large" component={Link} to="/hosts">View Hosts</Button>
          <Button variant="outlined" size="large" component={Link} to="/countries">View Countries</Button>
        </Box>
      ) : (
        <Box sx={{ display: 'flex', gap: 2 }}>
          <Button variant="contained" size="large" component={Link} to="/login">Login</Button>
          <Button variant="outlined" size="large" component={Link} to="/register">Register</Button>
        </Box>
      )}
      <Paper elevation={1} sx={{ p: 3, mt: 2, maxWidth: 600, width: '100%' }}>
        <Typography variant="subtitle1" gutterBottom sx={{ fontWeight: 'bold' }}>Features</Typography>
        <Typography variant="body2" color="text.secondary">
          Browse and manage accommodations, hosts, and countries. Administrators can add, edit, and delete entries.
        </Typography>
      </Paper>
    </Box>
  );
}
