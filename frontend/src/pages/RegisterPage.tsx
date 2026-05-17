import { useState } from 'react';
import {
  Box, Typography, TextField, Button, Paper, Alert, Link as MuiLink,
  FormControl, InputLabel, Select, MenuItem
} from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';
import authRepository from '../repository/authRepository';
import { useAuth } from '../context/AuthContext';
import type { Role } from '../types';

export default function RegisterPage() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [role, setRole] = useState<Role>('USER');
  const [error, setError] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    try {
      const res = await authRepository.register({ username, password, role });
      login(res.data.token, res.data.username, res.data.role);
      navigate('/');
    } catch (err: unknown) {
      const msg = (err as { response?: { data?: { error?: string } } })?.response?.data?.error;
      setError(msg || 'Registration failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Box sx={{ display: 'flex', justifyContent: 'center', mt: 8 }}>
      <Paper sx={{ p: 4, width: '100%', maxWidth: 400 }}>
        <Typography variant="h5" gutterBottom>Register</Typography>
        {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
        <Box component="form" onSubmit={handleSubmit} sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
          <TextField label="Username" value={username} onChange={e => setUsername(e.target.value)} required fullWidth autoFocus />
          <TextField label="Password" type="password" value={password} onChange={e => setPassword(e.target.value)} required fullWidth />
          <FormControl fullWidth>
            <InputLabel>Role</InputLabel>
            <Select value={role} label="Role" onChange={e => setRole(e.target.value as Role)}>
              <MenuItem value="USER">User</MenuItem>
              <MenuItem value="ADMINISTRATOR">Administrator</MenuItem>
            </Select>
          </FormControl>
          <Button type="submit" variant="contained" disabled={loading} fullWidth>
            {loading ? 'Registering...' : 'Register'}
          </Button>
          <Typography variant="body2" align="center">
            Already have an account?{' '}
            <MuiLink component={Link} to="/login">Login</MuiLink>
          </Typography>
        </Box>
      </Paper>
    </Box>
  );
}
