import React, { useState } from "react";

function UpdateLimit() {
  const [accountNumber, setAccountNumber] = useState("");
  const [newLimit, setNewLimit] = useState("");
  const [message, setMessage] = useState("");

  const handleUpdateLimit = async () => {
    if (!accountNumber || !newLimit) {
      setMessage("Please enter both account number and new limit.");
      return;
    }

    try {
    const res = await fetch(`http://localhost:8080/api/bank/accounts/${accountNumber}/updateLimit?newLimit=${newLimit}`, {
      method: "PUT",
    });
    const data = await res.text();
    setMessage(data);
  } catch (err) {
    setMessage("Error: " + err);
  }
      
  };

  return (
    <div style={{ marginTop: "20px" }}>
      <h2>Update Withdrawal/Overdraft Limit</h2>
      <input
        type="text"
        placeholder="Account Number"
        value={accountNumber}
        onChange={(e) => setAccountNumber(e.target.value)}
      />
      <input
        type="number"
        placeholder="New Limit"
        value={newLimit}
        onChange={(e) => setNewLimit(e.target.value)}
      />
      <button onClick={handleUpdateLimit}>Update Limit</button>
      {message && <p>{message}</p>}
    </div>
  );
}

export default UpdateLimit;
