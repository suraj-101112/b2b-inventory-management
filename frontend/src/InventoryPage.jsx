import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_URL || "http://localhost:8080"}/api/inventory`;
const PRODUCTS_API = `${import.meta.env.VITE_API_URL || "http://localhost:8080"}/api/products`;

const formatDate = (v) => {
  if (!v) return "-";
  const d = new Date(v);
  return isNaN(d) ? String(v) : d.toLocaleString("en-IN");
};

function InventoryPage() {
  const [items, setItems] = useState([]);
  const [products, setProducts] = useState([]);
  const [productId, setProductId] = useState("");
  const [quantity, setQuantity] = useState("");

  const load = () => fetch(API).then((r) => r.json()).then(setItems);

  useEffect(() => {
    load();
    fetch(PRODUCTS_API).then((r) => r.json()).then(setProducts);
  }, []);

  const handleAdd = async (e) => {
    e.preventDefault();
    const res = await fetch(`${API}/add-stock`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ product_id: Number(productId), quantity: Number(quantity) }),
    });
    if (!res.ok) {
      alert(
        res.status === 400
          ? "Invalid product or quantity (quantity 0 se zyada honi chahiye)"
          : "Stock could not be added (status " + res.status + ")"
      );
      return;
    }
    setProductId("");
    setQuantity("");
    load();
  };

  const handleSet = async (item) => {
    const input = window.prompt(`${item.product_name} Enter the new stock quantity for?`, item.quantity);
    if (input === null) return;
    const q = Number(input);
    if (input.trim() === "" || !Number.isInteger(q) || q < 0) {
      alert("Enter a whole number that is 0 or greater");
      return;
    }
    const res = await fetch(`${API}/${item.product_id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ quantity: q }),
    });
    if (!res.ok) {
      alert("Update failed (status " + res.status + ")");
      return;
    }
    load();
  };

  const handleDelete = async (item) => {
    if (!window.confirm(`${item.product_name} Do you want to delete the inventory entry for?`)) return;
    const res = await fetch(`${API}/${item.product_id}`, { method: "DELETE" });
    if (!res.ok) {
      alert("Delete failed (status " + res.status + ")");
      return;
    }
    load();
  };

  return (
    <div>
      <h2>Add Stock</h2>
      <form className="form" onSubmit={handleAdd}>
        <select value={productId} onChange={(e) => setProductId(e.target.value)} required>
          <option value="">-- Product chuno --</option>
          {products.map((p) => (
            <option key={p.product_id} value={p.product_id}>
              {p.product_id} - {p.product_name}
            </option>
          ))}
        </select>
        <input
          type="number"
          min="1"
          placeholder="Quantity to add"
          value={quantity}
          onChange={(e) => setQuantity(e.target.value)}
          required
        />
        <button type="submit">Add Stock</button>
      </form>

      <h2>Inventory</h2>
      <table>
        <thead>
          <tr>
            <th>Product ID</th><th>Product</th><th>Quantity</th><th>Last Updated</th><th>Action</th>
          </tr>
        </thead>
        <tbody>
          {items.map((i) => (
            <tr key={i.inventory_id}>
              <td>{i.product_id}</td>
              <td>{i.product_name}</td>
              <td className={i.quantity < 10 ? "low" : ""}>{i.quantity}</td>
              <td>{formatDate(i.last_updated)}</td>
              <td>
                <button className="edit" onClick={() => handleSet(i)}>Set Qty</button>
                <button className="del" onClick={() => handleDelete(i)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default InventoryPage;