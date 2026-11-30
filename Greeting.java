public class Greeting {
 public static void main(String[] args) {
 // Create a Scanner object to read input
 Scanner scanner = new Scanner(System.in);
 
 // Ask for user's name
 System.out.print("Enter your name: ");
 String name = scanner.nextLine();
 
 // Ask for user's age
 System.out.print("Enter your age: ");
 int age = scanner.nextInt();
 
 // Display personalized greeting
 System.out.println("\n=== Personalized Greeting ===");
 System.out.println("Hello " + name + "!");
 System.out.println("You are " + age + " years old.");
 
 // Calculate year of birth (approximately)
 int birthYear = 2024 - age;
 System.out.println("You were probably born around " + birthYear + ".");
 
 scanner.close();
 }
}