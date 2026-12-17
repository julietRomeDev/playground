package class3;

import java.util.*;

public class Exercise35 {

    /*
     * Develop a Guess The Number game.
     */
    public static void main(String[] args) {

        Random random = new Random();
        Scanner console = new Scanner(System.in);

        int machineNumber = random.nextInt(100);
        int userNumber;

        do {
            System.out.println("Enter a number: ");
            userNumber = console.nextInt();

            if(userNumber == machineNumber) {

                System.out.println("Right! Number you entered: " + userNumber);
                System.out.println("Machine number: " + machineNumber);

            } else if(userNumber < machineNumber) {

                System.out.println("Too low!");

            } else {

                System.out.println("Too high!");

            }

        } while(userNumber != machineNumber);

        console.close();
    }
}

