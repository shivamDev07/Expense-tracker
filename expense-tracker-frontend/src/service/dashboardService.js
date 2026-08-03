import axios from "axios";

const BASE_URL = "http://localhost:8080/api/dashboard";

export const getDashboardSummary = (userId) => {
    return axios.get(`${BASE_URL}/summary`, {
        params: {
            userId
        }
    });
};

export const getMonthlyExpenses = () => {
    return axios.get(`${BASE_URL}/monthly`);
};

export const getCategoryExpenses = () => {
    return axios.get(`${BASE_URL}/category`);
};