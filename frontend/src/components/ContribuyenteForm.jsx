import { useState } from "react";
import axios from "axios";

const API_BASE = "http://localhost:8080/api";

export default function ContribuyenteForm({ email, setEmail, onContribuyenteLoaded }) {
  const [ruc, setRuc] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError("");
    try {
      const resp = await axios.get(`${API_BASE}/contribuyente/${ruc}`);
      onContribuyenteLoaded(resp.data);
    } catch (err) {
      console.error(err);
      const message = err.response?.data?.message || "Error al consultar contribuyente";
      setError(message);
      onContribuyenteLoaded(null);
    } finally {
      setLoading(false);
    }
  };

  return (
    <section>
      <h2>1. Verificar contribuyente (SRI)</h2>
      <form onSubmit={handleSubmit}>
        <div style={{ marginBottom: "0.5rem" }}>
          <label style={{ minWidth: 160, display: "inline-block" }}>Email: </label>
          <input
            type="email"
            required
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
        </div>
        <div style={{ marginBottom: "0.5rem" }}>
          <label style={{ minWidth: 160, display: "inline-block" }}>RUC persona natural: </label>
          <input
            type="text"
            required
            value={ruc}
            onChange={(e) => setRuc(e.target.value)}
          />
        </div>
        <button type="submit" disabled={loading}>
          {loading ? "Consultando..." : "Verificar SRI"}
        </button>
      </form>
      {error && <p style={{ color: "red", marginTop: "0.5rem" }}>{error}</p>}
    </section>
  );
}
