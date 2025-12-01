import { useState } from "react";
import ContribuyenteForm from "./components/ContribuyenteForm";
import VehiculoForm from "./components/VehiculoForm";
import LicenciaSection from "./components/LicenciaSection";

const cardStyle = {
  border: "1px solid #ddd",
  borderRadius: "8px",
  padding: "1rem",
  marginBottom: "1rem",
  boxShadow: "0 2px 4px rgba(0,0,0,0.05)",
  backgroundColor: "#fff",
};

function App() {
  const [email, setEmail] = useState("");
  const [contribuyente, setContribuyente] = useState(null);
  const [vehiculo, setVehiculo] = useState(null);
  const [licencia, setLicencia] = useState(null);

  const cedulaDesdeRuc =
    contribuyente && contribuyente.ruc
      ? contribuyente.ruc.substring(0, 10)
      : "";

  return (
    <div
      style={{
        padding: "1rem",
        maxWidth: "1100px",
        margin: "0 auto",
        fontFamily: "system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif",
        backgroundColor: "#f5f5f5",
        minHeight: "100vh",
      }}
    >
      <h1 style={{ textAlign: "center" }}>Consulta SRI / ANT</h1>

      <div style={cardStyle}>
        <ContribuyenteForm
          email={email}
          setEmail={setEmail}
          onContribuyenteLoaded={(data) => {
            setContribuyente(data);
            setVehiculo(null);
            setLicencia(null);
          }}
        />
      </div>

      {contribuyente && (
        <div style={cardStyle}>
          <h2>Datos del contribuyente (SRI)</h2>
          <table>
            <tbody>
              <tr>
                <td><strong>RUC:</strong></td>
                <td>{contribuyente.ruc || "-"}</td>
              </tr>
              <tr>
                <td><strong>Nombre:</strong></td>
                <td>{contribuyente.nombre || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Tipo contribuyente:</strong></td>
                <td>{contribuyente.tipoContribuyente || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Estado:</strong></td>
                <td>{contribuyente.estado || "No disponible"}</td>
              </tr>
            </tbody>
          </table>
          <details style={{ marginTop: "0.5rem" }}>
            <summary>Ver JSON completo del SRI</summary>
            <pre style={{ background: "#f9f9f9", padding: "0.5rem", overflowX: "auto", maxHeight: "220px" }}>
              {contribuyente.jsonOriginal || "Sin contenido"}
            </pre>
          </details>
        </div>
      )}

      {contribuyente && (
        <div style={cardStyle}>
          <VehiculoForm onVehiculoLoaded={(data) => {
            setVehiculo(data);
            setLicencia(null);
          }} />
        </div>
      )}

      {vehiculo && (
        <div style={cardStyle}>
          <h2>Datos del vehículo (SRI)</h2>
          <table>
            <tbody>
              <tr>
                <td><strong>Placa:</strong></td>
                <td>{vehiculo.placa || "-"}</td>
              </tr>
              <tr>
                <td><strong>Marca:</strong></td>
                <td>{vehiculo.marca || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Modelo:</strong></td>
                <td>{vehiculo.modelo || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Año:</strong></td>
                <td>{vehiculo.anio != null ? vehiculo.anio : "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>País:</strong></td>
                <td>{vehiculo.pais || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Clase:</strong></td>
                <td>{vehiculo.clase || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Servicio:</strong></td>
                <td>{vehiculo.servicio || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Cantón:</strong></td>
                <td>{vehiculo.canton || "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Último año pagado:</strong></td>
                <td>{vehiculo.ultimoAnioPagado != null ? vehiculo.ultimoAnioPagado : "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Estado exoneración:</strong></td>
                <td>{vehiculo.estadoExoneracion || "No disponible"}</td>
              </tr>
            </tbody>
          </table>
          <details style={{ marginTop: "0.5rem" }}>
            <summary>Ver JSON completo del vehículo</summary>
            <pre style={{ background: "#f9f9f9", padding: "0.5rem", overflowX: "auto", maxHeight: "220px" }}>
              {vehiculo.jsonOriginal || "Sin contenido"}
            </pre>
          </details>
        </div>
      )}

      {vehiculo && (
        <div style={cardStyle}>
          <LicenciaSection
            cedula={cedulaDesdeRuc}
            onLicenciaLoaded={setLicencia}
          />
        </div>
      )}

      {licencia && (
        <div style={cardStyle}>
          <h2>Puntos de licencia (ANT + caché)</h2>
          <table>
            <tbody>
              <tr>
                <td><strong>Cédula:</strong></td>
                <td>{licencia.cedula || "-"}</td>
              </tr>
              <tr>
                <td><strong>Puntos:</strong></td>
                <td>{licencia.puntos != null ? licencia.puntos : "No disponible"}</td>
              </tr>
              <tr>
                <td><strong>Fuente:</strong></td>
                <td>{licencia.fuente || "-"}</td>
              </tr>
              <tr>
                <td><strong>Última actualización:</strong></td>
                <td>{licencia.fechaActualizacion || "-"}</td>
              </tr>
            </tbody>
          </table>
          <details style={{ marginTop: "0.5rem" }}>
            <summary>Ver HTML completo devuelto por la ANT</summary>
            <pre style={{ background: "#f9f9f9", padding: "0.5rem", overflowX: "auto", maxHeight: "220px" }}>
              {licencia.htmlOriginal || "Sin contenido"}
            </pre>
          </details>
        </div>
      )}
    </div>
  );
}

export default App;
