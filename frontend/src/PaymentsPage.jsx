import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/payments`;
const ORDERS_API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/orders`;
const METHODS = ["Cash", "UPI", "Card", "Net Banking", "Cheque"];
const STATUSES = ["Pending", "Paid", "Failed"];

const formatDate = (v) => {
  if (!v) return "-";
  const d = new Date(v);
  return isNaN(d) ? String(v) : d.toLocaleString("en-IN");
};

function PaymentsPage() {
  const [payments, setPayments] = useState([]);
  const [orders, setOrders] = useState([]);
  const [orderId, setOrderId] = useState("");
  const [amount, setAmount] = useState("");
  const [method, setMethod] = useState("");

  const load = () => fetch(API).then((r) => r.json()).then(setPayments);

  useEffect(() => {
    load();
    fetch(ORDERS_API).then((r) => r.json()).then(setOrders);
  }, []);

  const handleOrderChange = (e) => {
    const id = e.target.value;
    setOrderId(id);
    const order = orders.find((o) => String(o.order_id) === id);
    if (order) setAmount(order.total_amount);
  };

  const handleAdd = async (e) => {
    e.preventDefault();
    const res = await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        order_id: Number(orderId),
        amount: Number(amount),
        payment_method: method,
      }),
    });
    if (!res.ok) {
      alert(
        res.status === 400
          ? "Order, amount ya method galat hai (amount 0 se zyada hona chahiye)"
          : "Payment add nahi hui (status " + res.status + ")"
      );
      return;
    }
    setOrderId("");
    setAmount("");
    setMethod("");
    load();
  };

  const handleStatus = async (id, status) => {
    const res = await fetch(`${API}/${id}/status`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ payment_status: status }),
    });
    if (!res.ok) {
      alert("Status update nahi hua (status " + res.status + ")");
    }
    load();
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Is payment ko delete karna hai?")) return;
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
    if (!res.ok) {
      alert("Delete nahi hua (status " + res.status + ")");
      return;
    }
    load();
  };

  return (
    <div>
      <h2>Add Payment</h2>
      <form className="form" onSubmit={handleAdd}>
        <select value={orderId} onChange={handleOrderChange} required>
          <option value="">-- Order chuno --</option>
          {orders.map((o) => (
            <option key={o.order_id} value={o.order_id}>
              #{o.order_id} - {o.shop_name || `Retailer ${o.retailer_id}`} - ₹{o.total_amount}
            </option>
          ))}
        </select>
        <input
          type="number"
          min="0.01"
          step="0.01"
          placeholder="Amount (₹)"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          required
        />
        <select value={method} onChange={(e) => setMethod(e.target.value)} required>
          <option value="">-- Payment method --</option>
          {METHODS.map((m) => (
            <option key={m} value={m}>{m}</option>
          ))}
        </select>
        <button type="submit">Add Payment</button>
      </form>

      <h2>Payments</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>Order</th><th>Retailer</th><th>Date</th><th>Amount (₹)</th><th>Method</th><th>Status</th><th>Action</th>
          </tr>
        </thead>
        <tbody>
          {payments.map((p) => (
            <tr key={p.payment_id}>
              <td>{p.payment_id}</td>
              <td>#{p.order_id}</td>
              <td>{p.shop_name || "-"}</td>
              <td>{formatDate(p.payment_date)}</td>
              <td>{p.amount}</td>
              <td>{p.payment_method}</td>
              <td>
                <select value={p.payment_status} onChange={(e) => handleStatus(p.payment_id, e.target.value)}>
                  {[...new Set([...STATUSES, p.payment_status])].map((s) => (
                    <option key={s} value={s}>{s}</option>
                  ))}
                </select>
              </td>
              <td><button className="del" onClick={() => handleDelete(p.payment_id)}>Delete</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default PaymentsPage;