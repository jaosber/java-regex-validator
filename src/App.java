import consoleui.utils.ConsoleUtils;

public class App{

    public static void main(String[] args) throws Exception {

        int mainoption = 0;
        boolean exit = false;

        while (!exit) {
            
            switch (mainoption) {
                
                case 0:

                    mainoption = Program.mainProgram();
                    break;

                case 1:
                    
                    exit = true;
                    ConsoleUtils.clearConsole();
                    ConsoleUtils.showCursor();
                    
                    break;
                
                case 2:
                    
                    exit = true;
                    ConsoleUtils.clearConsole();
                    ConsoleUtils.showCursor();

                    break;
            
                default:
                    mainoption = 0;
                    break;
                
            }

        }

        return;
    }

    
}



/* 

javac -cp "lib/jna/jna.jar;lib/jna/jna-platform.jar;lib/jline/jline-console.jar;lib/jline/jline-reader.jar;lib/jline/jline-style.jar;lib/jline/jline-terminal-jansi.jar;lib/jline/jline-terminal-jna.jar;lib/jline/jline-terminal.jar;lib/jline/jline.jar;lib/apachecommonsmath/commons-math3.jar" -d bin -sourcepath src src/App.java


java -cp "bin;lib/jna/jna.jar;lib/jna/jna-platform.jar;lib/jline/jline-console.jar;lib/jline/jline-reader.jar;lib/jline/jline-style.jar;lib/jline/jline-terminal-jansi.jar;lib/jline/jline-terminal-jna.jar;lib/jline/jline-terminal.jar;lib/jline/jline.jar;lib/apachecommonsmath/commons-math3.jar" App

*/