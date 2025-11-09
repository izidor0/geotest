package br.com.sccon.geotest.dto;

import org.springframework.beans.BeanUtils;

import br.com.sccon.geotest.entity.Person;
import br.com.sccon.geotest.util.DateUtil;
import lombok.Data;

@Data
public class PersonDTO {

	private Integer id;

	private String name;

	private String birth;

	private String admission;

	public PersonDTO fromEntity(Person person) {
		if (person != null) {
			BeanUtils.copyProperties(person, this, "birth", "admission");
			birth = DateUtil.formatLocalDate(person.getBirth(), "dd/MM/yyyy");
			admission = DateUtil.formatLocalDate(person.getAdmission(), "dd/MM/yyyy");
		}
		return this;
	}

	public Person toEntity() {
		var entity = new Person();
		var birth = DateUtil.parseLocalDate(this.birth, "dd/MM/yyyy");
		var admission = DateUtil.parseLocalDate(this.admission, "dd/MM/yyyy");

		BeanUtils.copyProperties(this, entity, "birth", "admission");
		entity.setBirth(birth);
		entity.setAdmission(admission);
		return entity;
	}
}