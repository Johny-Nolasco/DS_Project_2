public class MorseToEnglishTranslator {
    
    public static String translate(String morse) {
        // Two spaces between words
        String[] words = morse.split("  ");

        // Will take in word by word and hold the final translation
        // until all words are processed and we can return the full string
        StringBuilder englishTranslation = new StringBuilder();
        
        for (String word : words) {
            // Single space between letters
            String[] letters = word.split(" ");
            for (String letter : letters) {
                // "#" signifies the end of the sentence provided.
                // "." is used to denote the end of a sentence in English.
                if (letter.endsWith("#")) {
                    //
                    String lastLetter = letter.substring(0, letter.length() - 1);
                    englishTranslation.append(MorseBST.decode(lastLetter));
                    englishTranslation.append('.');
                    break;
                }
                englishTranslation.append(MorseBST.decode(letter));
            }
            // Add space after each word
            englishTranslation.append(' ');
        }

        // Returns the final translated string
        // We also trim to remove any extra space after last word
        return englishTranslation.toString().trim();
    }
}
