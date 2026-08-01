import axios from "axios";

const BASE_URL = "http://localhost:8080/api/dashboard";

export const getDashboardSummary = () => {
    return axios.get(`${BASE_URL}/summary`);
};

export const getMonthlyExpenses = () => {
    return axios.get(`${BASE_URL}/monthly`);
};

export const getCategoryExpenses = () => {
    return axios.get(`${BASE_URL}/category`);
};