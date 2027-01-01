import { useState } from "react";

const API = `${import.meta.env.VITE_API_BASE_URL || "http://localhost:8080"}/api/auth/login`;

const COLORS = {
  blue: "#3F6C9B",
  red: "#B9473A",
  green: "#4A8466",
  ochre: "#D7A23F",
};

const crates = [
  { name: "Laptop", qty: 12, x: 70, y: 86, w: 140, h: 84, color: "blue" },
  { name: "Keyboard", qty: 48, x: 222, y: 110, w: 160, h: 60, color: "ochre" },
  { name: "Webcam", qty: 22, x: 394, y: 98, w: 104, h: 72, color: "green" },
  { name: "Headphones", qty: 30, x: 70, y: 200, w: 130, h: 100, color: "red" },
  { name: "Mouse", qty: 7, x: 212, y: 236, w: 100, h: 64, color: "blue", low: true },
  { name: "Keyboard", qty: 36, x: 324, y: 222, w: 170, h: 78, color: "green" },
  { name: "Webcam", qty: 18, x: 70, y: 360, w: 110, h: 70, color: "ochre" },
  { name: "Laptop", qty: 20, x: 192, y: 334, w: 150, h: 96, color: "red" },
  { name: "Headphones", qty: 25, x: 354, y: 348, w: 140, h: 82, color: "blue" },
];

function Crate({ name, qty, x, y, w, h, color, low }) {
  return (
    <g>
      <rect x={x} y={y} width={w} height={h} rx="3" fill={COLORS[color]} />
      <rect x={x} y={y} width={w} height="7" rx="3" fill="rgba(255,255,255,0.22)" />
      <line x1={x} x2={x + w} y1={y + 18} y2={y + 18} stroke="rgba(0,0,0,0.22)" strokeWidth="2" />
      <rect x={x + 10} y={y + h - 32} width={w - 20} height="22" rx="2" fill="#F7F8F9" />
      <text x={x + 18} y={y + h - 17} fontSize="12" fontWeight="600" fill="#1B2733">
        {name}
      </text>
      <text
        x={x + w - 18}
        y={y + h - 17}
        fontSize="12"
        fontWeight="700"
        textAnchor="end"
        fill={low ? "#B3261E" : "#1B2733"}
      >
        {qty}
      </text>
      {low && (
        <g>
          <rect x={x + w - 34} y={y - 9} width="38" height="17" rx="2" fill="#B3261E" />
          <text x={x + w - 15} y={y + 3} fontSize="10" fontWeight="700" textAnchor="middle" fill="#fff">
            Low
          </text>
        </g>
      )}
    </g>
  );
}

function LoginPage({ onLogin }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [show, setShow] = useState(false);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const [shake, setShake] = useState(false);

  const fail = (msg) => {
    setError(msg);
    setShake(true);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      const res = await fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password }),
      });
      if (res.status === 401) {
        fail("Invalid Username or Password!");
      } else if (!res.ok) {
        fail("Server error (status " + res.status + ")");
      } else {
        const data = await res.json();
        onLogin(data.full_name || username);
      }
    } catch {
      fail("Backend se connect nahi ho paya. Server chalu hai?");
    }
    setLoading(false);
  };

  return (
    <div className="lg">
      <section className="lg-side">
        <h1 className="lg-headline">Know what’s on every shelf.</h1>
        <p className="lg-sub">Products, stock, orders and payments, in one place.</p>

        <svg
          className="lg-rack"
          viewBox="0 0 560 464"
          role="img"
          aria-label="Warehouse rack stacked with crates of laptops, keyboards, mice, headphones and webcams"
        >
          <rect x="40" y="56" width="12" height="396" fill="#2A4766" />
          <rect x="508" y="56" width="12" height="396" fill="#2A4766" />
          {[170, 300, 430].map((y) => (
            <rect key={y} x="40" y={y} width="480" height="10" fill="#E07A1F" />
          ))}
          {crates.map((c) => (
            <Crate key={`${c.name}-${c.x}-${c.y}`} {...c} />
          ))}
          <rect x="34" y="452" width="24" height="6" fill="#1B2733" />
          <rect x="502" y="452" width="24" height="6" fill="#1B2733" />
          <rect x="0" y="458" width="560" height="6" fill="#E3B93C" />
        </svg>
      </section>

      <main className="lg-main">
        <div
          className={"lg-formwrap" + (shake ? " shake" : "")}
          onAnimationEnd={() => setShake(false)}
        >
          <h2 className="lg-title">Admin login</h2>
          <form onSubmit={handleSubmit}>
            <label htmlFor="lg-user">Username</label>
            <input
              id="lg-user"
              autoFocus
              autoComplete="username"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
            />

            <label htmlFor="lg-pass">Password</label>
            <div className="lg-passrow">
              <input
                id="lg-pass"
                type={show ? "text" : "password"}
                autoComplete="current-password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
              <button
                type="button"
                className="lg-toggle"
                aria-pressed={show}
                onClick={() => setShow(!show)}
              >
                {show ? "Hide" : "Show"}
              </button>
            </div>

            {error && (
              <div className="lg-error" role="alert">
                {error}
              </div>
            )}

            <button type="submit" className="lg-btn" disabled={loading}>
              {loading ? "Checking..." : "Login"}
            </button>
          </form>
        </div>
      </main>
          </div>
  );
}

export default LoginPage;