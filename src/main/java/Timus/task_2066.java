package Timus;

import java.util.Scanner;

public class task_2066 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int option1 = a - b * c;
        int option2 = a - b - c;

        if(option1 > option2)
            System.out.println(option2);
        else
            System.out.println(option1);
    }
}
