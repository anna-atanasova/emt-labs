import { useEffect, useState } from 'react';
import {
  Dialog, DialogTitle, DialogContent, DialogActions,
  Button, TextField, MenuItem, Select, InputLabel, FormControl
} from '@mui/material';
import type { Host, CreateHostDto } from '../../types';
import { useCountries } from '../../hooks/useCountries';

interface Props {
  open: boolean;
  onClose: () => void;
  onSubmit: (dto: CreateHostDto) => Promise<void>;
  initial?: Host | null;
}

const empty: CreateHostDto = { name: '', surname: '', countryId: 0 };

export default function HostDialog({ open, onClose, onSubmit, initial }: Props) {
  const [form, setForm] = useState<CreateHostDto>(empty);
  const [submitting, setSubmitting] = useState(false);
  const { countries, fetchAll: fetchCountries } = useCountries();

  useEffect(() => {
    if (open) {
      fetchCountries();
      setForm(initial
        ? { name: initial.name, surname: initial.surname, countryId: initial.country.id }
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
      <DialogTitle>{initial ? 'Edit Host' : 'Add Host'}</DialogTitle>
      <DialogContent sx={{ display: 'flex', flexDirection: 'column', gap: 2, pt: 2 }}>
        <TextField label="Name" value={form.name} onChange={e => setForm(f => ({ ...f, name: e.target.value }))} fullWidth required />
        <TextField label="Surname" value={form.surname} onChange={e => setForm(f => ({ ...f, surname: e.target.value }))} fullWidth required />
        <FormControl fullWidth>
          <InputLabel>Country</InputLabel>
          <Select value={form.countryId || ''} label="Country" onChange={e => setForm(f => ({ ...f, countryId: Number(e.target.value) }))}>
            {countries.map(c => <MenuItem key={c.id} value={c.id}>{c.name}</MenuItem>)}
          </Select>
        </FormControl>
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>
        <Button variant="contained" onClick={handleSubmit} disabled={submitting || !form.name || !form.surname || !form.countryId}>
          {initial ? 'Save' : 'Add'}
        </Button>
      </DialogActions>
    </Dialog>
  );
}
