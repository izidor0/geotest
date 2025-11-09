package br.com.sccon.geotest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.sccon.geotest.dto.PersonDTO;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PersonTests {
	
    @Autowired
    MockMvc mockMvc;
    
    @Autowired
    ObjectMapper objectMapper;
	
    @Test
    @Order(1)
    void list() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/person"))
	       .andExpect(MockMvcResultMatchers.status().isOk())
	       .andExpect(MockMvcResultMatchers.jsonPath("$.*.id", Matchers.contains(3, 1, 2)))
           .andExpect(MockMvcResultMatchers.jsonPath("$.*.admission", Matchers.contains("16/07/2023", "10/05/2020", "01/01/2018")))
	       .andExpect(MockMvcResultMatchers.jsonPath("$.*.name", Matchers.contains("Hugo", "José", "Karla")));
    }

    @Test
    @Order(2)
    void get() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/person/1"))
	       .andExpect(MockMvcResultMatchers.status().isOk())
	       .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("José"));
    }
    
    @Test
    @Order(3)
    void create() throws Exception {
    	var elias = new PersonDTO();
    	elias.setName("Elias");
    	elias.setAdmission("01/01/2021");
    	elias.setBirth("01/01/2001");
    	
		mockMvc.perform(MockMvcRequestBuilders.post("/person")
				.contentType(MediaType.APPLICATION_JSON)
			    .content(objectMapper.writeValueAsString(elias)))
			.andExpect(MockMvcResultMatchers.status().isOk());
    }
    
    @Test
    @Order(4)
    void replace() throws Exception {
    	var elias = new PersonDTO();
    	elias.setName("Elias");
    	elias.setAdmission("01/05/2020");
    	elias.setBirth("01/11/2001");
    	
		mockMvc.perform(MockMvcRequestBuilders.put("/person/4")
				.contentType(MediaType.APPLICATION_JSON)
			    .content(objectMapper.writeValueAsString(elias)))
			.andExpect(MockMvcResultMatchers.status().isOk());
    	
    }
    
    @Test
    @Order(5)
    void update() throws Exception {
    	var elias = new PersonDTO();
    	elias.setBirth("01/11/1999");

		mockMvc.perform(MockMvcRequestBuilders.patch("/person/4")
				.contentType(MediaType.APPLICATION_JSON)
			    .content(objectMapper.writeValueAsString(elias)))
			.andExpect(MockMvcResultMatchers.status().isOk());
    	
    }

	@Test
	@Order(6)
	void getAge() throws Exception {
		var mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/person/4/age")
//				.param("output", "years"))
//				.param("output", "days"))
				.param("output", "months"))
			.andExpect(MockMvcResultMatchers.status().isOk())
			.andReturn();

		var responseBody = mvcResult.getResponse().getContentAsString();
		var age = Integer.parseInt(responseBody.trim());
//		assertTrue(age >= 26);
//		assertTrue(age >= 9505);
		assertTrue(age >= 312);
	}
	
	@Test
	@Order(7)
	void getSalary() throws Exception {
		var mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/person/1/salary")
//				.param("output", "min"))
				.param("output", "full"))
			.andExpect(MockMvcResultMatchers.status().isOk())
			.andReturn();

		var responseBody = mvcResult.getResponse().getContentAsString();
		var salary = new BigDecimal(responseBody.trim());
//		assertTrue(salary.doubleValue() >= 5.49);
		assertTrue(salary.doubleValue() >= 7141.44);
	}
    
    @Test
    @Order(8)
    void delete() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.delete("/person/4"))
        	.andExpect(MockMvcResultMatchers.status().isOk());
    }
}