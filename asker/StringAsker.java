package asker;

import java.util.Scanner;

public class StringAsker implements Asker<String>{
    private Scanner scan = new Scanner(System.in);

    @Override
    public String ask(String question) {
        System.out.println(question);
        return this.scan.next();
    }
}
