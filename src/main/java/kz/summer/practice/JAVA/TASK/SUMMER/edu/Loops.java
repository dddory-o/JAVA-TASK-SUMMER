package kz.summer.practice.JAVA.TASK.SUMMER.edu;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // For Loop
        for (int i = 0; i < 5; i++) {
            System.out.println("For Loop iteration: " + i);
        }

        // While Loop
        int j = 0;
        while (j < 5) {
            System.out.println("While Loop iteration: " + j);
            j++;
        }

        // Do-While Loop
        int k = 0;
        do {
            System.out.println("Do-While Loop iteration: " + k);
            k++;
        } while (k < 5);

        // Enhanced For Loop, continue(For-Each)
        int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        System.out.println("Even numbers from the array:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.println("Even number: " + num);
            } else {
                continue;
            }
        }

        // while loop with break

        int counter = 0;
        while (true) {
            int count = 0;
            String ch = scanner.nextLine();
            if ("continue".equals(ch)) {
                System.out.println("  " + count);
                count++;
            } else if (ch.equals("stop")) {
                break;
            }
        }

        scanner.close();
    }
}
