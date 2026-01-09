package asker;

import java.util.Scanner;

public class BooleanAsker implements Asker<Boolean> {
    private Scanner scan = new Scanner(System.in);

    @Override
    public Boolean ask(String question) {
        System.out.println(question);
        return scan.nextBoolean();
    }
}
