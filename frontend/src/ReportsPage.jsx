import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/reports`;
const money = (v) => "₹" + Number(v ?? 0).toLocaleString("en-IN");

function ReportsPage() {
  const [data, setData] = useState(null);
  const [error, setError] = useState(false);

  const load = () => {
    setError(false);
    fetch(API)
      .then((r) => {
        if (!r.ok) throw new Error();
        return r.json();
      })
      .then(setData)
      .catch(() => setError(true));
  };

  useEffect(() => {
    load();
  }, []);

  if (error) return <p>Reports load nahi hui. Backend chalu hai? <button onClick={load}>Retry</button></p>;
  if (!data) return <p>Loading...</p>;

  const cards = [
    { label: "Total Products", value: data.total_products },
    { label: "Total Suppliers", value: data.total_suppliers },
    { label: "Total Retailers", value: data.total_retailers },
    { label: "Total Orders", value: data.total_orders },
    { label: "Total Order Value", value: money(data.order_value) },
    { label: "Total Payments", value: money(data.payment_amount) },
  ];

  return (
    <div>
      <button onClick={load}>Refresh</button>

      <div className="cards">
        {cards.map((c) => (
          <div className="card" key={c.label}>
            <div className="num">{c.value}</div>
            <div className="lbl">{c.label}</div>
          </div>
        ))}
      </div>

      <h2>Available Stock Report</h2>
      <table>
        <thead>
          <tr><th>Product</th><th>Available Stock</th></tr>
        </thead>
        <tbody>
          {data.stock.map((s, i) => (
            <tr key={i}>
              <td>{s.product_name}</td>
              <td className={s.quantity < 10 ? "low" : ""}>{s.quantity}</td>
            </tr>
          ))}
        </tbody>
      </table>

      <h2>Payment Report</h2>
      <table>
        <thead>
          <tr><th>Payment ID</th><th>Order ID</th><th>Amount (₹)</th><th>Method</th><th>Status</th></tr>
        </thead>
        <tbody>
          {data.payments.map((p) => (
            <tr key={p.payment_id}>
              <td>{p.payment_id}</td>
              <td>#{p.order_id}</td>
              <td>{p.amount}</td>
              <td>{p.payment_method}</td>
              <td>{p.payment_status}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default ReportsPage;