package br.com.sccon.geotest.property;

import java.math.BigDecimal;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "person.params")
public class PersonParams {

	private Salary salary = new Salary();

	@Data
	public static class Salary {

		private BigDecimal initial;

		private BigDecimal min;

		private BigDecimal incPercentage;

		private BigDecimal incPlus;
	}
}