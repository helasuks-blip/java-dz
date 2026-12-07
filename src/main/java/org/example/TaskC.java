package org.example;

import java.util.regex.Pattern;

public class TaskC {

    public static boolean isStrongPasswordString(String password) {
        String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])[a-zA-Z0-9_]{10,}$";
        return password.matches(regex);
    }

    public static boolean isStrongPasswordStream(String password) {
        if (password.length() < 10) return false;

        // ИСПРАВЛЕНО: заменили splitAsStream на matches для проверки всей строки на недопустимые символы
        if (!password.matches("[a-zA-Z0-9_]+")) return false;

        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        boolean hasUpper = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLower = password.chars().anyMatch(Character::isLowerCase);

        return hasDigit && hasUpper && hasLower;
    }
}