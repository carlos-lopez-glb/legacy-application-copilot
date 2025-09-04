package org.example;

import org.springframework.stereotype.Service;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import java.util.Set;

@Service
public class LegacyValidationService {
	private final Validator validator;

	public LegacyValidationService() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	// Updated DTO using supported Jakarta annotations
	public static class LegacyUserDTO {
		@NotEmpty
		private String name;

		@Email
		private String email;

		public LegacyUserDTO(String name, String email) {
			this.name = name;
			this.email = email;
		}

		public String getName() { return name; }
		public String getEmail() { return email; }
	}

	public String validateUser(String name, String email) {
		LegacyUserDTO user = new LegacyUserDTO(name, email);
		Set<ConstraintViolation<LegacyUserDTO>> violations = validator.validate(user);
		if (violations.isEmpty()) {
			return "Valid";
		} else {
			StringBuilder sb = new StringBuilder();
			for (ConstraintViolation<LegacyUserDTO> v : violations) {
				sb.append(v.getPropertyPath()).append(": ").append(v.getMessage()).append("; ");
			}
			return sb.toString();
		}
	}
}
