package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LegacyController {

    @Autowired
    private LegacyService legacyService;

    @Autowired
    private LegacyValidationService legacyValidationService;

    // Using old RequestMapping style instead of @GetMapping
    @RequestMapping(value = "/reverse", method = RequestMethod.GET)
    public String reverse(@RequestParam("input") String input) {
        return legacyService.reverseString(input);
    }

    // Legacy validation endpoint using old RequestMapping style
    @RequestMapping(value = "/validateUser", method = RequestMethod.GET)
    public String validateUser(@RequestParam("name") String name, @RequestParam("email") String email) {
        return legacyValidationService.validateUser(name, email);
    }
}
