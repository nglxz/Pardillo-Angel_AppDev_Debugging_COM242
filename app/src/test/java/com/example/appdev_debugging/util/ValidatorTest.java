package com.example.appdev_debugging.util;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class ValidatorTest {

    @Test
    public void acceptsPhilippineTwoLetterTopLevelDomain() {
        assertNull(Validator.validateEmail("juan@school.ph"));
        assertNull(Validator.validateEmail("juan@up.edu.ph"));
    }

    @Test
    public void rejectsOneLetterTopLevelDomain() {
        assertNotNull(Validator.validateEmail("juan@school.p"));
    }

    @Test
    public void newPasswordMustContainBothLettersAndDigits() {
        assertNotNull(Validator.validateNewPassword("!!!!!!!!"));
        assertNotNull(Validator.validateNewPassword("abcdefgh"));
        assertNotNull(Validator.validateNewPassword("12345678"));
        assertNull(Validator.validateNewPassword("abcd1234"));
    }
}
