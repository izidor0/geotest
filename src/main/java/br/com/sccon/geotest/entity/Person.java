package br.com.sccon.geotest.entity;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {

	private Integer id;

	private String name;

	private LocalDate birth;

	private LocalDate admission;
}