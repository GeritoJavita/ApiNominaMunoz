package co.edu.udistrital.ApiNominaMunoz.repository;

import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import co.edu.udistrital.ApiNominaMunoz.model.NominaDTO;
import co.edu.udistrital.ApiNominaMunoz.util.StorageJSON;

@Repository
public class NominaRepository {

	private static final String FILE_PATH = Paths.get(System.getProperty("user.dir"), "data", "nominas.json").toString();

	public List<NominaDTO> findAll() {
		return StorageJSON.load(FILE_PATH, NominaDTO.class);
	}

	public Optional<NominaDTO> findById(int id) {
		return findAll().stream()
				.filter(n -> n.getEmpleadoDTO().getId_p() == id)
				.findFirst();
	}

	public void save(NominaDTO nomina) {
		List<NominaDTO> nominas = findAll();
		nominas.add(nomina);
		StorageJSON.save(FILE_PATH, nominas);
	}

	public boolean deleteById(int id) {
		List<NominaDTO> original = findAll();

		List<NominaDTO> filtrada = original.stream()
				.filter(n -> n.getEmpleadoDTO().getId_p() != id)
				.collect(Collectors.toList());

		if (filtrada.size() == original.size()) {
			return false;
		}

		StorageJSON.save(FILE_PATH, filtrada);
		return true;
	}
}
