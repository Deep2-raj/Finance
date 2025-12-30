import React, { useState } from "react";

const baseUrl = "http://localhost:8080/api/bank";

function Transfer() {
  const [fromAccount, setFromAccount] = useState("");
  const [toAccount, setToAccount] = useState("");
  const [amount, setAmount] = useState("");
  const [message, setMessage] = useState("");

  const handleTransfer = async () => {
  try {
    const response = await fetch(`${baseUrl}/transfer`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        fromAccount,
        toAccount,
        amount,
      }),
    });

    const text = await response.text();
    setMessage(text);
  } catch (err) {
    setMessage("Error: " + err.message);
  }
};


  return (
    <div className="card mb-3 p-3">
      <h4>TransferAmount</h4>
      <input
        type="text"
        className="form-control mb-2"
        placeholder="From Account"
        value={fromAccount}
        onChange={(e) => setFromAccount(e.target.value)}
      />
      <input
        type="text"
        className="form-control mb-2"
        placeholder="To Account"
        value={toAccount}
        onChange={(e) => setToAccount(e.target.value)}
      />
      <input
        type="number"
        className="form-control mb-2"
        placeholder="Amount"
        value={amount}
        onChange={(e) => setAmount(e.target.value)}
      />

      <button className="btn btn-success" onClick={handleTransfer}>
        Transfer
      </button>
      <div className="mt-2">{message}</div>
    </div>
  );
}

export default Transfer;
