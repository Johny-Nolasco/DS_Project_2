import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner usrIn = new Scanner(System.in);
        String morseInput = "";
        
        while (true) {
            System.out.println("Enter Morse code to translate \n(use '•' for dot, '-' for dash, single space between letters, \ndouble space between words, and end your sentence with a ‘#’):");
            // Gets morse code input from user
            morseInput = usrIn.nextLine();

            // Only these characters will be accepted: . • (space) # -
            // Added '.' and '•' for flexibility, though '•' is preferred for dot
            if (!morseInput.matches("[.• #-]+")) {

                // Remove valid characters to show only invalid ones
                String invalid = morseInput.replaceAll("[• -]", "");

                // This will show the user what characters were invalid so they can correct them
                System.err.println("Invalid characters detected: " + invalid);
                System.out.println("Please try again.\n");
                continue;
            }
                break; // Exit loop if input is successfully read
        }
        // Closes the scanner once input is received correctly as expected
        usrIn.close();

        // Translate Morse code to English and print the result
        String translatedOutput = MorseToEnglishTranslator.translate(morseInput); 
        System.out.println(translatedOutput);
    }
}
