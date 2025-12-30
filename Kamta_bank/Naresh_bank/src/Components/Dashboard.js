import React, { useEffect, useState } from "react";
import CreateAccount from "./CreateAccount";
import DepositWithdraw from "./DepositWithdraw";
import DeleteAccount from "./DeleteAccount";
import Balance from "./Balance";
import Transactions from "./Transactions";
import UpdateLimit from "./UpdateLimit";
import Transfer from "./Transfer";

function Dashboard({ logout }) {
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetch("http://localhost:8080/api/auth/dashboard", {
      credentials: "include",
    })
      .then((res) => {
        if (res.status === 401) {
          logout(); // Redirect to login
          return Promise.reject("Unauthorized access");
        }
        return res.text();
      })
      .then((data) => setMessage(data))
      .catch((err) => setMessage(err.toString()))
      .finally(() => setLoading(false));
  }, [logout]);

  if (loading) {
    return <p style={{ textAlign: "center", marginTop: 50 }}>Loading dashboard...</p>;
  }

  return (
    <div style={{ padding: "20px", fontFamily: "Arial, sans-serif" }}>
      <div style={{ textAlign: "center", marginBottom: "30px" }}>
        <h2>🏦 Chak_BANK </h2>
        <p>{message}</p>
        <button
          onClick={logout}
          style={{
            background: "#e63946",
            color: "#fff",
            border: "none",
            padding: "8px 16px",
            borderRadius: "6px",
            cursor: "pointer",
          }}
        >
          Logout
        </button>
      </div>

      <div
        style={{
          display: "grid",
          gridTemplateColumns: "repeat(auto-fit, minmax(350px, 1fr))",
          gap: "20px",
        }}
      >
        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Create Account</h3>
          <CreateAccount />
        </div>

        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Deposit / Withdraw</h3>
          <DepositWithdraw />
        </div>

        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Check Balance</h3>
          <Balance />
        </div>

        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Transactions</h3>
          <Transactions />
        </div>

        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Update Limit</h3>
          <UpdateLimit />
        </div>

        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Delete Account</h3>
          <DeleteAccount />
        </div>
        <div style={{ border: "1px solid #ccc", borderRadius: "8px", padding: "20px" }}>
          <h3>Transfer</h3>
          <Transfer />
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
