import * as React from 'react';
import { useEffect } from 'react';  
import AppBar from '@mui/material/AppBar';
import Box from '@mui/material/Box';
import Toolbar  from '@mui/material/Toolbar';
import IconButton from '@mui/material/IconButton';
import Typography from '@mui/material/Typography'; 
import Menu from '@mui/material/Menu';
import MenuIcon from '@mui/icons-material/Menu';
import Container from '@mui/material/Container';
import Avatar from '@mui/material/Avatar';
import Button from '@mui/material/Button';
import Tooltip from '@mui/material/Tooltip';
import MenuItem from '@mui/material/MenuItem';
import QueryStatsIcon from '@mui/icons-material/QueryStats';
import ExitToAppSharpIcon from '@mui/icons-material/ExitToAppSharp';
import {useNavigate, useLocation} from 'react-router-dom';
import {jwtDecode} from 'jwt-decode';

function Navbar() {
    const jwtToken=localStorage.getItem('jwtToken');
    const [userRole, setUserRole] = React.useState(null);
    const location = useLocation();

  useEffect(() => {
        if (jwtToken) {
            const decodedToken=jwtDecode(jwtToken);
            setUserRole(decodedToken.userRole);
        }
    }, [jwtToken]);

    const adminPages = [
        { name: 'Home', path:'/'},
    ];

    const userPages = [
        { name: 'Home', path:'/'},
    ];

    const guestPages = [
        {name: 'Home', path:'/'},
    ];

    const pagesToDisplay = jwtToken
        ? (userRole === 'ADMIN' ? adminPages : userPages)
        : guestPages;

    const navigate = useNavigate();

    const [anchorElNav, setAnchorElNav] = React.useState(null);
    const [anchorElUser, setAnchorElUser] = React.useState(null);

    const handleOpenNavMenu = (event) => {
        setAnchorElNav(event.currentTarget);
    };

    const handleOpenUserMenu = (event) => {
        setAnchorElUser(event.currentTarget);
    };

    const handleCloseNavMenu = () => {
        setAnchorElNav(null);
    };

    const handleCloseUserMenu = () => {
        setAnchorElUser(null);
    };

    const handlePageClick = (path) => {
        navigate(path);
        handleCloseNavMenu();
    };

    const logoutUser = () => {
        localStorage.removeItem('jwtToken');
        navigate('/');
    };

  
    const isHomePage = location.pathname === '/';

    return (
         <AppBar position="static" sx={{ backgroundColor: '#111210', boxShadow: isHomePage ? 'none' : undefined }}>
      <Container maxWidth={false} disableGutters>
        <Toolbar disableGutters sx={{ pl: 2, pr: 2 }}>
          <QueryStatsIcon sx={{ display: { xs: 'none', md: 'flex' }, mr: 1 }} />
          <Typography
            variant="h6"
            noWrap
            component="a"
            href="#"
            sx={{
              mr: 2,
              display: { xs: 'none', md: 'flex' },
              fontFamily: 'monospace',
              fontWeight: 700,
              letterSpacing: '.3rem',
              color: 'inherit',
              textDecoration: 'none',
            }}
          >
            DataStock
          </Typography>

            <Box sx={{ flexGrow: 1, display: { xs: 'flex', md: 'none' } }} />
          <QueryStatsIcon sx={{ display: { xs: 'flex', md: 'none' }, mr: 1 }} />
          <Typography
            variant="h5"
            noWrap
            component="a"
            href="#"
            sx={{
              mr: 2,
              display: { xs: 'flex', md: 'none' },
              flexGrow: 1,
              fontFamily: 'monospace',
              fontWeight: 700,
              letterSpacing: '.3rem',
              color: 'inherit',
              textDecoration: 'none',
            }}
          >
            LOGO
          </Typography>
          <Box sx={{ flexGrow: 1 }} />
          <Box sx={{ flexGrow: 0 }}>
            {jwtToken ? (
              <React.Fragment>
                <Tooltip title="Open settings">
                  <IconButton onClick={handleOpenUserMenu} sx={{ p: 0 }}>
                    <Avatar sx={{ backgroundColor: '#007434a9' }} />
                  </IconButton>
                </Tooltip>
                <Menu
                  sx={{ mt: '45px' }}
                  id="menu-appbar"
                  anchorEl={anchorElUser}
                  anchorOrigin={{
                    vertical: 'top',
                    horizontal: 'right',
                  }}
                  keepMounted
                  transformOrigin={{
                    vertical: 'top',
                    horizontal: 'right',
                  }}
                  open={Boolean(anchorElUser)}
                  onClose={handleCloseUserMenu}
                >
                  <MenuItem key="Logout" onClick={logoutUser}>
                    <Typography textAlign="center">Logout</Typography>
                  </MenuItem>
                </Menu>
              </React.Fragment>
            ) : (
              <Tooltip title="Login">
                <IconButton onClick={() => navigate('/login')} sx={{ p: 0 }}>
                  <ExitToAppSharpIcon sx={{ color: 'white' }} />
                </IconButton>
              </Tooltip>
            )}
          </Box>
        </Toolbar>
      </Container>
    </AppBar>
  );
}

export default Navbar;
