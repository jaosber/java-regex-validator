# Java Regex Validator

<img title="" src="docs/images/screenshot.png" alt="Screenshot Java Console App" data-align="center" width="508">

Input validation tool built in Java using regular expressions. Validates multiple field types through a custom console UI framework. Includes validation rules specific to Panama (ID cards, phone numbers).

## How It Works

The user selects a field type from a menu, enters a value, and receives immediate feedback on whether the input matches the expected format. Each field type has a `FieldValidationRule` that encapsulates the regex pattern, length constraints, and a human-readable description of the rules. The `RegularExpression` class performs the validation and returns a `ValidationResult` with a success/error message.

### Supported Validations

| Field               | Format                                                           | Example            |
| ------------------- | ---------------------------------------------------------------- | ------------------ |
| Name (Uppercase)    | Only uppercase letters, spaces between words                     | `JAMES OSBORNE`    |
| Name (Capital Word) | Each word capitalized, followed by lowercase                     | `James Osborne`    |
| Email               | Standard email format                                            | `user@example.com` |
| Username            | Letters, numbers, underscores (5–32 chars)                       | `james_dev67`      |
| Password            | Min 8 chars, uppercase + lowercase + digit + special char        | `Secret@123`       |
| Phone Number        | Panamanian format: `xxx-xxxx` (landline) or `6xxx-xxxx` (mobile) | `6123-4567`        |
| ID Card             | Panamanian id in multiple formats (see below)                    | `1-234-5678`       |
| Date                | `DD/MM/YYYY`, `DD-MM-YYYY`, or `DD.MM.YYYY`                      | `25/12/2024`       |
| Credit Card         | Not yet implemented                                              | —                  |
| Social Security     | Not yet implemented                                              | —                  |

### Panamanian ID Card Formats

- **Regular:** `1-1234-12345`
- **Born abroad:** `PE-1234-12345`
- **Foreigner with ID:** `E-1234-123456`
- **Naturalized:** `N-1234-1234`
- **Born before validity:** `1AV-1234-12345`
- **Indigenous population:** `1PI-1234-12345`

### Console UI Framework (`consoleui`)

The interface uses the same custom TUI framework from [java-prng-validator](https://github.com/jaosber/java-prng-validator), built on JLine and JNA. Controls include TextField, ComboBox, Label, TextBlock, TextList, and Rectangle, all rendered at absolute coordinates with ANSI escape sequences and thread-based input handling.

## Project Structure

```
├── src/
│   ├── App.java                          # Entry point
│   ├── Program.java                      # Menu and validation flow
│   ├── expression/
│   │   ├── RegularExpression.java        # Regex patterns and validation methods
│   │   ├── FieldValidationRule.java      # Rule definition (pattern, length, description)
│   │   └── ValidationResult.java         # Validation result (valid/invalid + message)
│   └── consoleui/                        # Custom TUI framework
│       ├── controls/                     # TextField, ComboBox, Label, etc.
│       ├── containers/                   # Pane layout
│       ├── shapes/                       # Rectangle
│       └── utils/                        # ConsoleTerminal, Colors, KeyCodes
├── lib/                                  # External JARs
│   ├── jline/                            # JLine 3
│   └── jna/                              # JNA
└── bin/                                  # Compiled .class files
```

## Requirements

- Java 22+ (JDK)
- Libraries included in `lib/` (no external download needed)

## Build and Run

Compile:

```bash
javac -cp "lib/jna/jna.jar:lib/jna/jna-platform.jar:lib/jline/jline-console.jar:lib/jline/jline-reader.jar:lib/jline/jline-style.jar:lib/jline/jline-terminal-jansi.jar:lib/jline/jline-terminal-jna.jar:lib/jline/jline-terminal.jar:lib/jline/jline.jar:lib/apachecommonsmath/commons-math3.jar" -d bin -sourcepath src src/App.java
```

Run:

```bash
java -cp "bin:lib/jna/jna.jar:lib/jna/jna-platform.jar:lib/jline/jline-console.jar:lib/jline/jline-reader.jar:lib/jline/jline-style.jar:lib/jline/jline-terminal-jansi.jar:lib/jline/jline-terminal-jna.jar:lib/jline/jline-terminal.jar:lib/jline/jline.jar:lib/apachecommonsmath/commons-math3.jar" App
```

> **Note:** On Windows, replace `:` with `;` in the classpath separator.

## Libraries

- [JLine 3](https://github.com/jline/jline3) — Terminal handling and non-blocking key reading.
- [JNA](https://github.com/java-native-access/jna) — Native platform access for terminal integration.
- [Apache Commons Math 3](https://commons.apache.org/proper/commons-math/) — Included in classpath for shared `consoleui` compatibility (not used directly in this project).

---

*Originally developed on 22 September 2024.*
