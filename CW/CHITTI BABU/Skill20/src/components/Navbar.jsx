import React, { useContext } from 'react';
import { AuthContext } from '../AuthContext';

function Navbar() {
  const { isAuthenticated, user, logout } = useContext(AuthContext);

  return (
    <div style={{ 
      display: "flex", 
      justifyContent: "space-between", 
      padding: "10px 20px", 
      background: "linear-gradient(135deg, rgba(102, 126, 234, 0.9), rgba(118, 75, 162, 0.9))",
      backdropFilter: "blur(20px)",
      boxShadow: "0 8px 32px rgba(0, 0, 0, 0.1)"
    }}>
      <h1 style={{ fontSize: "24px", fontWeight: "bold", color: "#fff", textShadow: "0 2px 4px rgba(0,0,0,0.3)" }}>E-Commerce Store</h1>
      <div>
        {isAuthenticated ? (
          <>
            <span style={{ marginRight: "10px", color: "#fff" }}>Welcome, {user.email}</span>
            <button 
              onClick={logout} 
              style={{ 
                padding: "8px 16px", 
                background: "linear-gradient(135deg, #dc3545, #c82333)", 
                color: "#fff", 
                border: "none", 
                borderRadius: "25px",
                cursor: "pointer",
                boxShadow: "0 4px 15px rgba(220, 53, 69, 0.4)",
                transition: "all 0.3s ease"
              }}
              onMouseOver={(e) => {
                e.target.style.transform = "translateY(-2px)";
                e.target.style.boxShadow = "0 6px 20px rgba(220, 53, 69, 0.6)";
              }}
              onMouseOut={(e) => {
                e.target.style.transform = "translateY(0)";
                e.target.style.boxShadow = "0 4px 15px rgba(220, 53, 69, 0.4)";
              }}
            >
              Logout
            </button>
          </>
        ) : (
          <span style={{ color: "#fff" }}>Please Login</span>
        )}  
      </div>
    </div>
  );
}

export default Navbar;