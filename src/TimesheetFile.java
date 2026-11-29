//Tools java needs for reading/writing files
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

//Handle saving  entries to the CSV file and read them back 
public class TimesheetFile {

	// Where entries are saved
	private static final String FILE_PATH = "data/timesheet.csv";

	//add one entry as a new line at the end  of the csv file
	public static void save(TimeEntry  entry) {
//try / catch: file work can fail (for example, the folder is missing). try attempts it, and catch handles the failure with a message instead of crashing.

	try {
		FileWriter writer = new FileWriter(FILE_PATH, true);
		writer.write(entry.toCsvLine() + "\n");    //write the entry , then go to a neew line
		writer.close();   // close  the file so it saves
	} catch (IOException  e) {
		System.out.println("Could not save entry: " + e.getMessage());  // show the problem instead of crashing
	}
}

// reads every line of the CSV and turns eavh one back into a TimeEntry
public static ArrayList<TimeEntry> loadAll() {
        ArrayList<TimeEntry> entries = new ArrayList<>();   // empty list to fill

	try {
		BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH));
		String line = reader.readLine();                // read the first line

            while (line != null) {                          // null means no more lines
                String[] parts = line.split(",");           // split at commas → 4 pieces
                if (parts.length == 4) {                    // skip broken lines
                    double hours = Double.parseDouble(parts[3]);   // turn "40.0" text into the number 40.0
                    entries.add(new TimeEntry(parts[0], parts[1], parts[2], hours));
                }
                line = reader.readLine();                   // move to the next line
            }
            reader.close();
        } catch (IOException e) {
            // File doesn't exist yet (nothing saved) → just return the empty list
        }

        return entries;
    }
}
