import { useState } from "react";
import axios from "axios";

const API_BASE = "http://localhost:8080/api";

export default function LicenciaSection({ cedula, onLicenciaLoaded }) {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleClick = async () => {
    if (!cedula) {
      setError("No se pudo obtener la cédula desde el RUC. Verifica que el RUC sea válido.");
      return;
    }
    setLoading(true);
    setError("");
    try {
      const resp = await axios.get(`${API_BASE}/licencia/${cedula}`);
      onLicenciaLoaded(resp.data);
    } catch (err) {
      console.error(err);
      const message = err.response?.data?.message || "Error al consultar licencia";
      setError(message);
      onLicenciaLoaded(null);
    } finally {
      setLoading(false);
    }
  };

  return (
    <section>
      <h2>3. Consultar puntos de licencia (ANT)</h2>
      <p>
        Cédula detectada (primeros 10 dígitos del RUC):{" "}
        <strong>{cedula || "No disponible"}</strong>
      </p>
      <button onClick={handleClick} disabled={loading}>
        {loading ? "Consultando..." : "Consultar ANT"}
      </button>
      {error && <p style={{ color: "red", marginTop: "0.5rem" }}>{error}</p>}
    </section>
  );
}
