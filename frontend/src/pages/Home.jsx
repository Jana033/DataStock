import React from 'react';
import { Box, Typography, Container, Grid, Button } from '@mui/material';
import { useNavigate } from 'react-router-dom';

const Home = () => {
    const navigate = useNavigate();

    const handleGetStarted = () => {
      navigate('/register');
    };


    return (
        <Box>
            <Box
                sx={{
                    backgroundImage: 'url(https://images.unsplash.com/photo-1634704784915-aacf363b021f?q=80&w=2670&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D)',
                    backgroundSize: 'cover',
                    backgroundPosition: 'center',
                    height: '100vh',
                    display: 'flex',
                    justifyContent: 'center',
                    alignItems: 'center',
                    color: '#fff',
                    position: 'relative',
                }}
            >
                <Box
                    sx={{
                        position: 'absolute',
                        top: 0,
                        left: 0,
                        right: 0,
                        bottom: 0,
                        backgroundColor: 'rgba(0, 0, 0, 0.5)',
                    }}
                />
                <Container sx={{ textAlign: 'center', zIndex: 2, padding: '20px' }}>
                    <Typography variant="h2" sx={{ fontSize: { xs: '2rem', sm: '3rem' }, fontWeight: 'bold' }}>
                    Welcome to Stock Data — your smart gateway into the world of cryptocurrency.
                    </Typography>
                    <Typography variant="h6" sx={{ fontSize: { xs: '1rem', sm: '1.5rem' }, margin: '20px 0' }}>
                    Already have an account?
                    Sign in to access your personalized charts, insights, and real-time updates.
                    </Typography>
                    <Button
                        variant="contained"
                        sx={{
                            backgroundColor: '#007434a9',
                            color: '#fff',
                            marginTop: '20px',
                            '&:hover': {
                                backgroundColor: '#007434a9',
                            },
                        }}
                        onClick={() => navigate('/login')}
                    >
                        Sign in
                    </Button>
                </Container>
            </Box>

            <Container sx={{ py: 6, }}>
                <Grid container spacing={4}
                justifyContent="center"          
                >
                    {[
                        {description: 'With Stock Data, you get real market clarity — automated updates, smart analytics, and simple visuals.' },
                        {description: 'Choose what works for you: sign in if you already joined us, or create a new account and start fresh.' },
                    ].map((feature, index) => (
                        <Grid item xs={12} sm={6} md={4} key={index}>
                            <Box sx={{ textAlign: 'center', padding: '20px' }}>
                                <Typography variant="h6" sx={{ fontWeight: 'bold' }}>
                                    {feature.title}
                                </Typography>
                                <Typography variant="body1">
                                    {feature.description}
                                </Typography>
                            </Box>
                        </Grid>
                    ))}
                </Grid>
            </Container>

            <Box sx={{ py: 6, textAlign: 'center', backgroundColor: '#111210' }}>
                <Typography variant="h4" mb={2} color={"white"}>
                    New here?
                </Typography>
                <Typography variant="body1" mb={4} color={"white"}>
                    Create your free account and unlock powerful visual analytics:
                    daily returns, all-time highs and lows, trend detection, and easy searching for any currency.
                    Make smarter decisions with clear data — not guesses.
                </Typography>
                <Button 
                    variant="contained" 
                    size="large" 
                    sx={{
                        backgroundColor: '#007434a9',
                        color: '#fff',
                        marginTop: '20px',
                        '&:hover': {
                            backgroundColor: '#007434a9',
                        },
                    }}  
                    onClick={handleGetStarted}
                >
                    Register
                </Button>
            </Box>
        </Box>
    );
};

export default Home;
