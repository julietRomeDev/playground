package class2;

import java.util.*;

public class Exercise56 {

    public static void main(String[] args) {

        String nameOfEmployee;
        int ageOfEmployee;
        double mensualSalaryOfEmployee;
        int quantityOfYears;
        boolean isActive;
        boolean isAnAdult;
        int controlActive;
        int controlAdult;
        double annualSalary;

        Scanner console = new Scanner(System.in);

        System.out.println("Enter the name of the Employee:");
        nameOfEmployee = console.nextLine();

        System.out.println("Enter the age of Employee:");
        ageOfEmployee = console.nextInt();

        System.out.println("Enter the Mensual Salary of Employee:");
        mensualSalaryOfEmployee = console.nextDouble();

        System.out.println("Enter the quantity of years:");
        quantityOfYears = console.nextInt();

        System.out.println("Enter if is active: 1: Yes, 0: No");
        controlActive = console.nextInt();

        System.out.println("Enter if is an adult: 1: Yes, 0: No");
        controlAdult = console.nextInt();

        // Validate employee status
        if ((controlActive != 0 && controlActive != 1) ||
            (controlAdult != 0 && controlAdult != 1)) {

            System.out.println("Invalid status. Please enter 0 or 1.");

        } else {

            isActive = controlActive == 1;
            isAnAdult = ageOfEmployee >= 18;

            annualSalary = mensualSalaryOfEmployee * 12;

            System.out.println("\n--- EMPLOYEE INFORMATION ---");
            System.out.println("Name: " + nameOfEmployee);
            System.out.println("Age: " + ageOfEmployee);
            System.out.println("Is an adult: " + isAnAdult);
            System.out.println("Years worked: " + quantityOfYears);
            System.out.println("Is active: " + isActive);
            System.out.println("Monthly salary: " + mensualSalaryOfEmployee);
            System.out.println("Annual salary: " + annualSalary);

            if (quantityOfYears > 5) {
                System.out.println("The employee has more than 5 years of service.");
            } else {
                System.out.println("The employee has 5 years of service or less.");
            }
        }

        console.close();
    }
}
