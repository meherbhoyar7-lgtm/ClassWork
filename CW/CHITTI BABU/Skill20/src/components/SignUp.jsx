import React, { useState, useContext } from "react";
import { AuthContext } from '../AuthContext';

function SignUp() {
  const { login } = useContext(AuthContext); // Reuse login for signup (simple demo)
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [showError, setShowError] = useState(false);

  const handleSubmit = (e) => {
    e.preventDefault();
    if (email && password.length >= 6) {
      login(email); // Matches your login(email)
      setShowError(false);
    } else {
      setShowError(true);
    }
  };

  return (
    <div>
      <h2>Sign Up</h2>
      <form onSubmit={handleSubmit}>
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          style={{ display: "block", margin: "10px 0", padding: "10px", width: "300px" }}
          required
        />
        <input
          type="password"
          placeholder="Password (min 6 chars)"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          style={{ display: "block", margin: "10px 0", padding: "10px", width: "300px" }}
          required
        />
        <button type="submit" style={{ padding: "10px 20px", backgroundColor: "#28a745", color: "#fff", border: "none", borderRadius: "4px" }}>
          Sign Up
        </button>
      </form>
      {showError && (
        <p style={{ color: "red", fontSize: "14px", marginTop: "10px" }}>
          Please enter valid email and password (min 6 chars)
        </p>
      )}
    </div>
  );
}

export default SignUp;