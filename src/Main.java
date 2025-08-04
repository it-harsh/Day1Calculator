import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        System.out.println("---------- Basic Calculator ----------");

        System.out.println("Please enter a number: ");
        Scanner input = new Scanner(System.in);
        float result = input.nextFloat();

        while(true) {
            System.out.println("Select from : 1. Addition , 2. Subtraction , 3. Multiplication , 4. Division , 5. Exit");
            int choice = input.nextInt();

            if(choice == 5) {
                System.out.println("Exiting... ");
                break;
            }

            float snum;

            switch (choice) {
                case 1:
                    System.out.println("Please enter a number: ");
                    snum = input.nextFloat();
                    result = result + snum;
                    System.out.println("Result : " + result);
                    break;
                case 2:
                    System.out.println("Please enter a number: ");
                    snum = input.nextFloat();
                    result = result - snum;
                    System.out.println("Result : " + result);
                    break;
                case 3:
                    System.out.println("Please enter a number: ");
                    snum = input.nextFloat();
                    result = result * snum;
                    System.out.println("Result : " + result);
                    break;
                case 4:
                    System.out.println("Please enter a number: ");
                    snum = input.nextFloat();
                    if(snum == 0) {
                        System.out.println("Divide by zero is infinite , not attempting !");
                    }else{
                        result = result / snum;
                    }
                    System.out.println("Result : " + result);
                    break;
                default:
                    System.out.println("Invalid choice. Try again");
            }
        }

    }
}
