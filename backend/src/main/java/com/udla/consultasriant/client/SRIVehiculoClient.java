package com.udla.consultasriant.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.udla.consultasriant.dto.VehiculoDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class SRIVehiculoClient {

    private static final String BASE_URL =
        "https://srienlinea.sri.gob.ec/sri-matriculacion-vehicular-recaudacion-servicio-internet/rest/BaseVehiculo";

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public SRIVehiculoClient() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public VehiculoDTO obtenerPorPlaca(String placa) {
        String url = BASE_URL + "/obtenerPorNumeroPlacaOPorNumeroCampvOPorNumeroCpn?numeroPlacaCampvCpn=" + placa;
        String body = restTemplate.getForObject(url, String.class);

        VehiculoDTO dto = new VehiculoDTO();
        dto.setJsonOriginal(body);

        if (body == null || body.isEmpty()) {
            return dto;
        }

        try {
            JsonNode root = objectMapper.readTree(body);
            JsonNode v = root;
            if (root.isArray() && root.size() > 0) {
                v = root.get(0);
            }

            dto.setPlaca(getText(v, "numeroPlaca"));
            dto.setMarca(getText(v, "descripcionMarca"));
            dto.setModelo(getText(v, "descripcionModelo"));
            if (v.hasNonNull("anioAuto")) {
                dto.setAnio(v.get("anioAuto").asInt());
            }
            dto.setPais(getText(v, "descripcionPais"));
            if (v.hasNonNull("ultimoAnioPagado")) {
                dto.setUltimoAnioPagado(v.get("ultimoAnioPagado").asInt());
            }
            dto.setClase(getText(v, "nombreClase"));
            dto.setServicio(getText(v, "descripcionServicio"));
            dto.setCanton(getText(v, "descripcionCanton"));
            dto.setEstadoExoneracion(getText(v, "estadoExoneracion"));
        } catch (Exception e) {
            // dejamos jsonOriginal para inspección
        }

        return dto;
    }

    private String getText(JsonNode node, String key) {
        if (node == null) return null;
        JsonNode child = node.get(key);
        if (child == null || child.isNull()) return null;
        return child.isTextual() ? child.asText() : child.toString();
    }
}
