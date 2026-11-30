# CrewHours

A Java command-line tool that logs workers' weekly hours by client and prints weekly totals per worker and per client.

## The Problem

I handle payroll tracking and invoicing for two staffing and construction companies by myself. Every week I add up each worker's hours from timesheets that each comapny send me through email, from 20-50 per week and many workers split their week across different clients and jobsites. Doing this by hand is slow and it's easy to make mistakes, which affects both paychecks and invoices. I built CrewHours so I can log hours once and get the totals I need for payroll and invoices.

## How It Works

Each entry is one worker, at one client, for one week (week ending date), with their total hours. Entries are saved to a CSV file, so they're still there next time the program runs and the file can be opened in Excel or Google Sheets.

- **Add weekly hours:** asks for worker, client, week ending date, and hours, then saves one line to `data/timesheet.csv`
- **Weekly report:** for a chosen week, shows total hours per worker (a worker at 2 jobsites gets one combined total) — used for payroll
- **Client report:** for a chosen week, shows total hours per client — used for invoices
- **Input checks:** won't accept empty names, commas, wrong date format, or hours that aren't a number from 0 to 168, and asks again instead of crashing

### System Diagram

```mermaid
flowchart LR
    U[User] -->|menu choice| M["Main.java<br/>(entry point: main)"]
    M -->|creates| T[TimeEntry.java]
    M -->|save entry| F[TimesheetFile.java]
    M -->|run report| R[Reports.java]
    R -->|load all entries| F
    F <-->|read / write rows| C[(data/timesheet.csv)]
    R -->|prints totals| O[Terminal]
```

- `Main.java` — shows the menu, asks for input, and checks it
- `TimeEntry.java` — one row: worker, client, week ending, hours
- `TimesheetFile.java` — saves entries to the CSV and reads them back
- `Reports.java` — adds up hours per worker or per client for a week

## Eisenhower Matrix

| | Urgent | Not Urgent |
|---|---|---|
| **Important** | **DO (MVP):** add weekly entry, save to CSV, read CSV, weekly totals per worker, totals per client, input checks | **SCHEDULE:** pay rates and payroll totals, client billing rates for invoices, overtime warning over 40 hours, export reports to a file |
| **Not Important** | **DELEGATE:** `Scanner` for input, `FileWriter`/`BufferedReader` for the CSV, Git and GitHub for version control | **DELETE:** GUI, web dashboard, database, mobile app |

## Tech Stack

- **Language:** Java (tested with Java 25)
- **Libraries:** none, only Java's built-in tools (`Scanner`, `FileWriter`, `BufferedReader`, `ArrayList`)
- **Storage:** plain CSV file (`data/timesheet.csv`)
- **Version control:** Git and GitHub

## Setup

You need Java (JDK) installed. Check with `javac -version`.

```bash
git clone https://github.com/Marvelous26/CrewHours
cd CrewHours
javac src/*.java
java -cp src Main
```

Run the commands from the `CrewHours` folder so the program can find the `data` folder.

## Usage

```
=== CrewHours ===
1. Add weekly hours
2. Weekly report (hours per worker)
3. Client report (hours per client)
4. Quit
Choose 1-4: 2
Week ending (MM/DD/YYYY): 11/22/2026

Hours per worker, week ending 11/22/2026
Maria Lopez: 48.0 hours
Jose Castro: 40.0 hours
Total: 88.0 hours
```

## Future Plans

- [ ] Add pay rates per worker and show payroll totals in dollars
- [ ] Add billing rates per client and show invoice totals in dollars
- [ ] Warn when a worker goes over 40 hours in a week
- [ ] Export a report to its own file
- [ ] Edit or delete a saved entry
