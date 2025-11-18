public class Main {
    public static void main(String[] args) {

        int age = 20;
        double height = 5.9;
        char grade = 'A';
        boolean isStudent = true;
        String name = "Rudraksh";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Grade: " + grade);
        System.out.println("Is Student: " + isStudent);

   
        if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are a minor.");
        }

        char day = 'M';

        switch (day) {
            case 'M':
                System.out.println("It's Monday.");
                break;
            case 'T':
                System.out.println("It's Tuesday.");
                break;
            case 'W':
                System.out.println("It's Wednesday.");
                break;
            default:
                System.out.println("Invalid day.");
        }

       
        System.out.println("For loop output:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        System.out.println("While loop output:");
        int number = 1;
        while (number <= 5) {
            System.out.println("Number: " + number);
            number++;
        }
    }
}
