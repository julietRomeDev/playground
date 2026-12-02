package class2;

public class Exercise16 {

    // Determine if a number is positive or negative (consider zero too)

    public static void main(String[] args) {

        int number = 1;

        if (number > 0) {

            System.out.println("The number: " + number + ", is positive");

        } else {

            if (number < 0) {

                System.out.println("The number: " + number + ", is negative");

            } else {

                if (number == 0) {

                    System.out.println("The number: " + number + ", is zero");

                }
            }
        }
    }
}