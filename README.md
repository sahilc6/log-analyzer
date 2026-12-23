# Log Analyzer CLI

A lightweight Java command-line tool that streams log files and prints a summary of entry counts and top error messages.

## Features

- Counts total processed lines
- Breaks down counts by log level (`ERROR`, `WARN`, `INFO`)
- Lists the most frequent `ERROR` messages (defaults to the top 3)

## Assumed Log Format

Each line is expected to begin with a recognized log level token (followed by whitespace or end-of-line):

```text
ERROR Something bad happened
WARN Something looks off
INFO Application started
```

Unrecognized lines still count toward the total line count, but are omitted from level and error breakdowns.

## Usage

### Compile

```bash
javac -d out src/main/java/com/example/loganalyzer/*.java
```

### Run

```bash
# Default (top 3 errors)
java -cp out com.example.loganalyzer.Main path/to/logfile.log

# Custom error limit
java -cp out com.example.loganalyzer.Main path/to/logfile.log --top 5
```

### Example Output

```text
Total lines: 120
ERROR: 14
WARN: 26
INFO: 80

Top errors:
9x Connection timed out
5x NullPointerException in worker
```
