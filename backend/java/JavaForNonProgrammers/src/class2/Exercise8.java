package class2;

public class Exercise8 {

    // Show a message if a number is divisible by 2

    public static void main(String[] args) {

        int number = 4;

        if (number % 2 == 0) {
            System.out.println("The number: " + number +
                    " is divisible by 2");
        }

        if (number % 2 != 0) {
            System.out.println("The number: " + number +
                    " isn't divisible by 2");
        }
    }
}

