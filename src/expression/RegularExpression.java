package expression;

import java.util.regex.Pattern;

public class RegularExpression {

  public FieldValidationRule UPPERCASE_NAME_RULE;
  public FieldValidationRule CAPITALWORD_NAME_RULE;
  public FieldValidationRule EMAIL_RULE;
  public FieldValidationRule USERNAME_RULE;
  public FieldValidationRule PASSWORD_RULE;
  public FieldValidationRule PHONE_RULE;
  public FieldValidationRule ID_CARD_RULE;
  public FieldValidationRule DATE_RULE;

  public RegularExpression() {

    UPPERCASE_NAME_RULE = new FieldValidationRule("^[A-Z]+(\\s[A-Z]+)*$", 5, 32,
        "The name must contain only uppercase letters, allow single spaces between words, and be no longer than 32 characters.");

    CAPITALWORD_NAME_RULE = new FieldValidationRule("^[A-Z][a-z]+(\\s[A-Z][a-z]+)*$", 5, 32,
        "Each word must start with an uppercase letter followed by lowercase letters. Spaces are allowed between words.");

    EMAIL_RULE = new FieldValidationRule("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$", 5, 50,
        "The email must be in a valid format, e.g., example@example.com, and be no longer than 50 characters.");

    USERNAME_RULE = new FieldValidationRule(
        "^[a-zA-Z0-9_]+$", // Solo letras, números y guion bajo
        5, // Longitud mínima
        32, // Longitud máxima
        "Username must only contain letters, numbers, and underscores, and be between 5 and 32 characters long.");

    PASSWORD_RULE = new FieldValidationRule(
        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", // Expresión regular para contraseña
                                                                                  // segura
        8, // Longitud mínima
        64, // Longitud máxima (puedes cambiar si quieres)
        "Password must be at least 8 characters long, and include one uppercase letter, one lowercase letter, one number, and one special character.");

    PHONE_RULE = new FieldValidationRule(
        "^(\\d{3}-\\d{4}|6\\d{3}-\\d{4})$", // Expresión regular para ambos formatos
        7, // Longitud mínima (para teléfono fijo)
        8, // Longitud máxima (para teléfono móvil)
        "Phone number must be in the format xxx-xxxx for fixed lines or 6xxx-xxxx for mobile lines.");

    ID_CARD_RULE = new FieldValidationRule(
        "\\d{1}-\\d{1,4}-\\d{1,5}|PE-\\d{1,4}-\\d{1,5}|E-\\d{1,4}-\\d{1,6}|N-\\d{1,4}-\\d{1,4}|\\d{1}AV-\\d{1,4}-\\d{1,5}|\\d{1}PI-\\d{1,4}-\\d{1,5}", // Expresión
        8, // Longitud mínima (depende del formato)
        14, // Longitud máxima (depende del formato)
        "ID Card must be in one of the following formats: Regular: 1-1234-12345 | Panamanian born abroad: PE-1234-12345 | Foreigner with ID: E-1234-123456 | Naturalized: N-1234-1234 | Panamanians born before validity: 1AV-1234-12345 | Indigenous population: 1PI-1234-12345");

    DATE_RULE = new FieldValidationRule(
        "^(0[1-9]|[12][0-9]|3[01])[./-](0[1-9]|1[0-2])[./-](\\d{4})$", // Expresión regular para fecha
        10, // Longitud mínima (para formato DD/MM/AAAA o similar)
        10, // Longitud máxima (el formato debe tener exactamente 10 caracteres)
        "The date must be in the format DD/MM/YYYY, DD-MM-YYYY, or DD.MM.YYYY.");

    return;
  }

  public ValidationResult validateUppercaseName(String name) {

    String regex = UPPERCASE_NAME_RULE.getRegex();
    int maxLength = UPPERCASE_NAME_RULE.getMaxLength();
    int minLength = UPPERCASE_NAME_RULE.getMinLength();

    if (name.length() > maxLength) {
      return new ValidationResult(false, "Error: Name exceeds the maximum length of " + maxLength + " characters.");
    }

    if (name.length() < minLength) {
      return new ValidationResult(false, "Error: Name must be at least " + minLength + " character long.");
    }

    boolean matches = Pattern.matches(regex, name);

    if (matches) {
      return new ValidationResult(true, "Success: Name is valid and follows the required uppercase format.");
    }

    return new ValidationResult(false, "Error: Name does not follow the uppercase letter format.");

  }

  public ValidationResult validateCapitalWordName(String name) {

    String regex = CAPITALWORD_NAME_RULE.getRegex();
    int maxLength = CAPITALWORD_NAME_RULE.getMaxLength();
    int minLength = CAPITALWORD_NAME_RULE.getMinLength();

    if (name.length() > maxLength) {
      return new ValidationResult(false, "Error: Name exceeds the maximum length of " + maxLength + " characters.");
    }

    if (name.length() < minLength) {
      return new ValidationResult(false, "Error: Name must be at least " + minLength + " character long.");
    }

    boolean matches = Pattern.matches(regex, name);

    if (matches) {
      return new ValidationResult(true, "Success: Name is valid and follows the required Capital Word format.");
    }

    return new ValidationResult(false,
        "Error: Name does not follow the Capital Word format. Each word must start with an uppercase letter followed by lowercase letters.");
  }

  public ValidationResult validateEmail(String email) {

    String regex = EMAIL_RULE.getRegex();
    int maxLength = EMAIL_RULE.getMaxLength();
    int minLength = EMAIL_RULE.getMinLength();

    if (email.length() > maxLength) {
      return new ValidationResult(false, "Error: Email exceeds the maximum length of " + maxLength + " characters.");
    }

    if (email.length() < minLength) {
      return new ValidationResult(false, "Error: Email must be at least " + minLength + " characters long.");
    }

    boolean matches = Pattern.matches(regex, email);

    if (matches) {
      return new ValidationResult(true, "Success: Email is valid and follows the required format.");
    }

    return new ValidationResult(false,
        "Error: Email does not follow the required format. Please provide a valid email like example@example.com.");
  }

  public ValidationResult validateUsername(String username) {
    String regex = USERNAME_RULE.getRegex();
    int maxLength = USERNAME_RULE.getMaxLength();
    int minLength = USERNAME_RULE.getMinLength();

    if (username.length() > maxLength) {
      return new ValidationResult(false, "Error: Username exceeds the maximum length of " + maxLength + " characters.");
    }

    if (username.length() < minLength) {
      return new ValidationResult(false, "Error: Username must be at least " + minLength + " characters long.");
    }

    boolean matches = Pattern.matches(regex, username);

    if (matches) {
      return new ValidationResult(true, "Success: Username is valid.");
    }

    return new ValidationResult(false,
        "Error: Username contains invalid characters. Only letters, numbers, and underscores are allowed.");
  }

  public ValidationResult validatePassword(String password) {
    String regex = PASSWORD_RULE.getRegex();
    int maxLength = PASSWORD_RULE.getMaxLength();
    int minLength = PASSWORD_RULE.getMinLength();

    if (password.length() > maxLength) {
      return new ValidationResult(false, "Error: Password exceeds the maximum length of " + maxLength + " characters.");
    }

    if (password.length() < minLength) {
      return new ValidationResult(false, "Error: Password must be at least " + minLength + " characters long.");
    }

    boolean matches = Pattern.matches(regex, password);

    if (matches) {
      return new ValidationResult(true, "Success: Password is valid and secure.");
    }

    return new ValidationResult(false,
        "Error: Password does not meet the security requirements. It must contain at least one uppercase letter, one lowercase letter, one number, and one special character.");
  }

  public ValidationResult validatePhoneNumber(String phoneNumber) {

    String regex = PHONE_RULE.getRegex();

    // Verificar que el número de teléfono coincida con el patrón
    boolean matches = Pattern.matches(regex, phoneNumber);

    if (matches) {
      return new ValidationResult(true, "Success: Phone number is valid.");
    }

    return new ValidationResult(false,
        "Error: Phone number must be in the format xxx-xxxx for fixed lines or 6xxx-xxxx for mobile lines.");
  }

  public ValidationResult validateIDCard(String idCard) {

    String regex = ID_CARD_RULE.getRegex();

    // Verificar si el ID cumple con el patrón
    boolean matches = Pattern.matches(regex, idCard);

    if (matches) {
      return new ValidationResult(true, "Success: ID Card format is valid.");
    }

    return new ValidationResult(false, "Error: ID Card must be in one of the valid formats.");
  }

  public ValidationResult validateDate(String date) {
    String regex = DATE_RULE.getRegex();

    // Verificar si la fecha cumple con el patrón
    boolean matches = Pattern.matches(regex, date);

    if (matches) {
      return new ValidationResult(true, "Success: Date format is valid.");
    }

    return new ValidationResult(false, "Error: Date must be in the format DD/MM/YYYY, DD-MM-YYYY, or DD.MM.YYYY.");
  }

}

/*
 * 
 * 
 * Regular: 1-1234-12345
 * Panameño nacido en el extranjero: PE-1234-12345
 * Extranjero con cédula: E-1234-123456
 * Naturalizado: N-1234-1234
 * Panameños nacidos antes de la vigencia: 1AV-1234-12345
 * Población indigena: 1PI-1234-12345
 * 
 * 
 */