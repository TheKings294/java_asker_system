package asker;

import java.util.Scanner;

public class IntegerAsker implements Asker<Integer> {
    private Scanner scan = new Scanner(System.in);

    @Override
    public Integer ask(String question) {
        System.out.println(question);
        return this.scan.nextInt();
    }
}
