package br.com.sccon.geotest.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtil {

	public static LocalDate parseLocalDate(String stringDate, String pattern) {
		try {
			return LocalDate.parse(stringDate, DateTimeFormatter.ofPattern(pattern));
		} catch (Throwable e) {
			System.err.println(e.getMessage());
		}
		return null;
	}

	public static String formatLocalDate(LocalDate localDate, String pattern) {
		try {
			return localDate.format(DateTimeFormatter.ofPattern(pattern));
		} catch (Throwable e) {
			System.err.println(e.getMessage());
		}
		return null;
	}
}