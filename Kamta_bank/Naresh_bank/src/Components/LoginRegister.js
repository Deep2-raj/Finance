import React, { useState } from "react";

function LoginRegister({ setLoggedIn }) {
  const [isLogin, setIsLogin] = useState(false); // default show register first
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [fullName, setFullName] = useState("");
  const [email, setEmail] = useState("");
  const [message, setMessage] = useState("");

  const handleSubmit = async () => {
    const url = isLogin
      ? "http://localhost:8080/api/auth/login"
      : "http://localhost:8080/api/auth/register";

    const body = isLogin
      ? { username, password }
      : { username, password, fullName, email };

    try {
      const res = await fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        credentials: "include",
        body: JSON.stringify(body),
      });

      const text = await res.text();
      setMessage(text);

      if (!isLogin && res.ok) {
        // after registration, switch to login form
        setIsLogin(true);
        setMessage("✅ Registration successful! Please login.");
      } else if (isLogin && res.ok) {
        setLoggedIn(true); // successful login
      }
    } catch (err) {
      setMessage("❌ Error: " + err.message);
    }
  };

  return (
    <div style={{ width: 400, margin: "auto", padding: 30, textAlign: "center", border: "1px solid gray", borderRadius: 10 }}>
      <h2>{isLogin ? "Login" : "Register"}</h2>

      {!isLogin && (
        <>
          <input placeholder="Full Name" value={fullName} onChange={(e) => setFullName(e.target.value)} /><br /><br />
          <input placeholder="Email" value={email} onChange={(e) => setEmail(e.target.value)} /><br /><br />
        </>
      )}

      <input placeholder="Username" value={username} onChange={(e) => setUsername(e.target.value)} /><br /><br />
      <input type="password" placeholder="Password" value={password} onChange={(e) => setPassword(e.target.value)} /><br /><br />

      <button onClick={handleSubmit}>{isLogin ? "Login" : "Register"}</button>

      <p style={{ color: message.includes("Error") ? "red" : "green" }}>{message}</p>

      <p>
        {isLogin ? "Don't have an account?" : "Already have an account?"}{" "}
        <button onClick={() => setIsLogin(!isLogin)}>
          {isLogin ? "Register" : "Login"}
        </button>
      </p>
    </div>
  );
}

export default LoginRegister;
