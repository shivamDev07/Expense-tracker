import axios from "axios";

const BASE_URL = "http://localhost:8080/api/dashboard";

const getAuthHeader = () => ({
    headers: {
        Authorization: `Bearer ${localStorage.getItem("token")}`
    }
});

export const getDashboardSummary = () => {
    return axios.get(`${BASE_URL}/summary`, getAuthHeader());
};

export const getMonthlyExpenses = () => {
    return axios.get(`${BASE_URL}/monthly`, getAuthHeader());
};

export const getCategoryExpenses = () => {
    return axios.get(`${BASE_URL}/category`, getAuthHeader());
};

export const getRecentExpenses = () => {
    return axios.get(`${BASE_URL}/recent`, getAuthHeader());
};