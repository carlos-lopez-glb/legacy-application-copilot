package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LegacyController {

	@Autowired
	private LegacyService legacyService;

	@Autowired
	private LegacyValidationService legacyValidationService;

	@GetMapping("/reverse")
	public String reverse(@RequestParam("input") String input) {
		return legacyService.reverseString(input);
	}

	@GetMapping("/validateUser")
	public String validateUser(@RequestParam("name") String name, @RequestParam("email") String email) {
		return legacyValidationService.validateUser(name, email);
	}
}
