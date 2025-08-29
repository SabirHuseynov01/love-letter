package org.example;

public class Music {
    public static void main(String[] args) throws Exception {

        printSentenceWithDelay("Mont`umun cebinde yok kuruş,",
                Colours.addStyleToColour("bold", Colours.MAGENTA),
                2000);

        System.out.println();

        printSentenceWithDelay("Zıplıyor herkes, kanguru sanki,",
                Colours.addStyleToColour("bold", Colours.WHITE),
                2000);

        System.out.println();

        printSentenceWithDelay("Full depo Taunus'um,",
                Colours.addStyleToColour("bold", Colours.RED),
                2000);

        System.out.println();

        printSentenceWithDelay("Bi' de kafamıza bas vurur ama yine yok",
                Colours.addStyleToColour("bold", Colours.MAGENTA),
                2000);

        System.out.println();

        printSentenceWithDelay("Bu hayatın heyecanı meyecanı yok,",
                Colours.addStyleToColour("bold", Colours.WHITE),
                2000);

        System.out.println();

        printSentenceWithDelay("Bu hayatın heyecanı meyecanı yok,",
                Colours.addStyleToColour("bold", Colours.RED),
                2000);

        System.out.println();

        printSentenceWithDelay("Bu hayatın heyecanı meyecanı yok, yok,",
                Colours.addStyleToColour("bold", Colours.MAGENTA),
                2000);

        System.out.println();


    }

    // Method to print sentence character by character with delay
    public static void printSentenceWithDelay(String sentence, String color, int delayMs) throws InterruptedException {
        System.out.print(color);
        for (char c : sentence.toCharArray()) {
            System.out.print(c);
            System.out.flush(); // Ensure immediate output
            Thread.sleep(50); // 50ms delay between characters for typewriter effect
        }
        System.out.print(Colours.RESET);
        Thread.sleep(delayMs - (sentence.length() * 50)); // Wait remaining time
    }
}

// Colors class for terminal styling
class Colours {
    // ANSI Color codes
    public static final String RESET = "\033[0m";
    public static final String BLACK = "\033[30m";
    public static final String RED = "\033[31m";
    public static final String GREEN = "\033[32m";
    public static final String YELLOW = "\033[33m";
    public static final String BLUE = "\033[34m";
    public static final String MAGENTA = "\033[35m";
    public static final String CYAN = "\033[36m";
    public static final String WHITE = "\033[37m";

    // Style codes
    public static final String BOLD = "\033[1m";
    public static final String ITALIC = "\033[3m";
    public static final String UNDERLINE = "\033[4m";

    public static String addStyleToColour(String styleName, String colour) {
        String style = "";
        switch (styleName.toLowerCase()) {
            case "bold":
                style = BOLD;
                break;
            case "italic":
                style = ITALIC;
                break;
            case "underline":
                style = UNDERLINE;
                break;
            default:
                style = "";
        }
        return style + colour;
    }
}
