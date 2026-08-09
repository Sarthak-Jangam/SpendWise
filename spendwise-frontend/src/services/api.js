import axios from "axios";

const API_URL=import.meta.env.VITE_API_URL;

const api=axios.create({
    baseURL: API_URL,
});

api.interceptors.request.use(config=>{
    const token=localStorage.getItem('token');
    if(token){
        config.headers.Authorization=`Bearer ${token}`;
    }
    return config;
});

export const registerUser=(userData)=>axios.post(`${API_URL}/auth/register`,userData);

export const loginUser=(credentials)=>axios.post(`${API_URL}/auth/login`,credentials);

export const getExpenses=()=>api.get('/expenses');

export const createExpense=(expenseData)=>api.post('/expenses',expenseData);

export const updateExpense=(id,expenseData)=>api.put(`/expenses/${id}`,expenseData);

export const deleteExpense=(id)=>api.delete(`/expenses/${id}`);

export default api;