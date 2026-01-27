import axios from "axios";

const API = `/api/chart`;

const getCurrencyPricesForYear = async (symbol, year) => {
  const token = localStorage.getItem("jwtToken"); 

  const response = await axios.get(`${API}/currency`, {
    params: { symbol, year },
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  return response.data;
};

const getDailyReturns = async (symbol) => {
  const token = localStorage.getItem("jwtToken");

  const response = await axios.get(`${API}/returns`, {
    params: { symbol },
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });
  

  return response.data;
};

export default {
  getCurrencyPricesForYear,
  getDailyReturns,
};
