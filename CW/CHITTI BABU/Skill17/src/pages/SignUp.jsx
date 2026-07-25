import { useState } from "react"

function SignUp({ switchPage }) {
  const [name, setName] = useState("")
  const [email, setEmail] = useState("")
  const [password, setPassword] = useState("")

  function handleSignup(e) {
    e.preventDefault()
    alert("Account Created Successfully 🎉")
    switchPage()
  }

  return (
    <div className="bg-white p-8 rounded-xl shadow-md w-96">
      <h2 className="text-2xl font-bold text-center mb-4">Sign Up</h2>

      <form onSubmit={handleSignup} className="space-y-4">
        <input type="text" placeholder="Full Name" value={name}
          onChange={(e) => setName(e.target.value)} className="w-full border p-2 rounded" />

        <input type="email" placeholder="Email" value={email}
          onChange={(e) => setEmail(e.target.value)} className="w-full border p-2 rounded" />

        <input type="password" placeholder="Password" value={password}
          onChange={(e) => setPassword(e.target.value)} className="w-full border p-2 rounded" />

        <button className="w-full bg-green-600 text-white p-2 rounded">
          Register
        </button>
      </form>
    </div>
  )
}

export default SignUp