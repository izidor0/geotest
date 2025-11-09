package br.com.sccon.geotest.enums;

import java.time.temporal.ChronoUnit;

public enum AgeFormatEnum {

	days(ChronoUnit.DAYS), 
	months(ChronoUnit.MONTHS), 
	years(ChronoUnit.YEARS);

	private ChronoUnit unit;

	private AgeFormatEnum(ChronoUnit unit) {
		this.unit = unit;
	}

	public ChronoUnit getUnit() {
		return unit;
	}

}