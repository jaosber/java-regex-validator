package expression;

public class FieldValidationRule {

  private String regex;
  private int minLength;
  private int maxLength;
  private String rulesInfo;

  public FieldValidationRule(String regex, int minLength, int maxLength, String rulesInfo) {
    this.regex = regex;
    this.minLength = minLength;
    this.maxLength = maxLength;
    this.rulesInfo = rulesInfo;
  }

  public String getRegex() {
    return regex;
  }

  public void setRegex(String regex) {
    this.regex = regex;
  }

  public int getMinLength() {
    return minLength;
  }

  public void setMinLength(int minLength) {
    this.minLength = minLength;
  }

  public int getMaxLength() {
    return maxLength;
  }

  public void setMaxLength(int maxLength) {
    this.maxLength = maxLength;
  }

  public String getRulesInfo() {
    return rulesInfo;
  }

  public void setRulesInfo(String rulesInfo) {
    this.rulesInfo = rulesInfo;
  }

}
