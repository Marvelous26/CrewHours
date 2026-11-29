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
			Reports.weeklyReport(input);
            	} else if (choice.equals("3")) {
			Reports.clientReport(input);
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
	String worker = askText(input, "Worker name: ");
       	String client = askText(input, "Client or jobsite: ");
       	String weekEnding = askWeek(input);
       	double hours = askHours(input);

        TimeEntry entry = new TimeEntry(worker, client, weekEnding, hours);   // build the row
        TimesheetFile.save(entry);                                            // save it to the CSV
        System.out.println("Saved: " + entry.toCsvLine());                    // show what was saved
}

    // Asks a question until the answer is valid: not empty and no commas
public static String askText(Scanner input, String question) {
	while (true) {                                    // keep asking until we return
        	System.out.print(question);
           	String answer = input.nextLine().trim();      // trim() removes extra spaces at the start and end
            	if (answer.isEmpty()) {
                	System.out.println("This can't be empty. Try again.");
            	} else if (answer.contains(",")) {
                	System.out.println("Please don't use commas (they separate columns in the file).");
            	} else {
                	return answer;                            // valid → leave the loop
            		}
       	}
    }

    // Asks for the week ending date until it looks like MM/DD/YYYY
public static String askWeek(Scanner input) {
        while (true) {
            String week = askText(input, "Week ending (MM/DD/YYYY): ");
            if (week.matches("\\d{2}/\\d{2}/\\d{4}")) {   // 2 digits / 2 digits / 4 digits
                return week;
            }
            System.out.println("Please use MM/DD/YYYY, like 11/22/2026.");
        }
    }

    // Asks for hours until the answer is a number from 0 to 168
public static double askHours(Scanner input) {
        while (true) {
            System.out.print("Total hours that week: ");
            try {
                double hours = Double.parseDouble(input.nextLine().trim());
                if (hours >= 0 && hours <= 168) {         // 168 = every hour in a week
                    return hours;
                }
                System.out.println("Hours must be between 0 and 168.");
            } catch (NumberFormatException e) {           // they typed something that isn't a number
                System.out.println("Please type a number, like 40 or 37.5.");
            }
        }
    }
}
