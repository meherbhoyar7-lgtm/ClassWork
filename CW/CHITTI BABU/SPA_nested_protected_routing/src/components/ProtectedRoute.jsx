import {Navigate} from 'react-router-dom';
import React from 'react';

function ProtectedRoute({ isLoggedin, children }) {
    return isLoggedin ? children : <Navigate to="/" />;
}

export default ProtectedRoute;