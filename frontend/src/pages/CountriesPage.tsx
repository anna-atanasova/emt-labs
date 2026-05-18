import { useEffect, useState } from 'react';
import {
  Box, Typography, Button, Table, TableHead, TableRow, TableCell,
  TableBody, TableContainer, Paper, IconButton, CircularProgress, Alert
} from '@mui/material';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import { useCountries } from '../hooks/useCountries';
import { useAuth } from '../context/AuthContext';
import CountryDialog from '../components/dialogs/CountryDialog';
import type { Country, CreateCountryDto } from '../types';

export default function CountriesPage() {
  const { countries, loading, error, fetchAll, create, update, remove } = useCountries();
  const { isAdmin } = useAuth();
  const [dialogOpen, setDialogOpen] = useState(false);
  const [editing, setEditing] = useState<Country | null>(null);

  useEffect(() => { fetchAll(); }, []);

  const handleSubmit = async (dto: CreateCountryDto) => {
    if (editing) await update(editing.id, dto);
    else await create(dto);
  };

  const handleDelete = async (id: number) => {
    if (confirm('Delete this country?')) await remove(id);
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h4">Countries</Typography>
        {isAdmin && (
          <Button variant="contained" onClick={() => { setEditing(null); setDialogOpen(true); }}>
            + Add Country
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
              <TableCell>Continent</TableCell>
              {isAdmin && <TableCell>Actions</TableCell>}
            </TableRow>
          </TableHead>
          <TableBody>
            {countries.map(country => (
              <TableRow key={country.id}>
                <TableCell>{country.name}</TableCell>
                <TableCell>{country.continent}</TableCell>
                {isAdmin && (
                  <TableCell>
                    <IconButton size="small" onClick={() => { setEditing(country); setDialogOpen(true); }}><EditIcon fontSize="small" /></IconButton>
                    <IconButton size="small" color="error" onClick={() => handleDelete(country.id)}><DeleteIcon fontSize="small" /></IconButton>
                  </TableCell>
                )}
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>

      <CountryDialog
        open={dialogOpen}
        onClose={() => setDialogOpen(false)}
        onSubmit={handleSubmit}
        initial={editing}
      />
    </Box>
  );
}
