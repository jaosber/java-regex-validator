import consoleui.controls.ComboBox;
import consoleui.controls.Label;
import consoleui.controls.TextBlock;
import consoleui.controls.TextField;
//import consoleui.controls.TextList;
import consoleui.shapes.Rectangle;
import consoleui.utils.ConsoleUtils;
import expression.RegularExpression;
import expression.ValidationResult;
import consoleui.utils.Colors;
import consoleui.utils.ConsoleTerminal;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Clipboard;
import java.awt.GraphicsEnvironment;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Program {

  public static int mainProgram() throws Exception {

    int OPTION = 0;
    boolean EXIT = false;
    int TRIGGER = 0;

    ConsoleTerminal consoleTerminal = new ConsoleTerminal();
    RegularExpression re = new RegularExpression();

    ConsoleUtils.clearConsole();
    ConsoleUtils.hideCursor();

    int initsize[] = consoleTerminal.getConsoleSize();
    Rectangle rectangle = new Rectangle(1, 1, initsize[0] - 1, initsize[1] - 1, Colors.YELLOW);
    rectangle.render();

    String menu = """
        ■               ■
        │               │
        ├─── Name       ├─── Phone number
        │               │
        ├─── Email      ├─── ID Card
        │               │
        ├─── Username   ├─── Credit Card
        │               │
        └─── Password   ├─── Social Security
                        │
        ■ EXIT          └─── Date
            """;
    String[] menuOptions = { "Name Uppercase", "Name Capital Word", "Email", "Username", "Password", "Phone number",
        "ID Card", "Credit Card", "Social Security", "Date", "Exit" };

    Label label = new Label("REGULAR EXPRESSIONS", 3, 3, initsize[0] - 3);
    Label labelControls = new Label(
        "Basics Keys Input: [a,w,s,d,enter,backspace] [Resize the window if the cursor is not blinking]", 3,
        initsize[1] - 1);

    int widthMenu = 45;
    TextBlock textBlockMenu = new TextBlock("Menu", menu, 40, 6, widthMenu, 12);
    ComboBox comboBoxOptions = new ComboBox(consoleTerminal, "Option", menuOptions, 3, 6, 32);
    TextField textFieldInput = new TextField(consoleTerminal, "Input", 3, 10, 32);
    TextBlock textBlockLog = new TextBlock("Log", "Select a option.", 3, 20, initsize[0] - 6, 4);

    comboBoxOptions.setFocus(true);
    label.setUnderline(true);
    textBlockMenu.setDrawBox(true);
    textBlockLog.setDrawBox(true);

    label.render();
    labelControls.render();
    textBlockMenu.render();
    textBlockLog.render();
    comboBoxOptions.render();
    textFieldInput.render();

    while (!EXIT) {

      int currentsize[] = consoleTerminal.getConsoleSize();
      label.setText("REGULAR EXPRESSIONS");

      if (consoleTerminal.isConsoleResized()) {

        ConsoleUtils.clearConsole();

        rectangle.setSize(currentsize[0] - 1, currentsize[1] - 1);
        label.setWidth(currentsize[0] - 3);
        textBlockLog.setWidth(currentsize[0] - 6);
        // textBlockMenu.setWidth( (currentsize[0] - textBlockMenu.getX() ) > widthMenu
        // ? widthMenu+(currentsize[0] - widthMenu) : widthMenu );

        labelControls.setCoord(2, currentsize[1] - 1);

        rectangle.render();
        textBlockMenu.render();
        textBlockLog.render();
        textFieldInput.render();
        label.render();
        labelControls.render();
        comboBoxOptions.render();
        textFieldInput.render();

      }

      if (!comboBoxOptions.getFocus() && TRIGGER == 0) {

        if (comboBoxOptions.getValue() == "Exit") {
          EXIT = true;
          OPTION = 1;
          break;
        }

        showRules(textBlockLog, comboBoxOptions.getValue(), re);

        textFieldInput.setFocus(true);
        textFieldInput.render();
        TRIGGER = 1;
      }

      if (!textFieldInput.getFocus() && TRIGGER == 1) {

        try {

          String selectedOption = comboBoxOptions.getValue();
          String value = textFieldInput.getValue();

          ValidationResult result;

          switch (selectedOption) {

            case "Name Uppercase":

              result = re.validateUppercaseName(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Name Capital Word":

              result = re.validateCapitalWordName(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Email":

              result = re.validateEmail(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Username":

              result = re.validateUsername(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Password":

              result = re.validatePassword(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Phone number":

              result = re.validatePhoneNumber(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "ID Card":

              result = re.validateIDCard(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Date":

              result = re.validateDate(value);
              textBlockLog.setContent(result.getMessage());

              if (result.isValid()) {
                TRIGGER = 0;
                comboBoxOptions.setFocus(true);
              } else {
                textFieldInput.setFocus(true);
                textFieldInput.render();
              }

              break;

            case "Credit Card":

              TRIGGER = 0;
              comboBoxOptions.setFocus(true);

              break;

            case "Social Security":

              TRIGGER = 0;
              comboBoxOptions.setFocus(true);

              break;

            default:

              textFieldInput.setFocus(true);
              textFieldInput.render();

              // comboBoxOptions.setFocus(true);
              // comboBoxOptions.render();

              break;
          }

        } catch (Exception e) {
          OPTION = 0;
        }

      }

    }

    consoleTerminal.stopThreadUpdater();
    consoleTerminal.getTerminal().close();

    return OPTION;
  }

  public static void showRules(TextBlock log, String option, RegularExpression re) {

    // SHOW RULES

    switch (option) {

      case "Name Uppercase":

        log.setContent(re.UPPERCASE_NAME_RULE.getRulesInfo());

        break;

      case "Name Capital Word":

        log.setContent(re.CAPITALWORD_NAME_RULE.getRulesInfo());

        break;

      case "Email":

        log.setContent(re.EMAIL_RULE.getRulesInfo());

        break;

      case "Username":

        log.setContent(re.USERNAME_RULE.getRulesInfo());

        break;

      case "Password":

        log.setContent(re.PASSWORD_RULE.getRulesInfo());

        break;

      case "Phone number":

        log.setContent(re.PHONE_RULE.getRulesInfo());

        break;

      case "ID Card":

        log.setContent(re.ID_CARD_RULE.getRulesInfo());

        break;

      case "Date":

        log.setContent(re.DATE_RULE.getRulesInfo());

        break;

      case "Credit Card":

        log.setContent("This option (Credit Card) has not been implemented :/");

        break;

      case "Social Security":

        log.setContent("This option (Social Security) has not been implemented :/");

        break;

      default:
        break;
    }

    return;
  }

  public static boolean isNumeric(TextField textField) {

    String input = textField.getValue();

    if (input == null || input.isEmpty()) {
      return false;
    }

    if (!input.matches("-?\\d+(\\.\\d+)?") || input.length() <= 0) {
      return false;
    }

    try {

      Integer.parseInt(input);
      return true;
    } catch (NumberFormatException e) {
      return false;
    }

  }

  public static boolean copyToClipboard(String text) {

    if (!GraphicsEnvironment.isHeadless()) { // Verifica si hay entorno gráfico disponible

      StringSelection stringSelection = new StringSelection(text);
      Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
      clipboard.setContents(stringSelection, null);
      // System.out.println("Text copied to clipboard!");

      return true;
    }

    return false;
  }

  public static String pasteFromClipboard() {

    if (!GraphicsEnvironment.isHeadless()) {
      try {

        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();

        Transferable content = clipboard.getContents(null);

        // verificar si el contenido es texto
        if (content != null && content.isDataFlavorSupported(DataFlavor.stringFlavor)) {
          return (String) content.getTransferData(DataFlavor.stringFlavor);
        }
      } catch (Exception e) {
        e.printStackTrace();
      }
    }

    return null; // devuelve null si no hay texto o no se puede obtener el portapapeles
  }

  public static boolean saveToDownloads(String filename, String content) throws IOException {

    String userHome = System.getProperty("user.home");
    String downloadsPath = userHome + File.separator + "Downloads";

    File file = new File(downloadsPath, filename);

    int counter = 1;
    while (file.exists()) {
      String newFilename = filename.replaceFirst("(\\.txt)$", "(" + counter + ").txt");
      file = new File(downloadsPath, newFilename);
      counter++;
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
      writer.write(content);

      return true;
    } catch (Exception e) {

      return false;
    }

    // System.out.println("File saved in: " + file.getAbsolutePath());
  }

}
