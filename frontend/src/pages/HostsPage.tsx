import { useEffect, useState } from 'react';
import {
  Box, Typography, Button, Table, TableHead, TableRow, TableCell,
  TableBody, TableContainer, Paper, IconButton, CircularProgress, Alert
} from '@mui/material';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import { useHosts } from '../hooks/useHosts';
import { useAuth } from '../context/AuthContext';
import HostDialog from '../components/dialogs/HostDialog';
import type { Host, CreateHostDto } from '../types';

export default function HostsPage() {
  const { hosts, loading, error, fetchAll, create, update, remove } = useHosts();
  const { isAdmin } = useAuth();
  const [dialogOpen, setDialogOpen] = useState(false);
  const [editing, setEditing] = useState<Host | null>(null);

  useEffect(() => { fetchAll(); }, []);

  const handleSubmit = async (dto: CreateHostDto) => {
    if (editing) await update(editing.id, dto);
    else await create(dto);
  };

  const handleDelete = async (id: number) => {
    if (confirm('Delete this host?')) await remove(id);
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h4">Hosts</Typography>
        {isAdmin && (
          <Button variant="contained" onClick={() => { setEditing(null); setDialogOpen(true); }}>
            + Add Host
          </Button>
        )}
      </Box>

      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      {loading && <CircularProgress />}

      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Name</TableCell>
              <TableCell>Surname</TableCell>
              <TableCell>Country</TableCell>
              <TableCell>Continent</TableCell>
              {isAdmin && <TableCell>Actions</TableCell>}
            </TableRow>
          </TableHead>
          <TableBody>
            {hosts.map(host => (
              <TableRow key={host.id}>
                <TableCell>{host.name}</TableCell>
                <TableCell>{host.surname}</TableCell>
                <TableCell>{host.country?.name}</TableCell>
                <TableCell>{host.country?.continent}</TableCell>
                {isAdmin && (
                  <TableCell>
                    <IconButton size="small" onClick={() => { setEditing(host); setDialogOpen(true); }}><EditIcon fontSize="small" /></IconButton>
                    <IconButton size="small" color="error" onClick={() => handleDelete(host.id)}><DeleteIcon fontSize="small" /></IconButton>
                  </TableCell>
                )}
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>

      <HostDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSubmit={handleSubmit}
        initial={editing}
      />
    </Box>
  );
}
