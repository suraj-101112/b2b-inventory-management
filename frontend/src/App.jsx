import { useState } from "react";
import "./App.css";
import LoginPage from "./LoginPage";
import ProductsPage from "./ProductsPage";
import SuppliersPage from "./SuppliersPage";
import RetailersPage from "./RetailersPage";
import InventoryPage from "./InventoryPage";
import OrdersPage from "./OrdersPage";
import PaymentsPage from "./PaymentsPage";
import ReportsPage from "./ReportsPage";

const tabs = [
  { key: "products", label: "Products" },
  { key: "suppliers", label: "Suppliers" },
  { key: "retailers", label: "Retailers" },
  { key: "inventory", label: "Inventory" },
  { key: "orders", label: "Orders" },
  { key: "payments", label: "Payments" },
  { key: "reports", label: "Reports" },
];

function App() {
  const [tab, setTab] = useState("products");
  const [user, setUser] = useState(() => sessionStorage.getItem("admin_name"));

  const handleLogin = (name) => {
    sessionStorage.setItem("admin_name", name);
    setUser(name);
  };

  const handleLogout = () => {
    sessionStorage.removeItem("admin_name");
    setUser(null);
    setTab("products");
  };

  if (!user) {
    return <LoginPage onLogin={handleLogin} />;
  }

  return (
    <div className="page">
      <div className="topbar">
        <span>Welcome, {user}</span>
        <button className="cancel" onClick={handleLogout}>Logout</button>
      </div>

      <h1>B2B Inventory Management System</h1>

      <nav className="nav">
        {tabs.map((t) => (
          <button
            key={t.key}
            className={tab === t.key ? "active" : ""}
            onClick={() => setTab(t.key)}
          >
            {t.label}
          </button>
        ))}
      </nav>

      {tab === "products" && <ProductsPage />}
      {tab === "suppliers" && <SuppliersPage />}
      {tab === "retailers" && <RetailersPage />}
      {tab === "inventory" && <InventoryPage />}
      {tab === "orders" && <OrdersPage />}
      {tab === "payments" && <PaymentsPage />}
      {tab === "reports" && <ReportsPage />}
    </div>
  );
}

export default App;