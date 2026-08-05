import axios from "axios";

const BASE_URL = "http://localhost:8080/api/dashboard";

export const getDashboardSummary = (userId) => {
    return axios.get(`${BASE_URL}/summary`, {
        params: {
            userId
        }
    });
};

export const getMonthlyExpenses = (userId) => {
    return axios.get(`${BASE_URL}/monthly`, {
        params: {
            userId
        }
    });
};

export const getCategoryExpenses = (userId) => {
    return axios.get(`${BASE_URL}/category`, {
        params: {
            userId
        }
    });
};

export const getRecentExpenses = (userId) => {
    return axios.get(`${BASE_URL}/recent`, {
        params: {
            userId
        }
    });
};