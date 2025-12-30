import React, { useState } from 'react';

const baseUrl = "http://localhost:8080/api/bank";

function CreateAccount() {
  const [accountType, setAccountType] = useState("savings");
  const [ownerName, setOwnerName] = useState("");
  const [accountNumber, setAccountNumber] = useState("");
  const [initialDeposit, setInitialDeposit] = useState("");
  const [limit, setLimit] = useState("");
  const [result, setResult] = useState("");

  const createAccount = () => {
    const url = `${baseUrl}/create/${accountType}?accountNumber=${accountNumber}&ownerName=${ownerName}&initialDeposit=${initialDeposit}&${accountType === 'savings' ? 'withdrawalLimit' : 'overdraftLimit'}=${limit}`;
    
    fetch(url, { method: 'POST' })
      .then(res => res.json())
      .then(data => setResult(`Account created: ${JSON.stringify(data)}`))
      .catch(err => setResult(`Error: ${err}`));
  }

  return (
    <div className="card mb-3 p-3">
      <h4>Create Account</h4>
      <select className="form-select mb-2" value={accountType} onChange={e => setAccountType(e.target.value)}>
        <option value="savings">Savings Account</option>
        <option value="current">Current Account</option>
      </select>
      <input type="text" className="form-control mb-2" placeholder="Owner Name" value={ownerName} onChange={e => setOwnerName(e.target.value)} />
      <input type="text" className="form-control mb-2" placeholder="Account Number" value={accountNumber} onChange={e => setAccountNumber(e.target.value)} />
      <input type="number" className="form-control mb-2" placeholder="Initial Deposit" value={initialDeposit} onChange={e => setInitialDeposit(e.target.value)} />
      <input type="number" className="form-control mb-2" placeholder="Withdrawal/Overdraft Limit" value={limit} onChange={e => setLimit(e.target.value)} />
      <button className="btn btn-primary" onClick={createAccount}>Create Account</button>
      <div className="mt-2">{result}</div>
    </div>
  );
}

export default CreateAccount;
