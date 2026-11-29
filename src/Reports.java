import java.util.ArrayList;
import java.util.Scanner;

//Adds up saved hours and prints the weekly client totals
public class Reports {

	//shows total hours per workerfor 1 week
	public static void  weeklyReport(Scanner  input ) {
		System.out.print("Week ending (MM/DD/YYYY) : ");
		String week = input.nextLine().trim();

		ArrayList<TimeEntry> entries = TimesheetFile.loadAll();   // read everything saved
        	ArrayList<String> workers = new ArrayList<>();            // each worker's name, once

		//1: list every worker with hours that week, with no repeats
		for (TimeEntry e : entries) {
			if (e.getWeekEnding().equals(week) && !workers.contains(e. getWorker())) {
			workers.add(e.getWorker());
			}
		}
		if (workers.isEmpty()) {                                  // nothing saved for that week
            		System.out.println("No hours found for week ending " + week);
            		return;       // stop here
        	}

        System.out.println();
        System.out.println("Hours per worker, week ending " + week);
        double grandTotal = 0;

        // Step 2: for each worker, add up all their hours that week (all clients combined)
        for (String worker : workers) {
            double total = 0;
            for (TimeEntry e : entries) {
                if (e.getWeekEnding().equals(week) && e.getWorker().equals(worker)) {
                    total = total + e.getHours();
                }
            }
            System.out.println(worker + ": " + total + " hours");
            grandTotal = grandTotal + total;
        }
        System.out.println("Total: " + grandTotal + " hours");
    }

// Shows total hours per client for one week (for invoices)
public static void clientReport(Scanner input) {
        System.out.print("Week ending (MM/DD/YYYY): ");
        String week = input.nextLine().trim();

        ArrayList<TimeEntry> entries = TimesheetFile.loadAll();
        ArrayList<String> clients = new ArrayList<>();            // each client's name, once

        // Step 1: list every client with hours that week, with no repeats
        for (TimeEntry e : entries) {
            if (e.getWeekEnding().equals(week) && !clients.contains(e.getClient())) {
                clients.add(e.getClient());
            }
        }

        if (clients.isEmpty()) {
            System.out.println("No hours found for week ending " + week);
            return;
        }

        System.out.println();
        System.out.println("Hours per client, week ending " + week);
        double grandTotal = 0;

        // Step 2: for each client, add up every worker's hours there that week
        for (String client : clients) {
            double total = 0;
            for (TimeEntry e : entries) {
                if (e.getWeekEnding().equals(week) && e.getClient().equals(client)) {
                    total = total + e.getHours();
                }
            }
            System.out.println(client + ": " + total + " hours");
            grandTotal = grandTotal + total;
        }
        System.out.println("Total: " + grandTotal + " hours");
    }
}
