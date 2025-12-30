import React, { useState } from 'react';

const baseUrl = "http://localhost:8080/api/bank";

function Balance() {
  const [accountNumber, setAccountNumber] = useState("");
  const [balance, setBalance] = useState("");

  const getBalance = () => {
    fetch(`${baseUrl}/balance/${accountNumber}`)
      .then(res => res.text())
      .then(data => setBalance(`Balance: ${data}`))
      .catch(err => setBalance(`Error: ${err}`));
  }

  return (
    <div className="card mb-3 p-3">
      <h4>Check Balance</h4>
      <input type="text" className="form-control mb-2" placeholder="Account Number" value={accountNumber} onChange={e => setAccountNumber(e.target.value)} />
      <button className="btn btn-info" onClick={getBalance}>Get Balance</button>
      <div className="mt-2">{balance}</div>
    </div>
  );
}

export default Balance;
