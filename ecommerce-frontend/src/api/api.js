import axios from "axios";

const api = axios.create({
  baseURL: "http://locecho "# E-commerce-" >> README.mdalhost:8000/api", // your backend URL
});

// Add token for protected routes
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export default api;
