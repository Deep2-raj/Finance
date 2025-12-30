import React, { useEffect, useState } from "react";
import LoginRegister from "./Components/LoginRegister";
import Dashboard from "./Components/Dashboard";
import ErrorBoundary from "./Components/ErrorBoundary";

function App() {
  const [loggedIn, setLoggedIn] = useState(false);
  const [loading, setLoading] = useState(true);

  // Check session on app load
  useEffect(() => {
    fetch("http://localhost:8080/api/auth/dashboard", {
      credentials: "include",
    })
      .then((res) => {
        if (res.ok) setLoggedIn(true);
        setLoading(false);
      })
      .catch(() => setLoggedIn(false))
      .finally(() => setLoading(false));
  }, []);

  const logout = async () => {
    await fetch("http://localhost:8080/api/auth/logout", {
      method: "POST",
      credentials: "include",
    });
    setLoggedIn(false);
  };

  if (loading) {
    return <p style={{ textAlign: "center", marginTop: 50 }}>Checking session...</p>;
  }

  return (
    <div>
      {loggedIn ? (
        <ErrorBoundary>
          <Dashboard logout={logout} />
        </ErrorBoundary>
      ) : (
        <LoginRegister setLoggedIn={setLoggedIn} />
      )}
    </div>
  );
}

export default App;
