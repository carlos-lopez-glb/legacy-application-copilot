package org.example;

import org.springframework.stereotype.Service;
import org.apache.commons.lang3.StringUtils;

@Service
public class LegacyService {
    // Simulate legacy logic using deprecated Apache Commons Lang method
    public String reverseString(String input) {
        // StringUtils.reverse is not deprecated, but using old library version
        return StringUtils.reverse(input);
    }
}

