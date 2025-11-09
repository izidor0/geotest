package br.com.sccon.geotest.util;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import br.com.sccon.geotest.entity.Person;

@Component
public class PersonUtil {

	public List<Person> getSample() {

		var jose = new Person(1, "José", 
				LocalDate.of(2000, Month.APRIL, 06), 
				LocalDate.of(2020, Month.MAY, 10));

		var karla = new Person(2, "Karla", 
				LocalDate.of(1997, Month.MARCH, 27), 
				LocalDate.of(2018, Month.JANUARY, 1));

		var hugo = new Person(3, "Hugo", 
				LocalDate.of(1991, Month.FEBRUARY, 27), 
				LocalDate.of(2023, Month.JULY, 16));

		return Arrays.asList(jose, karla, hugo);
	}

	public void copy(Person origin, Person destiny) {
		try {
			for (var modifiedField : getNonNullFields(origin)) {
				var value = modifiedField.get(origin);

				var destinyField = destiny.getClass().getDeclaredField(modifiedField.getName());
				if (destinyField.trySetAccessible()) {
					destinyField.set(destiny, value);
				}
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	private List<Field> getNonNullFields(Person person) {
		var fields = new ArrayList<Field>();
		try {
			for (var field : person.getClass().getDeclaredFields()) {
				if (field.trySetAccessible() && field.get(person) != null) {
					fields.add(field);
				}
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}
		return fields;
	}

}