import axios from "axios";

const API = `/api/analysis`;

const authHeaders = () => {
  const token = localStorage.getItem("jwtToken");
  return token ? { Authorization: `Bearer ${token}` } : {};
};

const getDaily = async (symbol) => {
  const res = await axios.get(`${API}/${symbol}/daily`, {
    headers: authHeaders(),
  });
  return res.data;
};

const getWeekly = async (symbol) => {
  const res = await axios.get(`${API}/${symbol}/weekly`, {
    headers: authHeaders(),
  });
  return res.data;
};

const getMonthly = async (symbol) => {
  const res = await axios.get(`${API}/${symbol}/monthly`, {
    headers: authHeaders(),
  });
  return res.data;
};

export default { getDaily, getWeekly, getMonthly };
