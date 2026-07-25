import Header from "./components/Header";
import Footer from "./components/Footer";
import Home from "./pages/Home";
import Dashboard from "./pages/Dashboard";
import Profile from "./pages/Profile";

function App() {
  return (
    <>
      <Header />

      <main className="app-shell">
        <section style={{ marginBottom: "32px" }}>
          <Home />
        </section>

        <section style={{ marginBottom: "32px" }}>
          <Dashboard />
        </section>

        <section>
          <Profile />
        </section>
      </main>

      <Footer />
    </>
  );
}

export default App;
