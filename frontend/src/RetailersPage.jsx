import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/retailers`;
const empty = { retailer_name: "", shop_name: "", phone: "", email: "", address: "" };

function RetailersPage() {
  const [retailers, setRetailers] = useState([]);
  const [form, setForm] = useState(empty);
  const [editId, setEditId] = useState(null);

  const load = () => fetch(API).then((r) => r.json()).then(setRetailers);

  useEffect(() => {
    load();
  }, []);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const res = await fetch(editId ? `${API}/${editId}` : API, {
      method: editId ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(form),
    });
    if (!res.ok) {
      alert("Save nahi hua (status " + res.status + ")");
      return;
    }
    setForm(empty);
    setEditId(null);
    load();
  };

  const handleEdit = (r) => {
    setEditId(r.retailer_id);
    setForm({
      retailer_name: r.retailer_name ?? "",
      shop_name: r.shop_name ?? "",
      phone: r.phone ?? "",
      email: r.email ?? "",
      address: r.address ?? "",
    });
    window.scrollTo(0, 0);
  };

  const handleCancel = () => {
    setEditId(null);
    setForm(empty);
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Is retailer ko delete karna hai?")) return;
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
    if (res.status === 409) {
      alert("Is retailer ke orders hain, pehle unhe hatao.");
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
      <h2>{editId ? "Edit Retailer" : "Add Retailer"}</h2>
      <form className="form" onSubmit={handleSubmit}>
        <input name="retailer_name" placeholder="Retailer Name" value={form.retailer_name} onChange={handleChange} required />
        <input name="shop_name" placeholder="Shop Name" value={form.shop_name} onChange={handleChange} required />
        <input name="phone" placeholder="Phone" value={form.phone} onChange={handleChange} />
        <input name="email" type="email" placeholder="Email" value={form.email} onChange={handleChange} />
        <input name="address" placeholder="Address" value={form.address} onChange={handleChange} />
        <button type="submit">{editId ? "Update" : "Add"}</button>
        {editId && <button type="button" className="cancel" onClick={handleCancel}>Cancel</button>}
      </form>

      <h2>Retailers</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>Name</th><th>Shop</th><th>Phone</th><th>Email</th><th>Address</th><th>Action</th>
          </tr>
        </thead>
        <tbody>
          {retailers.map((r) => (
            <tr key={r.retailer_id}>
              <td>{r.retailer_id}</td>
              <td>{r.retailer_name}</td>
              <td>{r.shop_name}</td>
              <td>{r.phone}</td>
              <td>{r.email}</td>
              <td>{r.address}</td>
              <td>
                <button className="edit" onClick={() => handleEdit(r)}>Edit</button>
                <button className="del" onClick={() => handleDelete(r.retailer_id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default RetailersPage;