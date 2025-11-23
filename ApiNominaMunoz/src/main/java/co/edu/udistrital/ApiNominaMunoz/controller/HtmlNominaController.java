package co.edu.udistrital.ApiNominaMunoz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import co.edu.udistrital.ApiNominaMunoz.model.NominaDTO;
import co.edu.udistrital.ApiNominaMunoz.service.NominaService;

@RestController
@RequestMapping("/htmlnomina")
public class HtmlNominaController {

    @Autowired
    private NominaService service;

    private ResponseEntity<String> htmlResponse(String html) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_HTML);
        return ResponseEntity.ok().headers(headers).body(html);
    }

    @GetMapping
    public ResponseEntity<String> allHtml() {
        List<NominaDTO> nominas = service.listar();
        StringBuilder sb = new StringBuilder();
        sb.append("<html><head><meta charset='UTF-8'><title>Nóminas</title></head><body>");
        sb.append("<h1>Listado de Nóminas</h1>");
        if (nominas.isEmpty()) {
            sb.append("<p>No hay nóminas registradas.</p>");
        } else {
            sb.append("<ul>");
            for (int i = 0; i < nominas.size(); i++) {
                NominaDTO n = nominas.get(i);
                sb.append("<li>");
                sb.append("<strong>Índice:</strong> ").append(i)
                  .append(" - ").append(n.getEmpleadoDTO().getNombres())
                  .append(" ").append(n.getEmpleadoDTO().getApellidos())
                  .append(" (Mes: ").append(n.getMes()).append(")");
                sb.append(" - <a href=\"/htmlnomina/").append(i).append("\">Ver detalle</a>");
                sb.append("</li>");
            }
            sb.append("</ul>");
        }
        sb.append("</body></html>");
        return htmlResponse(sb.toString());
    }

    @GetMapping("/{index}")
    public ResponseEntity<String> detalleHtml(@PathVariable("index") int index) {
        List<NominaDTO> nominas = service.listar();
        if (index < 0 || index >= nominas.size()) {
            return htmlResponse("<html><body><h2>Índice inválido</h2></body></html>");
        }
        NominaDTO n = nominas.get(index);
        StringBuilder sb = new StringBuilder();
        sb.append("<html><head><meta charset='UTF-8'><title>Detalle Nómina</title></head><body>");
        sb.append("<h1>Detalle Nómina</h1>");
        sb.append("<h2>Empleado</h2>");
        sb.append("<p>").append(n.getEmpleadoDTO().getNombres()).append(" ")
          .append(n.getEmpleadoDTO().getApellidos()).append("</p>");
        sb.append("<p><strong>Cargo:</strong> ").append(n.getEmpleadoDTO().getCargo()).append("</p>");
        sb.append("<p><strong>Salario base:</strong> ").append(n.getEmpleadoDTO().getSalario_b()).append("</p>");
        sb.append("<p><strong>Mes:</strong> ").append(n.getMes()).append("</p>");
        sb.append("<p><strong>Días trabajados:</strong> ").append(n.getDias_t()).append("</p>");

        // cálculos con NominaDTO
        double salarioMes = n.calSalarioMes();
        double subsidio = n.subsidioTransp();
        double descSalud = n.descSalud();
        double descPension = n.descPension();
        double totDesc = descSalud + descPension;
        double totalDev = salarioMes + subsidio;
        double totalNeto = totalDev - totDesc;

        sb.append("<h2>Cálculos</h2>");
        sb.append("<table border='1' cellpadding='6' cellspacing='0'>");
        sb.append("<tr><th>Concepto</th><th>Valor</th></tr>");
        sb.append("<tr><td>Salario mes (prorrateado)</td><td>").append(String.format("%.2f", salarioMes)).append("</td></tr>");
        sb.append("<tr><td>Subsidio transporte</td><td>").append(String.format("%.2f", subsidio)).append("</td></tr>");
        sb.append("<tr><td>Descuento Salud</td><td>").append(String.format("%.2f", descSalud)).append("</td></tr>");
        sb.append("<tr><td>Descuento Pensión</td><td>").append(String.format("%.2f", descPension)).append("</td></tr>");
        sb.append("<tr><td><strong>Total Devengado</strong></td><td>").append(String.format("%.2f", totalDev)).append("</td></tr>");
        sb.append("<tr><td><strong>Total Descuentos</strong></td><td>").append(String.format("%.2f", totDesc)).append("</td></tr>");
        sb.append("<tr><td><strong>Total Neto</strong></td><td>").append(String.format("%.2f", totalNeto)).append("</td></tr>");
        sb.append("</table>");

        sb.append("<p><a href=\"/htmlnomina\">Volver</a></p>");
        sb.append("</body></html>");

        return htmlResponse(sb.toString());
    }
}
