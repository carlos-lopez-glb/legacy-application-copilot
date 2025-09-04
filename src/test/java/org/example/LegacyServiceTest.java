package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class LegacyServiceTest {
	@Autowired
	private LegacyService legacyService;

	@Test
	void testReverseString() {
		assertEquals("cba", legacyService.reverseString("abc"));
		assertEquals("", legacyService.reverseString(""));
		assertEquals("1", legacyService.reverseString("1"));
	}
}

