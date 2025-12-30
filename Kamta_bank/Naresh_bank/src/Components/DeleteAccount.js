import { useState } from "react";

const baseUrl = "http://localhost:8080/api/bank";

function DeleteAccount() {
  const [accountNumber, setAccountNumber] = useState("");
  const [message, setMessage] = useState("");

  const handleDelete = async () => {
    if (!accountNumber) {
      setMessage("⚠️ Please enter an account number.");
      return;
    }

    try {
      const res = await fetch(`${baseUrl}/accounts/${accountNumber}`, {
        method: "DELETE",
        credentials: "include", // ✅ this keeps your session cookie
      });

      if (!res.ok) {
        const errorText = await res.text();
        throw new Error(errorText || "Failed to delete account");
      }

      const text = await res.text();
      setMessage(text || `✅ Account ${accountNumber} deleted successfully!`);
      setAccountNumber("");
    } catch (err) {
      setMessage("❌ Error deleting account: " + err.message);
    }
  };

  return (
    <div className="card mb-3 p-3">
      <h4>Delete Account</h4>
      <input
        type="text"
        className="form-control mb-2"
        placeholder="Enter Account Number"
        value={accountNumber}
        onChange={(e) => setAccountNumber(e.target.value)}
      />
      <button className="btn btn-danger" onClick={handleDelete}>
        Delete Account
      </button>
      {message && <div className="mt-2">{message}</div>}
    </div>
  );
}

export default DeleteAccount;

