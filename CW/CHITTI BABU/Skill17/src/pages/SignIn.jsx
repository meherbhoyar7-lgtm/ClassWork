import { useState } from "react"

function SignIn({ switchPage, loginUser }) {
  const [email, setEmail] = useState("")
  const [password, setPassword] = useState("")

  function handleLogin(e) {
    e.preventDefault()

    if (email === "admin@test.com" && password === "1234") {
      loginUser(email)
    } else {
      alert("Invalid Credentials ")
    }
  }

  return (
    <div className="bg-white p-8 rounded-xl shadow-md w-96">
      <h2 className="text-2xl font-bold text-center mb-4">Sign In</h2>

      <form onSubmit={handleLogin} className="space-y-4">
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          className="w-full border p-2 rounded"
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          className="w-full border p-2 rounded"
        />

        <button className="w-full bg-blue-600 text-white p-2 rounded hover:bg-blue-700 transition-colors">
          Login
        </button>
      </form>

      <p className="text-sm text-center mt-4">
        Don't have an account?{" "}
        <button
          onClick={switchPage}
          className="bg-green-600 text-white px-4 py-1 rounded hover:bg-green-700 transition-colors text-sm font-medium"
        >
          Register
        </button>
      </p>
    </div>
  )
}

export default SignIn ;
