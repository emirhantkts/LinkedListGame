import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListGame {
	
	static Scanner sc = new Scanner(System.in);
	static LinkedList<String> Sammie = new LinkedList<String>();
	
	public static void main(String[] args) {
		
		Sammie.add("Sammie");
		
		
		boolean done = false;
		
		do {
		System.out.println("Welcome to the Sammie Game!");	
		menu();
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1 : addGem();
			break;
		case 2 : removeGem();
			break;
		case 3 : printName ();
			break;
		case 4 : quit();
			break;
		default: System.out.println("Please choose an option from above.");	
		}
		if (choice == 1) {
			
		}
		} while(!done);
		
		
	}
	
	public static void menu() {
		System.out.println("Press 1 to add gem to the Sammie.");
		System.out.println("Press 2 to remove gem from Sammie.");
		System.out.println("Press 3 to check Sammie's name.");
		System.out.println("Press 4 to quit.");
		System.out.print("Enter your choice: ");
	}
	
	public static void addGem() {
        System.out.println("\n-- Select a Gem to Add --");
        System.out.println("1. Ruby");
        System.out.println("2. Opal");
        System.out.println("3. Sapphire");
        System.out.println("4. Jade");
        System.out.println("5. Peridot");
        System.out.print("Choose a gem: ");
        int gemChoice = sc.nextInt();
        sc.nextLine(); 

        String gem = "";

        switch (gemChoice) {
            case 1:
                gem = "Ruby";
                break;
            case 2:
                gem = "Opal";
                break;
            case 3:
                gem = "Sapphire";
                break;
            case 4:
                gem = "Jade";
                break;
            case 5:
                gem = "Peridot";
                break;
            default:
                System.out.println("Invalid gem selection.");
                return;
        }

        Sammie.add(gem);
        System.out.println(gem + " has been added to Sammie!");
    }
	
	public static void removeGem() {
		Sammie.removeLast();
	}
	
	public static void quit() {
		Sammie.removeLast();
	}
	
	public static void printName() {
		System.out.println(Sammie);
	}
}
