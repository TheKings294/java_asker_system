import asker.Ask;

void main() {
    String name = Ask.askString("What is your name?");
    int age = Ask.askInteger("How old are you?", null, null);
    boolean ok = Ask.askBoolean("Do you like Java?");

    System.out.println(name + " - " + age + " - " + ok);
}
