package util;

import java.util.regex.Pattern;

public class ValidationUtil {

    public static boolean isValidCPF(String cpf) {

        return cpf != null && cpf.matches("\\d{11}");
    }

    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        return Pattern.matches(regex, email);
    }

    public static boolean isValidTelefone(String telefone) {
        return telefone != null && telefone.matches("\\d{10,11}");
    }
}
