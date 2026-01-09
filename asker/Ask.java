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
     * @return user input as Integer
     */
    public static Integer askInteger(String q) {
        return INTEGER_ASKER.ask(q);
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
