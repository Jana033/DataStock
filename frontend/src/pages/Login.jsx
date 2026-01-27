import React, { useState } from 'react';
import { Box, Card, CardContent, Container, Grid, Typography, TextField, Button, Link, styled } from '@mui/material';
import QueryStatsIcon from '@mui/icons-material/QueryStats';
import { useNavigate } from 'react-router-dom';
import LoginService from '../service/LoginService';
import { toast } from 'react-toastify';

const StyledCard = styled(Card)(({ theme }) => ({
    display: 'flex',
    height: '100%',
    width: '100%',
    borderRadius: '16px0',
    boxShadow: theme.shadows[5],
    overflow: 'hidden',
    backgroundColor: '#ffffff',
}));

const StyledCardContent = styled(CardContent)(({ theme }) => ({
    display: 'flex',
    flexDirection: 'column',
    justifyContent: 'center',
    padding: theme.spacing(4),
    textAlign: 'center',
}));

const ImageSection = styled('div')({
    width: '100%',
    height: '80%',
    backgroundImage: 'url(https://www.freepik.com/free-vector/auction-house-abstract-concept-vector-illustration-residential-commercial-property-auction-buy-sell-assets-online-exclusive-bid-consecutive-biddings-business-auctions-abstract-metaphor_24070696.htm)',
    backgroundSize: 'cover',
    backgroundPosition: 'center',
    marginTop: 25,
});

const Login = () => {
    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        username: '',
        password: '',
    });
    const [error, setError] = useState('');


    const handleChange = (event) => {
        const { name, value } = event.target;
        setFormData((prevData) => ({
            ...prevData,
            [name]: value,
        }));
    };

    const handleSubmit = async (event) => {
        event.preventDefault();
        try {
            const jwtToken = await LoginService.login(
                formData.username,
                formData.password,
            );
            localStorage.setItem("jwtToken", jwtToken);
            navigate('/chart');
        }
        catch (error) {
            const errorMessage = error;
            setError(errorMessage);
            toast.error(errorMessage);
        }
    };

    const goBack = () => {
        navigate('/');
    };

    return (
        <Container component="main"
            maxWidth="md"
            sx={{ mt: 8, mb: 5, display: 'flex', justifyContent: 'center', alignItems: 'center' }}>
            <Grid container spacing={0} justifyContent="center" alignItems="center">
                <Grid item xs={12} md={6} sx={{ display: 'flex', justifyContent: 'center' }}>
                    <StyledCard sx={{ width: '100%', maxWidth: 500 }}>
                        <ImageSection />
                    </StyledCard>
                </Grid>
                <Grid item xs={12} md={6} sx={{ display: 'flex', justifyContent: 'center' }}>
                    <StyledCard sx={{ width: '100%', maxWidth: 420 }}>
                        <StyledCardContent>
                            <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'center', mb: 3 }}>
                                <QueryStatsIcon sx={{ fontSize: 50, color: '#00792eff' }} />
                                <Typography variant="h4" component="span" sx={{ ml: 2, fontWeight: 'bold' }} >
                                    DataStock
                                </Typography>
                            </Box>
                            <Typography variant='h4' sx={{ letterSpacing: 1, mb: 4 }}>
                                Sign into your account
                            </Typography>
                            {error && (
                                <Typography variant="body2" color="error" sc={{ mb: 2 }}>
                                    {error}
                                </Typography>
                            )}
                            <form onSubmit={handleSubmit}>
                                <TextField
                                    variant="outlined"
                                    fullWidth
                                    label="Username"
                                    name="username"
                                    value={formData.username}
                                    onChange={handleChange}
                                    margin="normal"
                                    size="medium"
                                    InputProps={{ style: { borderRadius: 8 } }}
                                    InputLabelProps={{ style: { color: '#007434a9' } }}
                                    sx={{
                                        mb: 2,
                                        '& .MuiOutlinedInput-root': {
                                            '& fieldset': {
                                                borderColor: '#00792eff',
                                            },
                                            '&:hover fieldset': {
                                                borderColor: '#00792eff',
                                            },
                                            '&.Mui-focused fieldset': {
                                                borderColor: "#00792eff",
                                            },
                                        },
                                        '& label': {
                                            color: '#00792eff',
                                        },
                                        '& label.Mui-focused': {
                                            color: '#00792eff',
                                        },
                                    }}
                                />
                                <TextField
                                    variant="outlined"
                                    fullWidth
                                    label="Password"
                                    type="password"
                                    name="password"
                                    value={formData.password}
                                    onChange={handleChange}
                                    margin="normal"
                                    size="medium"
                                    InputProps={{ style: { borderRadius: 8 } }}
                                    InputLabelProps={{ style: { color: '#00792eff' } }}
                                    sx={{
                                        mb: 2,
                                        '& .MuiOutlinedInput-root': {
                                            '& fieldset': {
                                                borderColor: '#00792eff',
                                            },
                                            '&:hover fieldset': {
                                                borderColor: '#00792eff',
                                            },
                                            '&.Mui-focused fieldset': {
                                                borderColor: "#00792eff",
                                            },
                                        },
                                        '& label': {
                                            color: '#00792eff',
                                        },
                                        '& label.Mui-focused': {
                                            color: '#00792eff',
                                        },
                                    }}
                                />
                                <Button
                                    variant="contained"
                                    type="submit"
                                    margin="normal"
                                    size="medium"
                                    fullWidth
                                    sx={{
                                        borderRadius: 8,
                                        mt: 2,
                                        mb: 2,
                                        backgroundColor: '#00792eff',
                                        color: 'white',
                                        '&:hover': { backgroundColor: '#00792eff' },
                                    }}
                                >
                                    Login
                                </Button>
                            </form>
                            <Link href="#" variant="body2" color="textSecondary" sx={{ display: 'block', mb: 2 }}>
                                Forgot password?
                            </Link>
                            <Typography variant="body2">
                                Don't have an account?{' '}
                                <Link href="/register" color="primary">
                                    Register here
                                </Link>
                            </Typography>
                            <Typography variant='body2' color="textSecondary" sx={{ mt: 2 }}>
                                <Link href="#" color="textSecondary">
                                    Terms of use
                                </Link>{' '}
                                &bull;{' '}
                                <Link href="#" color="textSecondary">
                                    Privacy Policu
                                </Link>
                            </Typography>
                        </StyledCardContent>
                    </StyledCard>
                </Grid>
            </Grid>
        </Container>
    );
};

export default Login;




