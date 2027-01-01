import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/suppliers`;
const empty = { supplier_name: "", company_name: "", phone: "", email: "", address: "" };

function SuppliersPage() {
  const [suppliers, setSuppliers] = useState([]);
  const [form, setForm] = useState(empty);
  const [editId, setEditId] = useState(null);

  const load = () => fetch(API).then((r) => r.json()).then(setSuppliers);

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

  const handleEdit = (s) => {
    setEditId(s.supplier_id);
    setForm({
      supplier_name: s.supplier_name ?? "",
      company_name: s.company_name ?? "",
      phone: s.phone ?? "",
      email: s.email ?? "",
      address: s.address ?? "",
    });
    window.scrollTo(0, 0);
  };

  const handleCancel = () => {
    setEditId(null);
    setForm(empty);
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Is supplier ko delete karna hai?")) return;
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
    if (res.status === 409) {
      alert("Is supplier ke products hain, pehle unhe hatao.");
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
      <h2>{editId ? "Edit Supplier" : "Add Supplier"}</h2>
      <form className="form" onSubmit={handleSubmit}>
        <input name="supplier_name" placeholder="Supplier Name" value={form.supplier_name} onChange={handleChange} required />
        <input name="company_name" placeholder="Company Name" value={form.company_name} onChange={handleChange} required />
        <input name="phone" placeholder="Phone" value={form.phone} onChange={handleChange} />
        <input name="email" type="email" placeholder="Email" value={form.email} onChange={handleChange} />
        <input name="address" placeholder="Address" value={form.address} onChange={handleChange} />
        <button type="submit">{editId ? "Update" : "Add"}</button>
        {editId && <button type="button" className="cancel" onClick={handleCancel}>Cancel</button>}
      </form>

      <h2>Suppliers</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>Name</th><th>Company</th><th>Phone</th><th>Email</th><th>Address</th><th>Action</th>
          </tr>
        </thead>
        <tbody>
          {suppliers.map((s) => (
            <tr key={s.supplier_id}>
              <td>{s.supplier_id}</td>
              <td>{s.supplier_name}</td>
              <td>{s.company_name}</td>
              <td>{s.phone}</td>
              <td>{s.email}</td>
              <td>{s.address}</td>
              <td>
                <button className="edit" onClick={() => handleEdit(s)}>Edit</button>
                <button className="del" onClick={() => handleDelete(s.supplier_id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default SuppliersPage;