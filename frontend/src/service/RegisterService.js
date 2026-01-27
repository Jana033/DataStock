import axios from "axios";

const API = `/api/user/register`;

const register = async (firstName, lastName, username, password) => {
  try {
    const response = await axios.post(API, {
      firstName,
      lastName,
      username,
      password,
      userRole: "USER",
    });

    console.log("REGISTER SUCCESS:", response.status);
    return response.data;
  } catch (error) {
    console.log("REGISTER ERROR STATUS:", error.response?.status);
    console.log("REGISTER ERROR DATA:", error.response?.data);
    console.log("REGISTER ERROR FULL:", error);

    throw error.response?.data || "Register failed";
  }
};

export default { register };
