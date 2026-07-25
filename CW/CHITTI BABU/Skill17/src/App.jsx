import { useState, useEffect } from "react"
import SignIn from "./pages/Signin"
import SignUp from "./pages/SignUp"
import Dashboard from "./pages/Dashboard"
import Header from "./components/Header"
import Footer from "./components/Footer"

function App() {
  const [page, setPage] = useState("signin")
  const [isAuth, setIsAuth] = useState(false)

  useEffect(() => {
    const user = localStorage.getItem("user")
    if (user) {
      setIsAuth(true)
      setPage("dashboard")
    }
  }, [])

  function loginUser(email) {
    localStorage.setItem("user", email)
    setIsAuth(true)
    setPage("dashboard")
  }

  function logoutUser() {
    localStorage.removeItem("user")
    setIsAuth(false)
    setPage("signin")
  }

  return (
    <div className="min-h-screen flex flex-col bg-gray-100">
      <Header />

      <main className="flex-grow flex justify-center items-center">
        {!isAuth && page === "signin" && (
          <SignIn switchPage={() => setPage("signup")} loginUser={loginUser} />
        )}

        {!isAuth && page === "signup" && (
          <SignUp switchPage={() => setPage("signin")} />
        )}

        {isAuth && <Dashboard logoutUser={logoutUser} />}
      </main>

      <Footer />
    </div>
  )
}

export default App