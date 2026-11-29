// One row on a timesheet: who worked, where, when, and how many hours
public class TimeEntry {

// the fields "headers" on where each entry is being held, no other class can change them 
	private String worker;  //worker's name input
	private String client;  // the company or jobsitre they are working in for that week 
	private String weekEnding;    //date as text  in Month/day/year
	private double hours;   // hours worked for the week; double allows decimals

// Contructor: runs when we create a new TimeEntry and stores the 4 values
public TimeEntry(String worker, String client, String weekEnding, double hours) {
	this.worker = worker;
	this.client = client;
	this.weekEnding = weekEnding;
	this.hours = hours;
}
//let other classes read the values, since  the feilds are private.
	public String getWorker()       {return worker; }
        public String getClient()       {return client; }
        public String getWeekEnding()   {return weekEnding; }
        public double getHours()       {return hours; }

// turn this entry into one line for the CSV file to save this entry as a file and not lose when we  quit
public String toCsvLine() {
	return  worker + "," + client + "," + weekEnding + "," + hours; 
}
}
