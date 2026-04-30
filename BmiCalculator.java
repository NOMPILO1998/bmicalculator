import java.util.Scanner;
import java.util.Locale;

public class BmiCalculator {

    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        char repeat = 'Y';                            // start with Y so loop runs
        int numberOfPeople = 10;

        String[] names = new String[numberOfPeople]; // array for names
        double[] bmis = new double[numberOfPeople];  // array for BMIs
		
		
		int underweightCount = 0;
        int normalCount = 0;
        int overweightCount = 0;
        int obeseCount = 0;
        int severelyObeseCount = 0;
        do {
            for (int i = 0; i < numberOfPeople; i++) {
                System.out.println("\nPerson " + (i + 1));
                System.out.println("==================================================");
                System.out.println("****************** Your Details ******************");
                System.out.println("==================================================");

                System.out.print("Enter your full name: ");
                names[i] = scanner.nextLine();

                System.out.print("Enter your age: ");
                int age = scanner.nextInt();
                scanner.nextLine(); 

                System.out.print("Are you female or male: ");
                String gender = scanner.nextLine();

                int unitChoice = getUnitChoice(scanner);

                double weight = (unitChoice == 1)
                        ? getValidInput(scanner, "Enter your weight in kilograms:", 10, 600)
                        : getValidInput(scanner, "Enter your weight in pounds:", 22, 1300);

                double height = (unitChoice == 1)
                        ? getValidInput(scanner, "Enter your height in metres:", 0.5, 2.5)
                        : getValidInput(scanner, "Enter your height in inches:", 20, 100);

                bmis[i] = calculateBMI(unitChoice, weight, height);

                System.out.println(names[i] + "'s BMI is " + bmis[i] + " (" + determineBmiCategory(bmis[i]) + ")");
                
				if (bmis[i] < 18.5) {
                    underweightCount++;
                } else if (bmis[i] < 25) {
                    normalCount++;
                } else if (bmis[i] < 30) {
                    overweightCount++;
                } else if (bmis[i] < 35) {
                    obeseCount++;
                } else {
                    severelyObeseCount++;
                }
					
            }

            System.out.print("Do you want to calculate again? (Y/N): ");
            repeat = scanner.next().charAt(0);
            scanner.nextLine();                                             
			
			

        } while (repeat == 'Y' || repeat == 'y');
		
		System.out.println("\n===== Category Summary =====");
        System.out.println("Underweight: " + underweightCount);
        System.out.println("Normal weight: " + normalCount);
        System.out.println("Overweight: " + overweightCount);
        System.out.println("Obese: " + obeseCount);
        System.out.println("Severely Obese: " + severelyObeseCount);
		

        System.out.println("Thank you! Stay healthy.");
		
		
    }

    public static String determineBmiCategory(double bmi) {
        if (bmi < 18.5) return "Underweight....book a doctors appointment";
        else if (bmi < 25) return "Normal weight, health is wealth clock it!!";
        else if (bmi < 30) return "Overweight ,it could get worse take some actions";
        else if (bmi < 35) return "Obese ,book a doctors apointment!!!";
        else return "Severely ,Obese I would advise you to get some help ";
    }

    public static int getUnitChoice(Scanner scanner) {
        int choice;
        while (true) {
            System.out.println("Select a preferred unit:\n"
                    + "1. Metric (kg, m)\n"
                    + "2. Imperial (lbs, in)\n"
                    + "Please select either option 1 or option 2");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1 || choice == 2) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please enter either 1 or 2");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        return choice;
    }

    public static double getValidInput(Scanner scanner, String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.println(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                if (value >= min && value <= max) {
                    scanner.nextLine();                   
                    break;
                } else {
                    System.out.printf("Please enter a value between %.1f and %.1f\n", min, max);
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        return value;
    }

    public static double calculateBMI(int unitChoice, double weight, double height) {
        if (unitChoice == 1) {
            return weight / (height /height);      
        } else {
            return (703 * weight) / (height * height);            
        }
    }
}
