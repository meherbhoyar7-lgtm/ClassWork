import Header from "./components/Header.jsx";
import Footer from "./components/Footer.jsx";
import Home from "./pages/Home.jsx";
import Profile from "./pages/Profile";
import Dashboard from "./pages/Dashboard";
import { UserProvider } from "./context/UserContext";

function App() {
  return (
    <UserProvider>
      <Header />
      <Home />
      <Profile />
      <Dashboard />
      <Footer />
    </UserProvider>
  );
}

export default App;
