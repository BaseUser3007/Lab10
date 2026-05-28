package Timus;

import java.util.Scanner;

public class task_1877 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        if (in.hasNext()) {
            String code1 = in.next();
            String code2 = in.next();

            int num1 = Integer.parseInt(code1);
            int num2 = Integer.parseInt(code2);

            if (num1 % 2 == 0 || num2 % 2 != 0) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
