package day3;

import java.util.Scanner;
public class ex9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        double salary, finalSalary;
        int experience;

        System.out.print("Enter salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter experience: ");
        experience = sc.nextInt();

        if(experience > 5)
            finalSalary = salary + (salary * 0.20);
        else
            finalSalary = salary + (salary * 0.10);

        System.out.println("Final Salary = " + finalSalary);
    }
}

