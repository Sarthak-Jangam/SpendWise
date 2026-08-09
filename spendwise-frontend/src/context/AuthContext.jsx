import { jwtDecode } from 'jwt-decode';
import { createContext, useContext, useState } from 'react';

const AuthContext = createContext(null);


export const AuthProvider = ({ children }) => {
    const [user, setUser] = useState(() => {
        const token = localStorage.getItem('token');
        if (token) {
            try {
                // Decode token to get username
                const decoded = jwtDecode(token);
                return { username: decoded.sub }; // 'sub' is the standard claim for username
            } catch (error) {
                return null;
            }
        }
        return null;
    });

    const logout = () => {
        localStorage.removeItem('token');
        setUser(null);
    };

    return (
        <AuthContext.Provider value={{ user, setUser, logout }}>
            {children}
        </AuthContext.Provider>
    );
};


export const useAuth = () => {
    return useContext(AuthContext);
};