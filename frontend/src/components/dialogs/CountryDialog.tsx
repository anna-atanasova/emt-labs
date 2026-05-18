import { useEffect, useState } from 'react';
import { Dialog, DialogTitle, DialogContent, DialogActions, Button, TextField } from '@mui/material';
import type { Country, CreateCountryDto } from '../../types';

interface Props {
  open: boolean;
  onClose: () => void;
  onSubmit: (dto: CreateCountryDto) => Promise<void>;
  initial?: Country | null;
}

const empty: CreateCountryDto = { name: '', continent: '' };

export default function CountryDialog({ open, onClose, onSubmit, initial }: Props) {
  const [form, setForm] = useState<CreateCountryDto>(empty);
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => {
    if (open) {
      setForm(initial ? { name: initial.name, continent: initial.continent } : empty);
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
      <DialogTitle>{initial ? 'Edit Country' : 'Add Country'}</DialogTitle>
      <DialogContent sx={{ display: 'flex', flexDirection: 'column', gap: 2, pt: 2 }}>
        <TextField label="Name" value={form.name} onChange={e => setForm(f => ({ ...f, name: e.target.value }))} fullWidth required />
        <TextField label="Continent" value={form.continent} onChange={e => setForm(f => ({ ...f, continent: e.target.value }))} fullWidth required />
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>
        <Button variant="contained" onClick={handleSubmit} disabled={submitting || !form.name || !form.continent}>
          {initial ? 'Save' : 'Add'}
        </Button>
      </DialogActions>
    </Dialog>
  );
}
