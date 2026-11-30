# Study Hours Tracker

A Java command-line tool that logs study time per class and shows where my study hours actually go each week.

## The Problem

I spend a lot of time studying, but I have no idea how that time is split between my classes. Without real numbers, I can't tell whether a class is getting too much or too little of my time until a bad grade tells me. This tool records every study session so I can see real numbers instead of guessing.

## How It Works

Every run of the program is one command. The program reads the command, does one job, and exits.

- **`add`** logs time after the fact. It parses times like `2h`, `90m` or `1h30m` and appends one row to `data/sessions.csv`.
- **`start` / `stop`** is a live timer. Since `start` and `stop` are two separate runs of the program, `start` writes the class and start time to `data/active.txt`, and `stop` reads that file, calculates the minutes, saves the session to `sessions.csv`, and deletes `active.txt`.
- **`goal`** sets a weekly goal for a class and saves it in `data/goals.csv` (one goal per class; setting it again replaces it).
- **`report`** reads `sessions.csv`, keeps only sessions from the current week (Monday to Sunday), adds up the minutes per class, and shows each class's goal and progress percentage.
- **`classes`** lists every class that has logged time.

Class names are stored in upper case, so `cs180` and `CS180` count as the same class.

![System Diagram](docs/system-diagram.png)

Diagram source: [system-diagram.drawio](docs/system-diagram.drawio)

### Code structure

| File | Responsibility |
|---|---|
| `src/Main.java` | Reads the command and routes it; prints all errors in one place |
| `src/Tracker.java` | The `add`, `start` and `stop` commands |
| `src/Report.java` | The `report` and `classes` commands |
| `src/Session.java` | One study session and its CSV format |
| `src/SessionStore.java` | Reads and writes `data/sessions.csv` |
| `src/ActiveTimer.java` | Remembers a running timer in `data/active.txt` |
| `src/GoalStore.java` | Reads and writes weekly goals in `data/goals.csv` |
| `src/TimeParser.java` | Turns `2h` / `90m` / `1h30m` into minutes |

## Tech Stack

- **Language:** Java (command line), JDK 17 or newer
- **Libraries:** Java standard library only: `java.time` (timestamps, durations, weeks), `java.nio.file` (reading/writing files), `String.format` / `printf` (table output). No external libraries.
- **Data storage:** `data/sessions.csv` (one row per session: `class,start,end,minutes`), `data/active.txt` (a running timer) and `data/goals.csv` (one row per class: `class,minutes`)
- **Tools:** Git/GitHub, draw.io

## Setup and Running

1. Install a JDK, version 17 or newer. Check with:
   ```
   java -version
   ```
2. Clone the repo and go into it:
   ```
   git clone https://github.com/zhangirhanbauyrzhan1/study-hours-tracker.git
   cd study-hours-tracker
   ```
3. Compile:
   ```
   javac -d out src/*.java
   ```
4. Run a command (always from the repo folder, since the data files are saved in `data/`):
   ```
   java -cp out Main <command>
   ```

### Commands

| Command | What it does |
|---|---|
| `start <class>` | Start a live timer, e.g. `start CS180` |
| `stop` | Stop the timer and save the session |
| `add <class> <time>` | Log time after the fact, e.g. `add MA1610 2h`, `90m` or `1h30m` |
| `goal <class> <time>` | Set a weekly goal, e.g. `goal CS180 6h` |
| `report` | Show this week's time per class, with goals and progress |
| `classes` | List every class with logged time |

### Example

```
$ java -cp out Main start CS180
Timer started for CS180.

$ java -cp out Main stop
Session saved: CS180, 45 min.

$ java -cp out Main add MA1610 1h30m
Saved 90 min for MA1610.

$ java -cp out Main add ENTR200 45m
Saved 45 min for ENTR200.

$ java -cp out Main goal CS180 6h
Weekly goal for CS180 set to 6h.

$ java -cp out Main report
This week (Nov 23 - Nov 29)
Class            Time     Goal  Progress
CS180          0h 45m    6h 0m       12%
ENTR200        0h 45m        -         -
MA1610         1h 30m        -         -
---------------------------------------
Total           3h 0m

$ java -cp out Main stop
Error: No timer is running. Start one with "start <class>".
```

## Roadmap

**MVP**
- [x] Project setup and usage message
- [x] Session class and CSV storage
- [x] Command routing
- [x] Manual `add`
- [x] Live timer (`start` / `stop`)
- [x] Weekly report and class list
- [x] Edge cases: missing file, corrupted rows, class name case, times over 24h
- [x] README with setup and examples

**Version 2.0 (Schedule quadrant)**
- [x] Weekly goals per class (built on the `feature/weekly-goals` branch)
- [ ] Reminders when I haven't studied
- [ ] Edit / delete a wrong entry
- [ ] Daily totals
- [ ] Study streaks
- [ ] Bar charts in the terminal

## Demo

Video walkthrough: https://youtu.be/hfJo3GX5fYM

## Planning Documents

- [Eisenhower Matrix](docs/eisenhower-matrix.md)
- [System Diagram](docs/system-diagram.png)
