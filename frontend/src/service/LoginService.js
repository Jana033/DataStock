import axios from "axios";

const API = `/api/user/login`;

const login = async (username, password) => {
  try {
    const response = await axios.post(API, { username, password });
    return response.data;
  } catch (error) {
    throw error.response?.data || "Login failed";
  }
};

export default { login };
