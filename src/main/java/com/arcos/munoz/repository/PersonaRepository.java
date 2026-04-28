package com.arcos.munoz.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.arcos.munoz.model.Persona;

@Repository
public class PersonaRepository {

	private List<Persona> database = new ArrayList<Persona>();

	public PersonaRepository() {
		if (database.isEmpty()) {
			Persona obj = new Persona(Long.parseLong("111"), "Jose", 17);
			Persona obj1 = new Persona(Long.parseLong("222"), "Sara", 18);
			Persona obj2 = new Persona(Long.parseLong("333"), "Isa", 40);
			Persona obj3 = new Persona(Long.parseLong("444"), "Pedro", 25);
			database.add(obj);
			database.add(obj1);
			database.add(obj2);
			database.add(obj3);
			System.out.println("crea obj");
		}
	}

	public List<Persona> findAll() {

		return database;
	}

	public void save(Persona dto) {
		database.add(dto);
	}

	public void delete(Long id) {

		database.removeIf(p -> p.getId().equals(id));
	}

}
