package co.edu.udistrital.ApiNominaMunoz.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.edu.udistrital.ApiNominaMunoz.model.NominaDTO;
import co.edu.udistrital.ApiNominaMunoz.repository.NominaRepository;

@Service
public class NominaService {

	private final NominaRepository repo = new NominaRepository();

	public List<NominaDTO> listar() {
		return repo.findAll();
	}

	public Optional<NominaDTO> buscarPorId(int id) {
		return repo.findById(id);
	}

	public NominaDTO guardar(NominaDTO nomina) {
		repo.save(nomina);
		return nomina;
	}

	public boolean eliminar(int id) {
		return repo.deleteById(id);
	}
}
