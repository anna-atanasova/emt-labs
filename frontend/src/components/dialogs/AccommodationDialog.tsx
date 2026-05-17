import { useEffect, useState } from 'react';
import {
  Dialog, DialogTitle, DialogContent, DialogActions,
  Button, TextField, MenuItem, Select, InputLabel, FormControl, FormHelperText
} from '@mui/material';
import type { Accommodation, CreateAccommodationDto, Category, Condition } from '../../types';
import { useHosts } from '../../hooks/useHosts';

const CATEGORIES: Category[] = ['ROOM', 'HOUSE', 'FLAT', 'APARTMENT', 'HOTEL', 'MOTEL'];
const CONDITIONS: Condition[] = ['GOOD', 'BAD'];

interface Props {
  open: boolean;
  onClose: () => void;
  onSubmit: (dto: CreateAccommodationDto) => Promise<void>;
  initial?: Accommodation | null;
}

const empty: CreateAccommodationDto = { name: '', category: 'ROOM', condition: 'GOOD', numRooms: 1, hostId: 0 };

export default function AccommodationDialog({ open, onClose, onSubmit, initial }: Props) {
  const [form, setForm] = useState<CreateAccommodationDto>(empty);
  const [submitting, setSubmitting] = useState(false);
  const { hosts, fetchAll: fetchHosts } = useHosts();

  useEffect(() => {
    if (open) {
      fetchHosts();
      setForm(initial
        ? { name: initial.name, category: initial.category, condition: initial.condition, numRooms: initial.numRooms, hostId: initial.host.id }
        : empty
      );
    }
  }, [open, initial]);

  const handleSubmit = async () => {
    setSubmitting(true);
    try {
      await onSubmit(form);
      onClose();
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="sm">
      <DialogTitle>{initial ? 'Edit Accommodation' : 'Add Accommodation'}</DialogTitle>
      <DialogContent sx={{ display: 'flex', flexDirection: 'column', gap: 2, pt: 2 }}>
        <TextField label="Name" value={form.name} onChange={e => setForm(f => ({ ...f, name: e.target.value }))} fullWidth required />
        <FormControl fullWidth>
          <InputLabel>Category</InputLabel>
          <Select value={form.category} label="Category" onChange={e => setForm(f => ({ ...f, category: e.target.value as Category }))}>
            {CATEGORIES.map(c => <MenuItem key={c} value={c}>{c}</MenuItem>)}
          </Select>
        </FormControl>
        <FormControl fullWidth>
          <InputLabel>Condition</InputLabel>
          <Select value={form.condition} label="Condition" onChange={e => setForm(f => ({ ...f, condition: e.target.value as Condition }))}>
            {CONDITIONS.map(c => <MenuItem key={c} value={c}>{c}</MenuItem>)}
          </Select>
        </FormControl>
        <TextField label="Number of Rooms" type="number" value={form.numRooms} onChange={e => setForm(f => ({ ...f, numRooms: Number(e.target.value) }))} fullWidth required slotProps={{ htmlInput: { min: 1 } }} />
        <FormControl fullWidth>
          <InputLabel>Host</InputLabel>
          <Select value={form.hostId || ''} label="Host" onChange={e => setForm(f => ({ ...f, hostId: Number(e.target.value) }))}>
            {hosts.map(h => <MenuItem key={h.id} value={h.id}>{h.name} {h.surname}</MenuItem>)}
          </Select>
          {hosts.length === 0 && <FormHelperText>No hosts available</FormHelperText>}
        </FormControl>
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>
        <Button variant="contained" onClick={handleSubmit} disabled={submitting || !form.name || !form.hostId}>
          {initial ? 'Save' : 'Add'}
        </Button>
      </DialogActions>
    </Dialog>
  );
}
