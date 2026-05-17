import { Box, Typography } from '@mui/material';

export default function Footer() {
  return (
    <Box component="footer" sx={{ py: 2, textAlign: 'center', bgcolor: 'grey.100', mt: 'auto' }}>
      <Typography variant="body2" color="text.secondary">
        EMT Labs 2026 – Accommodation Rental System
      </Typography>
    </Box>
  );
}
