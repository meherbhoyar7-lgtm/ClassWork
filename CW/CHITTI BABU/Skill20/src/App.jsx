import React from "react";
import { AuthProvider } from "./AuthContext";  
import Navbar from "./components/Navbar"; 
import SignIn from "./components/SignIn";
import SignUp from "./components/SignUp"; 

function App() {
  return (
    <AuthProvider>
      <Navbar />
      <div style={{ padding: "20px" }}>
        <SignIn />
        <hr />
        <SignUp />
      </div>
    </AuthProvider>
  );
}

export default App;