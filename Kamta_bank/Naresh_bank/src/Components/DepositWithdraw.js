import React, { useState } from 'react';

const baseUrl = "http://localhost:8080/api/bank";

function DepositWithdraw() {
  const [accountNumber, setAccountNumber] = useState("");
  const [amount, setAmount] = useState("");
  const [chequeNo, setchequeNo] = useState("");
  const [result, setResult] = useState("");

  const deposit = () => {
    fetch(`${baseUrl}/deposit?accountNumber=${accountNumber}&amount=${amount}&chequeNo=${chequeNo}`, { method: 'POST' })
      .then(res => res.text())
      .then(data => setResult(data))
      .catch(err => setResult(`Error: ${err}`));
  }

  const withdraw = () => {
    fetch(`${baseUrl}/withdraw?accountNumber=${accountNumber}&amount=${amount}&chequeNo`, { method: 'POST' })
      .then(res => res.text())
      .then(data => setResult(data))
      .catch(err => setResult(`Error: ${err}`));
  }

  return (
    <div className="card mb-3 p-3">
      <h4>Deposit / Withdraw</h4>
      <input type="text" className="form-control mb-2" placeholder="Account Number" value={accountNumber} onChange={e => setAccountNumber(e.target.value)} />
      <input type="text" className="form-control mb-2" placeholder="Cheque Number" value={chequeNo} onChange={e => setchequeNo(e.target.value)} />
      <input type="number" className="form-control mb-2" placeholder="Amount" value={amount} onChange={e => setAmount(e.target.value)} />
      <button className="btn btn-success me-2" onClick={deposit}>Deposit</button>
      <button className="btn btn-danger" onClick={withdraw}>Withdraw</button>
      <div className="mt-2">{result}</div>
    </div>
  );
}

export default DepositWithdraw;
