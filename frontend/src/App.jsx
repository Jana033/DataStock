import Register from "./pages/Register";
import Login from "./pages/Login";
import Home from "./pages/Home";
import Navbar from "./pages/Navbar";
import Chart from "./pages/Chart";
import TechnicalAnalysisPage from "./pages/TechnicalAnalysisPage";
import { BrowserRouter, Routes, Route, useLocation } from 'react-router-dom';

function App() {

  return (
    <BrowserRouter>
      <Routes>
        <Route path="*"
          element={
            <>
              <ConditionalNavbar/>
              <Routes>
                <Route path="/" element={<Home />} />
                <Route path="/register" element={<Register />} />
                <Route path="/login" element={<Login />} />
                <Route path="/chart" element={<Chart />} />
                <Route path="/TechnicalAnalysisPage" element={<TechnicalAnalysisPage />} />
              </Routes>
            </>
          }
        />
      </Routes>
    </BrowserRouter>
  );
}

function ConditionalNavbar() {
  const location=useLocation();
  
  if(location.pathname === '/register' || location.pathname === '/login')
  {
    return null;
  }
  return <Navbar />;
}


export default App;
