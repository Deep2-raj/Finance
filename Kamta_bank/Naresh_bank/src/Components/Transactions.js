import React, { useState } from "react";

const baseUrl = "http://localhost:8080/api/bank";

function Transactions() {
  const [accountNumber, setAccountNumber] = useState("");
  const [transactions, setTransactions] = useState([]);
  const [error, setError] = useState("");

  const getTransactions = () => {
    if (!accountNumber) {
      setError("Please enter account number");
      return;
    }

    fetch(`${baseUrl}/transactions/${accountNumber}`)
      .then((res) => {
        if (!res.ok) {
          throw new Error("Failed to fetch transactions");
        }
        return res.json();
      })
      .then((data) => {
        setTransactions(data);
        setError("");
      })
      .catch((err) => setError(err.message));
  };

  return (
    <div className="card mb-3 p-3">
      <h4>Transactions</h4>

      <input
        type="text"
        className="form-control mb-2"
        placeholder="Account Number"
        value={accountNumber}
        onChange={(e) => setAccountNumber(e.target.value)}
      />

      <button className="btn btn-secondary mb-2" onClick={getTransactions}>
        Show Transactions
      </button>

      {error && <p style={{ color: "red" }}>{error}</p>}

      {transactions.length > 0 && (
        <table className="table table-bordered table-striped mt-3">
          <thead>
            <tr>
              <th>Date & Time</th>
              <th>Type</th>
              <th>Amount</th>
              <th>Cheque No</th>
            </tr>
          </thead>
          <tbody>
            {transactions.map((t) => (
              <tr key={t.id}>
                <td>{new Date(t.date).toLocaleString()}</td>
                <td>{t.type}</td>
                <td>{t.amount}</td>
                <td>{t.chequeNo ? t.chequeNo : "CASH"}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

      {transactions.length === 0 && !error && (
        <p className="mt-2">No transactions found</p>
      )}
    </div>
  );
}

export default Transactions;
