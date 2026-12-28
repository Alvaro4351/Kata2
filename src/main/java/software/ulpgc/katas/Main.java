package software.ulpgc.katas;

import software.ulpgc.katas.io.InvalidRowException;
import software.ulpgc.katas.io.LineEmployeeLoader;
import software.ulpgc.katas.io.TsvEmployeeDeserializer;
import software.ulpgc.katas.model.DepartmentStatistics;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.stats.DepartmentSummarizer;
import software.ulpgc.katas.view.TextStatisticsWriter;

import java.io.*;
import java.net.URI;
import java.util.List;

public class Main {
    private static final String EMPLOYEES_FILE = "src/main/resources/employees.tsv";
    private static final String EMPLOYEES_URL = "https://raw.githubusercontent.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning/refs/heads/main/Employee%20Dataset%20-%20TSV.txt";
    private static final String SUMMARY_FILE = "resumen.txt";

    public static void main(String[] args) {
        fromFileToConsole();
        fromURLToFile();

    }

    private static void fromFileToConsole() {
        try (InputStream input = new FileInputStream(EMPLOYEES_FILE)){
            process(input, System.out);
        } catch(IOException | InvalidRowException e) {
            System.err.println("Could not process the file: " + e.getMessage());
        }
    }

    private static void fromURLToFile() {
        try (InputStream input = URI.create(EMPLOYEES_URL).toURL().openStream();
             OutputStream output = new FileOutputStream(SUMMARY_FILE)){
                process(input, output);
                System.out.println("Summary saved in " + SUMMARY_FILE);
        } catch (IOException | InvalidRowException e){
            System.err.println("Could not process the URL: " + e.getMessage());
        }
    }

    private static void process(InputStream input, OutputStream output) throws IOException {
        List<Employee> employees = new LineEmployeeLoader(input, new TsvEmployeeDeserializer()).load();
        List<DepartmentStatistics> statistics = new DepartmentSummarizer().summarize(employees);
        new TextStatisticsWriter(output).write(statistics);

    }
}
