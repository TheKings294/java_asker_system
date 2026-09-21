package asker;


/**
 * Utility class used to ask typed questions via console input.
 */
public final class Ask {
    private Ask() {
        throw new AssertionError("Utility class");
    }


    private static final Asker<String> STRING_ASKER = new StringAsker();
    private static final Asker<Integer> INTEGER_ASKER = new IntegerAsker();
    private static final Asker<Boolean> BOOLEAN_ASKER = new BooleanAsker();


    /**
     * Ask a question and return a String answer.
     *
     * @param q the question to display
     * @return user input as String
     */
    public static String askString(String q) {
        return STRING_ASKER.ask(q);
    }

    /**
     * Ask a question and return a Integer answer.
     *
     * @param q the question to display
     * @param min the minimum acceptable value (can be null if no minimum)
     * @param max the maximum acceptable value (can be null if no maximum)
     * @return user input as Integer
     */
    public static Integer askInteger(String q, Integer min, Integer max) {
        Integer result;

        String rangeText = "";
        if (min != null && max != null) rangeText = " [" + min + " - " + max + "]";
        else if (min != null) rangeText = " [Min: " + min + "]";
        else if (max != null) rangeText = " [Max: " + max + "]";

        while (true)
        {
            result = INTEGER_ASKER.ask(q + rangeText);

            if (min != null && result < min) {
                System.out.println("Erreur : Veuillez entrer un nombre supérieur ou égal à " + min + ".");
                continue;
            }

            if (max != null && result > max) {
                System.out.println("Erreur : Veuillez entrer un nombre inférieur ou égal à " + max + ".");
                continue;
            }
            break;
        }

        return result;
    }

    /**
     * Ask a question and return a Boolean answer.
     *
     * @param q the question to display
     * @return user input as Boolean
     */
    public static Boolean askBoolean(String q) {
        return BOOLEAN_ASKER.ask(q);
    }
}
