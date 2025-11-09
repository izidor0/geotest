package br.com.sccon.geotest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.sccon.geotest.dto.PersonDTO;
import br.com.sccon.geotest.enums.AgeFormatEnum;
import br.com.sccon.geotest.enums.SalaryFormatEnum;
import br.com.sccon.geotest.service.PersonService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/person")
@RequiredArgsConstructor
public class PersonController {

	private final PersonService personService;

	@GetMapping
	public ResponseEntity<?> list() {
		return ResponseEntity.ok(personService.list());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> get(@PathVariable Integer id) {
		return ResponseEntity.ok(personService.get(id));
	}

	@PostMapping
	public ResponseEntity<?> create(@RequestBody PersonDTO personDTO) {
		personService.create(personDTO);
		return ResponseEntity.ok().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Integer id) {
		personService.delete(id);
		return ResponseEntity.ok().build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> replace(@PathVariable Integer id, @RequestBody PersonDTO personDTO) {
		personService.replace(id, personDTO);
		return ResponseEntity.ok().build();
	}

	@PatchMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody PersonDTO personDTO) {
		personService.update(id, personDTO);
		return ResponseEntity.ok().build();
	}

	@GetMapping("/{id}/age")
	public ResponseEntity<?> getAge(@PathVariable Integer id, @RequestParam AgeFormatEnum output) {
		return ResponseEntity.ok(personService.getAge(id, output));
	}

	@GetMapping("/{id}/salary")
	public ResponseEntity<?> getSalary(@PathVariable Integer id, @RequestParam SalaryFormatEnum output) {
		return ResponseEntity.ok(personService.getSalary(id, output));
	}

}