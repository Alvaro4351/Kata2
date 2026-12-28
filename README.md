# Kata 2 - Input, output and data loading

## Goal

This program reads a list of employees from an `InputStream`, turns each row into an `Employee` object and writes a summary to an `OutputStream`. The summary shows, for each department, how many employees it has and their average years of experience.

The point of the kata is that the same code works no matter where the data comes from or where the result goes. In this version the data is read from a local file and from a URL, and the summary is written to the console and to a file.

## How to build and run

1. Clone the repository and open the project folder in IntelliJ IDEA. It is a Maven project, so IntelliJ imports it automatically.
2. Make sure the project uses JDK 21 (File > Project Structure > Project > SDK).
3. Run the `Main` class (`src/main/java/software/ulpgc/katas/Main.java`) with the green Run button. IntelliJ compiles the project before running it.

The program has to be run with the project root as the working directory (the default in IntelliJ), because the paths of the input file and the output file are relative to it.

When it runs, the summary of the local file is printed in the console and the summary of the URL is saved in `resumen.txt`.

## Dependencies and JDK version

- JDK 21
- Maven
- No external libraries
- An internet connection is needed to read from the URL

## Structure and main classes

The dataset is in `src/main/resources/employees.tsv` (25 employees, separated by tabs). Only the name, the department and the years of experience are used.

The code is split into four packages, one for each step of the program:

- `model`: `Employee`, which represents one row of the file, and `DepartmentStatistics`, which represents one line of the summary.
- `io`: reading the data. `TsvEmployeeDeserializer` turns one line into an `Employee` and checks that the line is valid. `LineEmployeeLoader` reads the whole `InputStream`, skips the header and empty lines, and uses the deserializer for each line. `InvalidRowException` is thrown when a row is wrong, with a message that says which line failed and why.
- `stats`: `DepartmentSummarizer` groups the employees by department and calculates the number of employees and the average experience.
- `view`: `TextStatisticsWriter` gives format to the summary and writes it to the `OutputStream` it receives.

Each of these classes implements an interface (`EmployeeDeserializer`, `EmployeeLoader`, `EmployeeSummarizer`, `StatisticsWriter`) and receives what it needs through its constructor. `Main` is the only class that creates the concrete objects and the streams, connects them and handles the errors. Because of this, changing the source or the destination only means changing `Main`.

## Video

https://youtu.be/W7wuGLV7lyM

## How the kata was repeated

The kata was done three times, each time from scratch in its own branch, starting from the same base commit on `master`. The structure was the same in all of them; only a small detail changed:

- `repeticion-1`: reads from a file and writes to the console. Written with loops.
- `repeticion-2`: reads from a URL and writes to a file. Apart from `Main`, the classes stayed the same, which showed that the design did not depend on the source or the destination.
- `repeticion-3`: uses Java streams instead of loops, and `Main` uses both sources and both destinations. To use the exception inside the stream lambdas, `InvalidRowException` was changed to extend `RuntimeException`, so it is now caught explicitly in `Main`.

The third repetition is the final version and is merged into `master`.

## Verification

The program was tested manually with these cases:

- Correct file: it shows 5 departments with the expected values. For example, Sales has 3 employees with 1, 2 and 7 years of experience, so the average is 3.33.
- Reading from the URL gives the same summary as reading from the file.
- Writing to the console, to `resumen.txt` and to a `ByteArrayOutputStream` gives the same result.
- A file that does not exist or an invalid URL shows a clear error message instead of a stack trace.
- An empty file does not cause an error; it just produces an empty summary.
- A row with missing columns shows a message like `Line 4: Expected 11 columns but found 2`.
- A non-numeric value in the years of experience shows which value and which column are wrong.
- Shuffling the rows of the file gives exactly the same summary, because the departments are always sorted alphabetically.

Output with the dataset:

```
Development: 1 employees, 0.00 average years of experience
R&D: 7 employees, 3.00 average years of experience
Sales: 3 employees, 3.33 average years of experience
Software Development: 13 employees, 1.46 average years of experience
Training: 1 employees, 8.00 average years of experience
```
