package com.arcos.munoz.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.arcos.munoz.model.Persona;
import com.arcos.munoz.repository.PersonaRepository;

@Service
public class PersonaService {

	private final PersonaRepository repo = new PersonaRepository();

	public PersonaService() {
	}

	public List<Persona> obtenerTodas() {
		return repo.findAll();
	}

	public void guardar(Persona dto) {
		repo.save(dto);
	}

	public Persona buscarPorId(Long id) {
		return repo.findAll().stream().filter(
				p -> p.getId().equals(id)
				).findFirst().orElse(null);
	}

	public boolean actualizar(Long id, Persona mod) {
		Persona existe = buscarPorId(id);
		if (existe != null) {
			existe.setId(mod.getId());
			existe.setEdad(mod.getEdad());
			existe.setNombre(mod.getNombre());
			return true;
		}
		return false;
	}

	public boolean eliminar(Long id) {
		if (buscarPorId(id) != null) {
			repo.delete(id);
			return true;
		}
		return false;
	}

}
