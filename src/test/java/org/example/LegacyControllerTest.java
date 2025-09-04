package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
public class LegacyControllerTest {
	@Autowired
	private MockMvc mockMvc;

	@Test
	void testReverseEndpoint() throws Exception {
		mockMvc.perform(get("/reverse").param("input", "spring"))
			.andExpect(status().isOk())
			.andExpect(content().string("gnirps"));
	}

	@Test
	void testValidateUserEndpointValid() throws Exception {
		mockMvc.perform(get("/validateUser").param("name", "John").param("email", "john@example.com"))
			.andExpect(status().isOk())
			.andExpect(content().string("Valid"));
	}

	@Test
	void testValidateUserEndpointInvalid() throws Exception {
		mockMvc.perform(get("/validateUser").param("name", "").param("email", "not-an-email"))
			.andExpect(status().isOk())
			.andExpect(content().string(org.hamcrest.Matchers.containsString("name: must not be empty")));
	}
}

