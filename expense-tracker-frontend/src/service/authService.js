import axios from "axios";

const BASE_URL = "http://localhost:8080/api/auth";

export const loginUser = async (email, password) => {

    const response = await axios.post(`${BASE_URL}/login`, {
        email,
        password
    });

    localStorage.setItem("token", response.data.token);

    localStorage.setItem("user", JSON.stringify({
        userId: response.data.userId,
        name: response.data.name,
        email: response.data.email
    }));

    return response.data;
};

export const logoutUser = () => {

    localStorage.removeItem("token");
    localStorage.removeItem("user");

};

export const getToken = () => {

    return localStorage.getItem("token");

};

export const getCurrentUser = () => {

    return JSON.parse(localStorage.getItem("user"));

};