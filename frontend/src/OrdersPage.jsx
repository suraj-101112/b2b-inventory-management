import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/orders`;
const RETAILERS_API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/retailers`;
const STATUSES = ["Pending", "Confirmed", "Shipped", "Delivered", "Cancelled"];

const formatDate = (v) => {
  if (!v) return "-";
  const d = new Date(v);
  return isNaN(d) ? String(v) : d.toLocaleString("en-IN");
};

function OrdersPage() {
  const [orders, setOrders] = useState([]);
  const [retailers, setRetailers] = useState([]);
  const [retailerId, setRetailerId] = useState("");
  const [amount, setAmount] = useState("");

  const load = () => fetch(API).then((r) => r.json()).then(setOrders);

  useEffect(() => {
    load();
    fetch(RETAILERS_API).then((r) => r.json()).then(setRetailers);
  }, []);

  const handleAdd = async (e) => {
    e.preventDefault();
    const res = await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ retailer_id: Number(retailerId), total_amount: Number(amount) }),
    });
    if (!res.ok) {
      alert(
        res.status === 400
          ? "Retailer ya amount galat hai (amount 0 se zyada hona chahiye)"
          : "Order add nahi hua (status " + res.status + ")"
      );
      return;
    }
    setRetailerId("");
    setAmount("");
    load();
  };

  const handleStatus = async (id, status) => {
    const res = await fetch(`${API}/${id}/status`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ order_status: status }),
    });
    if (!res.ok) {
      alert("Status update nahi hua (status " + res.status + ")");
    }
    load();
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Is order ko delete karna hai?")) return;
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
    if (res.status === 409) {
      alert("Is order ke payments hain, pehle unhe hatao.");
      return;
    }
    if (!res.ok) {
      alert("Delete nahi hua (status " + res.status + ")");
      return;
    }
    load();
  };

  return (
    <div>
      <h2>Add Order</h2>
      <form className="form" onSubmit={handleAdd}>
        <select value={retailerId} onChange={(e) => setRetailerId(e.target.value)} required>
          <option value="">-- Retailer chuno --</option>
          {retailers.map((r) => (
            <option key={r.retailer_id} value={r.retailer_id}>
              {r.retailer_id} - {r.shop_name} ({r.retailer_name})
            </option>
          ))}
        </select>
        <input
          type="number"
          min="0.01"
          step="0.01"
          placeholder="Total Amount (₹)"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          required
        />
        <button type="submit">Add Order</button>
      </form>

      <h2>Orders</h2>
      <table>
        <thead>
          <tr>
            <th>Order ID</th><th>Retailer</th><th>Date</th><th>Amount (₹)</th><th>Status</th><th>Action</th>
          </tr>
        </thead>
        <tbody>
          {orders.map((o) => (
            <tr key={o.order_id}>
              <td>{o.order_id}</td>
              <td>{o.shop_name ? `${o.shop_name} (${o.retailer_name})` : `ID ${o.retailer_id}`}</td>
              <td>{formatDate(o.order_date)}</td>
              <td>{o.total_amount}</td>
              <td>
                <select value={o.order_status} onChange={(e) => handleStatus(o.order_id, e.target.value)}>
                  {[...new Set([...STATUSES, o.order_status])].map((s) => (
                    <option key={s} value={s}>{s}</option>
                  ))}
                </select>
              </td>
              <td><button className="del" onClick={() => handleDelete(o.order_id)}>Delete</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default OrdersPage;