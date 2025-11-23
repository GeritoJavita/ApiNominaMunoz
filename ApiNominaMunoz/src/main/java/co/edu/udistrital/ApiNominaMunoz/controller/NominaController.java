package co.edu.udistrital.ApiNominaMunoz.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.udistrital.ApiNominaMunoz.model.NominaDTO;
import co.edu.udistrital.ApiNominaMunoz.service.NominaService;

@RestController
@RequestMapping("/nomina")
public class NominaController {

	@Autowired
	private NominaService service;

    // ---------------------------------------------------------
    // GET /nomina
    // LISTAR TODAS LAS NÓMINAS
    // ---------------------------------------------------------
	@GetMapping
	public ResponseEntity<List<NominaDTO>> getAll() {
		return ResponseEntity.ok(service.listar());
	}

	
    // ---------------------------------------------------------
    // GET /nomina/{id}
    // OBTENER NÓMINA POR ID DE EMPLEADO
    // ---------------------------------------------------------
	@GetMapping("/{id}")
	public ResponseEntity<NominaDTO> getById(@PathVariable int id) {
		Optional<NominaDTO> data = service.buscarPorId(id);
		if (data.isPresent()) {
			return ResponseEntity.ok(data.get());
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	
    // ---------------------------------------------------------
    // POST /nomina
    // AGREGAR UNA NUEVA NÓMINA (EMPLOYEE + NOMINA)
    // ---------------------------------------------------------
	@PostMapping
	public ResponseEntity<NominaDTO> create(@RequestBody NominaDTO nomina) {
		NominaDTO saved = service.guardar(nomina);
		return ResponseEntity.ok(saved);
	}

		
    // ---------------------------------------------------------
    // DELETE /nomina/{id}
    // ELIMINAR UNA NÓMINA POR ID DEL EMPLEADO
    // ---------------------------------------------------------
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable int id) {
		boolean eliminado = service.eliminar(id);
		if (eliminado) {
			return ResponseEntity.ok("Empleado eliminado correctamente");
		} else {
			return ResponseEntity.status(404).body("Empleado no encontrado");
		}
	}
}
