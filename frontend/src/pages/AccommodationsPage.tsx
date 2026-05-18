import { useEffect, useState } from 'react';
import {
  Box, Typography, Button, Table, TableHead, TableRow, TableCell,
  TableBody, TableContainer, Paper, IconButton, Chip, TablePagination,
  CircularProgress, Alert
} from '@mui/material';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import HomeIcon from '@mui/icons-material/Home';
import { useAccommodations } from '../hooks/useAccommodations';
import { useAuth } from '../context/AuthContext';
import AccommodationDialog from '../components/dialogs/AccommodationDialog';
import type { Accommodation, CreateAccommodationDto } from '../types';

export default function AccommodationsPage() {
  const { data, loading, error, fetchAll, create, update, remove, markAsRented } = useAccommodations();
  const { isAdmin } = useAuth();
  const [page, setPage] = useState(0);
  const [rowsPerPage, setRowsPerPage] = useState(10);
  const [dialogOpen, setDialogOpen] = useState(false);
  const [editing, setEditing] = useState<Accommodation | null>(null);

  useEffect(() => { fetchAll(page, rowsPerPage); }, [page, rowsPerPage]);

  const handleSubmit = async (dto: CreateAccommodationDto) => {
    if (editing) {
      await update(editing.id, dto);
    } else {
      await create(dto);
    }
  };

  const handleDelete = async (id: number) => {
    if (confirm('Delete this accommodation?')) await remove(id);
  };

  const handleRent = async (id: number) => {
    if (confirm('Mark this accommodation as rented?')) await markAsRented(id);
  };

  const conditionColor = (c: string) => c === 'GOOD' ? 'success' : 'error';

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h4">Accommodations</Typography>
        {isAdmin && (
          <Button variant="contained" onClick={() => { setEditing(null); setDialogOpen(true); }}>
            + Add Accommodation
          </Button>
        )}
      </Box>

      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      {loading && <CircularProgress />}

      {data && (
        <>
          <TableContainer component={Paper}>
            <Table>
              <TableHead>
                <TableRow>
                  <TableCell>Name</TableCell>
                  <TableCell>Category</TableCell>
                  <TableCell>Condition</TableCell>
                  <TableCell>Rooms</TableCell>
                  <TableCell>Host</TableCell>
                  <TableCell>Country</TableCell>
                  <TableCell>Rented</TableCell>
                  {isAdmin && <TableCell>Actions</TableCell>}
                </TableRow>
              </TableHead>
              <TableBody>
                {data.content.map(acc => (
                  <TableRow key={acc.id}>
                    <TableCell>{acc.name}</TableCell>
                    <TableCell><Chip label={acc.category} size="small" /></TableCell>
                    <TableCell><Chip label={acc.condition} color={conditionColor(acc.condition)} size="small" /></TableCell>
                    <TableCell>{acc.numRooms}</TableCell>
                    <TableCell>{acc.host?.name} {acc.host?.surname}</TableCell>
                    <TableCell>{acc.host?.country?.name}</TableCell>
                    <TableCell><Chip label={acc.rented ? 'Yes' : 'No'} color={acc.rented ? 'warning' : 'default'} size="small" /></TableCell>
                    {isAdmin && (
                      <TableCell>
                        <IconButton size="small" onClick={() => { setEditing(acc); setDialogOpen(true); }}><EditIcon fontSize="small" /></IconButton>
                        <IconButton size="small" color="error" onClick={() => handleDelete(acc.id)}><DeleteIcon fontSize="small" /></IconButton>
                        <IconButton size="small" color="primary" onClick={() => handleRent(acc.id)} title="Mark as Rented"><HomeIcon fontSize="small" /></IconButton>
                      </TableCell>
                    )}
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </TableContainer>
          <TablePagination
            component="div"
            count={data.totalElements}
            page={page}
            rowsPerPage={rowsPerPage}
            onPageChange={(_, p) => setPage(p)}
            onRowsPerPageChange={e => { setRowsPerPage(Number(e.target.value)); setPage(0); }}
            rowsPerPageOptions={[5, 10, 25]}
          />
        </>
      )}

      <AccommodationDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSubmit={handleSubmit}
        initial={editing}
      />
    </Box>
  );
}
