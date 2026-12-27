import {Box, Container, Grid, Typography} from '@mui/material';

export default function Footer() {
    return (
        <Box
            component="footer"
            sx={{
                py: 3,
                px: 2,
                mt: 'auto',
                borderTop: 1,
                borderColor: 'divider',
            }}
        >
            <Container maxWidth="lg">
                <Typography variant="body2" color="text.secondary" align="center">
                    © {new Date().getFullYear()} WhatsInMyFridge
                </Typography>
                <Grid spacing={20}>
                </Grid>

            </Container>
        </Box>
    );
}