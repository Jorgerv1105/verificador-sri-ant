package com.udla.consultasriant.client;

import com.udla.consultasriant.dto.LicenciaDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class AntHttpClient implements AntClient {

    private static final String BASE_URL =
        "https://consultaweb.ant.gob.ec/PortalWEB/paginas/clientes/clp_grid_citaciones.jsp"
            + "?ps_tipo_identificacion=CED&ps_identificacion=%s&ps_placa=";

    private final RestTemplate restTemplate;

    public AntHttpClient() {
        this.restTemplate = new RestTemplate();
    }

    @Override
    public LicenciaDTO obtenerPuntosPorCedula(String cedula) {
        String url = String.format(BASE_URL, cedula);
        String html = restTemplate.getForObject(url, String.class);

        if (html == null || html.isEmpty()) {
            throw new IllegalArgumentException("La ANT no devolvió información para la cédula " + cedula + ".");
        }

        Integer puntos = extraerPuntosDesdeHtml(html);
        if (puntos == null) {
            throw new IllegalArgumentException(
                "No se pudieron extraer los puntos de la licencia desde la respuesta de la ANT."
            );
        }

        LicenciaDTO dto = new LicenciaDTO();
        dto.setCedula(cedula);
        dto.setPuntos(puntos);
        dto.setFechaActualizacion(LocalDateTime.now());
        dto.setFuente("ANT");
        dto.setHtmlOriginal(html);
        return dto;
    }

    private Integer extraerPuntosDesdeHtml(String html) {
    if (html == null || html.isEmpty()) {
        return null;
    }

    // 1) Quitar scripts, styles y etiquetas HTML para quedarnos solo con el texto
    String text = html
            .replaceAll("(?is)<script.*?</script>", " ")
            .replaceAll("(?is)<style.*?</style>", " ")
            .replaceAll("(?s)<[^>]+>", " ")   // cualquier etiqueta <...>
            .replace("&nbsp;", " ");

    // 2) Normalizar espacios
    text = text.replaceAll("\\s+", " ").trim();

    // 3) Buscar formato tipo "Puntos: 24"
    Pattern pattern1 = Pattern.compile("Puntos\\s*:?\\s*([0-9]{1,2})", Pattern.CASE_INSENSITIVE);
    Matcher m1 = pattern1.matcher(text);
    if (m1.find()) {
        try {
            return Integer.parseInt(m1.group(1));
        } catch (NumberFormatException ignored) { }
    }

    // 4) Formato alterno "24 puntos"
    Pattern pattern2 = Pattern.compile("([0-9]{1,2})\\s*puntos", Pattern.CASE_INSENSITIVE);
    Matcher m2 = pattern2.matcher(text);
    if (m2.find()) {
        try {
            return Integer.parseInt(m2.group(1));
        } catch (NumberFormatException ignored) { }
    }

    // Si llegamos aquí no encontramos el número
    return null;
}

}
