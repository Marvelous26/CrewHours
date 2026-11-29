//Scanner lets the  program read what the user types
import java.util.Scanner; 

//Starts creHours; shows the menu and handle's the user's choices
public class Main {
	public static void main(String [] args) {
		Scanner input = new Scanner(System.in);  // reads what the user tyes in the terminal
		boolean running = true;                  //stay true until user picks Quit


	while (running) {                         // repeat the menu until running becomes false
 		System.out.println();
		System.out.println("=== CrewHours ===");
        	System.out.println("1. Add weekly hours");
       		System.out.println("2. Weekly report (hours per worker)");
        	System.out.println("3. Client report (hours per client)");
        	System.out.println("4. Quit");
        	System.out.print("Choose 1-4: ");
        	String choice = input.nextLine();     // read the whole line the user typed

       if (choice.equals("1")) {
                addEntry(input);                  // run the method below
      		} else if (choice.equals("2")) {
                	System.out.println("Weekly report coming soon.");
            	} else if (choice.equals("3")) {
                	System.out.println("Client report coming soon.");
            	} else if (choice.equals("4")) {
                	running = false;                  // ends the while loop
                	System.out.println("Goodbye!");
            	} else {
                	System.out.println("Please type 1, 2, 3, or 4.");
            }
        }
        input.close();                            // done reading input
    }
    // Asks for the 4 values, makes a TimeEntry, and saves it to the file
public static void addEntry(Scanner input) {
	System.out.print("Worker name: ");
        String worker = input.nextLine();

	System.out.print("Client or jobsite: ");
        String client = input.nextLine();

        System.out.print("Week ending (MM/DD/YYYY): ");
        String weekEnding = input.nextLine();

        System.out.print("Total hours that week: ");
        double hours = Double.parseDouble(input.nextLine());   // read as text, then turn into a number

        TimeEntry entry = new TimeEntry(worker, client, weekEnding, hours);   // build the row
        TimesheetFile.save(entry);                                            // save it to the CSV
        System.out.println("Saved: " + entry.toCsvLine());                    // show what was saved
    }
}
