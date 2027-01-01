import { useEffect, useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/products`;
const SUPPLIERS_API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/suppliers`;
const empty = { product_name: "", category: "", description: "", price: "", supplier_id: "" };

function ProductsPage() {
  const [products, setProducts] = useState([]);
  const [suppliers, setSuppliers] = useState([]);
  const [form, setForm] = useState(empty);
  const [editId, setEditId] = useState(null);

  const load = () => fetch(API).then((r) => r.json()).then(setProducts);

  useEffect(() => {
    load();
    fetch(SUPPLIERS_API).then((r) => r.json()).then(setSuppliers);
  }, []);

  const supplierLabel = (id) => {
    const s = suppliers.find((x) => x.supplier_id === id);
    return s ? `${s.supplier_name} (${id})` : id;
  };

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const res = await fetch(editId ? `${API}/${editId}` : API, {
      method: editId ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        ...form,
        price: Number(form.price),
        supplier_id: Number(form.supplier_id),
      }),
    });
    if (!res.ok) {
      alert(
        res.status === 400
          ? "Supplier sahi nahi hai. Dropdown se supplier chuno."
          : "Save nahi hua (status " + res.status + ")"
      );
      return;
    }
    setForm(empty);
    setEditId(null);
    load();
  };

  const handleEdit = (p) => {
    setEditId(p.product_id);
    setForm({
      product_name: p.product_name ?? "",
      category: p.category ?? "",
      description: p.description ?? "",
      price: p.price ?? "",
      supplier_id: String(p.supplier_id ?? ""),
    });
    window.scrollTo(0, 0);
  };

  const handleCancel = () => {
    setEditId(null);
    setForm(empty);
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Is product ko delete karna hai?")) return;
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
    if (res.status === 409) {
      alert("Is product ki inventory entry hai. Pehle Inventory page se use hatao.");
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
      <h2>{editId ? "Edit Product" : "Add Product"}</h2>
      <form className="form" onSubmit={handleSubmit}>
        <input name="product_name" placeholder="Product Name" value={form.product_name} onChange={handleChange} required />
        <input name="category" placeholder="Category" value={form.category} onChange={handleChange} required />
        <input name="description" placeholder="Description" value={form.description} onChange={handleChange} />
        <input name="price" type="number" min="0" step="0.01" placeholder="Price" value={form.price} onChange={handleChange} required />
        <select name="supplier_id" value={form.supplier_id} onChange={handleChange} required>
          <option value="">-- Supplier chuno --</option>
          {suppliers.map((s) => (
            <option key={s.supplier_id} value={s.supplier_id}>
              {s.supplier_id} - {s.supplier_name} ({s.company_name})
            </option>
          ))}
        </select>
        <button type="submit">{editId ? "Update" : "Add"}</button>
        {editId && <button type="button" className="cancel" onClick={handleCancel}>Cancel</button>}
      </form>

      <h2>Products</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>Name</th><th>Category</th><th>Description</th><th>Price (₹)</th><th>Supplier</th><th>Action</th>
          </tr>
        </thead>
        <tbody>
          {products.map((p) => (
            <tr key={p.product_id}>
              <td>{p.product_id}</td>
              <td>{p.product_name}</td>
              <td>{p.category}</td>
              <td>{p.description}</td>
              <td>{p.price}</td>
              <td>{supplierLabel(p.supplier_id)}</td>
              <td>
                <button className="edit" onClick={() => handleEdit(p)}>Edit</button>
                <button className="del" onClick={() => handleDelete(p.product_id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default ProductsPage;