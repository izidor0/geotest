package br.com.sccon.geotest.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.sccon.geotest.dto.PersonDTO;
import br.com.sccon.geotest.entity.Person;
import br.com.sccon.geotest.enums.AgeFormatEnum;
import br.com.sccon.geotest.enums.SalaryFormatEnum;
import br.com.sccon.geotest.exception.TransactionException;
import br.com.sccon.geotest.property.PersonParams;
import br.com.sccon.geotest.util.PersonUtil;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonService {

	private final Map<Integer, Person> persons = new ConcurrentHashMap<>();

	private final PersonUtil personUtil;

	private final PersonParams personParams;

	@PostConstruct
	private void init() {
		for (var person : personUtil.getSample()) {
			persons.put(person.getId(), person);
		}
	}

	public List<PersonDTO> list() {
		var entities = persons.values().stream()
				.sorted(Comparator.comparing(Person::getName))
				.collect(Collectors.toList());

		var dtos = new ArrayList<PersonDTO>();
		for (var entity : entities) {
			dtos.add(new PersonDTO().fromEntity(entity));
		}
		return dtos;
	}

	public void create(PersonDTO personDTO) {
		if (personDTO.getId() == null) {
			personDTO.setId(genNewId());
		}
		if (alreadySaved(personDTO.getId())) {
			TransactionException.conflict();
		}
		persons.put(personDTO.getId(), personDTO.toEntity());
	}

	public void delete(Integer id) {
		if (!alreadySaved(id)) {
			TransactionException.notFound();
		}
		persons.remove(id);
	}

	public void replace(Integer id, PersonDTO personDTO) {
		personDTO.setId(id);
		if (!alreadySaved(id)) {
			TransactionException.notFound();
		}
		persons.put(personDTO.getId(), personDTO.toEntity());
	}

	public void update(Integer id, PersonDTO personDTO) {
		personDTO.setId(id);
		if (!alreadySaved(id)) {
			TransactionException.notFound();
		}
		personUtil.copy(personDTO.toEntity(), persons.get(personDTO.getId()));
	}

	public PersonDTO get(Integer id) {
		if (!alreadySaved(id)) {
			TransactionException.notFound();
		}
		return new PersonDTO().fromEntity(persons.get(id));
	}

	public Long getAge(Integer id, AgeFormatEnum output) {
		if (!alreadySaved(id)) {
			TransactionException.notFound();
		}
		var person = persons.get(id);
		return output.getUnit().between(person.getBirth(), LocalDate.now());
	}

	public BigDecimal getSalary(Integer id, SalaryFormatEnum output) {
		if (!alreadySaved(id)) {
			TransactionException.notFound();
		}
		var person = persons.get(id);
		var totalYearsPassed = ChronoUnit.YEARS.between(person.getAdmission(), LocalDate.now());

		var salary = personParams.getSalary().getInitial();
		var incPercentage = personParams.getSalary().getIncPercentage();
		var incPlus = personParams.getSalary().getIncPlus();

		while (totalYearsPassed > 0) {
			salary = salary.multiply(incPercentage).add(incPlus);
			totalYearsPassed--;
		}
		salary = salary.setScale(2, RoundingMode.UP);

		if (output.equals(SalaryFormatEnum.full)) {
			return salary;
		}
		salary = salary.divide(personParams.getSalary().getMin(), 2, RoundingMode.UP);
		return salary;
	}

	private boolean alreadySaved(Integer id) {
		return id != null && persons.containsKey(id);
	}

	private Integer genNewId() {
		var maxId = 0;
		for (var id : persons.keySet()) {
			if (id > maxId) {
				maxId = id;
			}
		}
		return maxId + 1;
	}
}