import React, { useState } from 'react';
import { Box, Card, CardContent, Container, Grid, Typography, TextField, Button, Link, styled } from '@mui/material';
import QueryStatsIcon from '@mui/icons-material/QueryStats';
import { useNavigate, Link as RouterLink } from 'react-router-dom';
import RegisterService from '../service/RegisterService';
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


const Register = () => {
    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        firstName: '',
        lastName: '',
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
            await RegisterService.register(
                formData.firstName,
                formData.lastName,
                formData.username,
                formData.password,
                'USER'
            );
            navigate('/login');
            toast.success('Registration successful');
        }
        catch (error) {
            const errorMessage = error.response?.data?.message || 'Registration failed';
            setError(errorMessage);
            toast.error(errorMessage);
        }
    };

    return (
        <Container component="main" maxWidth="md" sx={{ my: 5 }}>
            <Grid container spacing={0}>
                <Grid item md={6}>
                </Grid>
                <Grid item md={6}>
                    <StyledCard>
                        <StyledCardContent>
                            <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'center', mb: 3 }}>
                                <QueryStatsIcon sx={{ fontSize: 50, color: '#00792eff' }} />
                                <Typography variant="h4" component="span" sx={{ ml: 2, fontWeight: 'bold' }} >
                                    
                                </Typography>
                            </Box>
                            <Typography variant='h4' sx={{ letterSpacing: 1, mb: 4 }}>
                                Create an account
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
                                    label="First Name"
                                    name="firstName"
                                    value={formData.firstName}
                                    onChange={handleChange}
                                    margin="normal"
                                    size="medium"
                                    InputProps={{ style: { borderRadius: 8 } }}
                                    InputLabelProps={{ style: { color: '#007434a9' } }}
                                    sx={{
                                        mb: 2,
                                        '& .MuiOutlinedInput-root': {
                                            '& fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&:hover fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&.Mui-focused fieldset': {
                                                borderColor: "#007434a9",
                                            },
                                        },
                                        '& label': {
                                            color: '#007434a9',
                                        },
                                        '& label.Mui-focused': {
                                            color: '#007434a9',
                                        },
                                    }}
                                />
                                <TextField
                                    variant="outlined"
                                    fullWidth
                                    label="Last Name"
                                    name="lastName"
                                    value={formData.lastName}
                                    onChange={handleChange}
                                    margin="normal"
                                    size="medium"
                                    InputProps={{ style: { borderRadius: 8 } }}
                                    InputLabelProps={{ style: { color: '#007434a9' } }}
                                    sx={{
                                        mb: 2,
                                        '& .MuiOutlinedInput-root': {
                                            '& fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&:hover fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&.Mui-focused fieldset': {
                                                borderColor: "#007434a9",
                                            },
                                        },
                                        '& label': {
                                            color: '#007434a9',
                                        },
                                        '& label.Mui-focused': {
                                            color: '#007434a9',
                                        },
                                    }}
                                />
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
                                                borderColor: '#007434a9',
                                            },
                                            '&:hover fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&.Mui-focused fieldset': {
                                                borderColor: "#007434a9",
                                            },
                                        },
                                        '& label': {
                                            color: '#007434a9',
                                        },
                                        '& label.Mui-focused': {
                                            color: '#007434a9',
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
                                    InputLabelProps={{ style: { color: '#007434a9' } }}
                                    sx={{
                                        mb: 2,
                                        '& .MuiOutlinedInput-root': {
                                            '& fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&:hover fieldset': {
                                                borderColor: '#007434a9',
                                            },
                                            '&.Mui-focused fieldset': {
                                                borderColor: "#007434a9",
                                            },
                                        },
                                        '& label': {
                                            color: '#007434a9',
                                        },
                                        '& label.Mui-focused': {
                                            color: '#007434a9',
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
                                    backgroundColor: '#007434a9',
                                    color: 'white',
                                    '&:hover':{backgroundColor: '#007434a9'},
                                }}
                                >
                                    Register
                                </Button>
                            </form>
                            <Typography variant="body2">
                                Already have an account?{' '}
                                <Link
                                    component={RouterLink}
                                    to="/login"
                                    color="primary"
                                >
                                    Sign in
                                </Link>
                            </Typography>

                        </StyledCardContent>
                    </StyledCard>
                </Grid>
            </Grid>
        </Container>
    );
};

export default Register;




