import { AppBar, Toolbar, Typography, Button, Box } from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';

export default function Header() {
  const { isAuthenticated, username, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <AppBar position="static">
      <Toolbar>
        <Typography variant="h6" component={Link} to="/" sx={{ flexGrow: 1, color: 'inherit', textDecoration: 'none' }}>
          EMT Labs
        </Typography>
        {isAuthenticated && (
          <Box sx={{ display: 'flex', gap: 1, alignItems: 'center' }}>
            <Button color="inherit" component={Link} to="/accommodations">Accommodations</Button>
            <Button color="inherit" component={Link} to="/hosts">Hosts</Button>
            <Button color="inherit" component={Link} to="/countries">Countries</Button>
            <Typography variant="body2" sx={{ mx: 1 }}>{username}</Typography>
            <Button color="inherit" variant="outlined" onClick={handleLogout}>Logout</Button>
          </Box>
        )}
        {!isAuthenticated && (
          <Box sx={{ display: 'flex', gap: 1 }}>
            <Button color="inherit" component={Link} to="/login">Login</Button>
            <Button color="inherit" component={Link} to="/register">Register</Button>
          </Box>
        )}
      </Toolbar>
    </AppBar>
  );
}
