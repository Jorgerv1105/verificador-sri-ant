import { useState } from "react";
import axios from "axios";

const API_BASE = "http://localhost:8080/api";

export default function VehiculoForm({ onVehiculoLoaded }) {
  const [placa, setPlaca] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError("");
    try {
      const resp = await axios.get(`${API_BASE}/vehiculo/${placa}`);
      onVehiculoLoaded(resp.data);
    } catch (err) {
      console.error(err);
      const message = err.response?.data?.message || "Error al consultar vehículo";
      setError(message);
      onVehiculoLoaded(null);
    } finally {
      setLoading(false);
    }
  };

  return (
    <section>
      <h2>2. Consultar vehículo (SRI)</h2>
      <form onSubmit={handleSubmit}>
        <div style={{ marginBottom: "0.5rem" }}>
          <label style={{ minWidth: 160, display: "inline-block" }}>Placa: </label>
          <input
            type="text"
            required
            value={placa}
            onChange={(e) => setPlaca(e.target.value)}
          />
        </div>
        <button type="submit" disabled={loading}>
          {loading ? "Consultando..." : "Consultar vehículo"}
        </button>
      </form>
      {error && <p style={{ color: "red", marginTop: "0.5rem" }}>{error}</p>}
    </section>
  );
}
