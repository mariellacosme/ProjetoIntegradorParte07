package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import util.ValidationUtil;

public class ValidationUtilTest {

    @Test
    public void testCPFValido() {
        assertTrue(ValidationUtil.isValidCPF("12345678901"));
    }

    @Test
    public void testCPFInvalido() {
        assertFalse(ValidationUtil.isValidCPF("123"));
    }

    @Test
    public void testEmailValido() {
        assertTrue(ValidationUtil.isValidEmail("teste@email.com"));
    }

    @Test
    public void testTelefoneValido() {
        assertTrue(ValidationUtil.isValidTelefone("11999999999"));
    }
}