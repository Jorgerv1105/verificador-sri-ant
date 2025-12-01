package com.udla.consultasriant.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.udla.consultasriant.dto.ContribuyenteDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class SRIContribuyenteClient {

    private static final String BASE_URL =
        "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente";

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public SRIContribuyenteClient() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public boolean existePorNumeroRuc(String ruc) {
        String url = BASE_URL + "/existePorNumeroRuc?numeroRuc=" + ruc;
        String response = restTemplate.getForObject(url, String.class);
        if (response == null) {
            return false;
        }
        return Boolean.parseBoolean(response.trim());
    }

    public ContribuyenteDTO obtenerPorNumeroRuc(String ruc) {
        String url = BASE_URL + "/obtenerPorNumerosRuc?ruc=" + ruc;
        String body = restTemplate.getForObject(url, String.class);

        ContribuyenteDTO dto = new ContribuyenteDTO();
        dto.setRuc(ruc);
        dto.setJsonOriginal(body);

        if (body == null || body.isEmpty()) {
            return dto;
        }

        try {
            JsonNode root = objectMapper.readTree(body);

            String nombre = findFirstByKeys(root,
                    "razonSocial", "nombre", "nombreComercial");
            String tipo = findFirstByKeys(root,
                    "tipoContribuyente", "tipoPersona", "tipo");
            String estado = findFirstByKeys(root,
                    "estadoContribuyente", "estado", "estadoRuc");

            dto.setNombre(nombre);
            dto.setTipoContribuyente(tipo);
            dto.setEstado(estado);
        } catch (Exception e) {
            // dejamos jsonOriginal para inspección
        }

        return dto;
    }

    private String findFirstByKeys(JsonNode node, String... keys) {
        if (node == null) return null;

        for (String key : keys) {
            JsonNode child = node.get(key);
            if (child != null && !child.isNull()) {
                if (child.isTextual()) {
                    return child.asText();
                } else {
                    return child.toString();
                }
            }
        }

        if (node.isObject() || node.isArray()) {
            for (JsonNode child : node) {
                String val = findFirstByKeys(child, keys);
                if (val != null) return val;
            }
        }
        return null;
    }
}
