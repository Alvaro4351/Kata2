package software.ulpgc.katas;

import software.ulpgc.katas.io.EmployeeLoader;
import software.ulpgc.katas.io.InvalidRowException;
import software.ulpgc.katas.io.LineEmployeeLoader;
import software.ulpgc.katas.io.TsvEmployeeDeserializer;
import software.ulpgc.katas.model.DepartmentStatistics;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.stats.DepartmentSummarizer;
import software.ulpgc.katas.view.StatisticsWriter;
import software.ulpgc.katas.view.TextStatisticsWriter;


import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.util.List;

public class Main {
    private static final String EMPLOYEES_URL = "https://raw.githubusercontent.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning/refs/heads/main/Employee%20Dataset%20-%20TSV.txt";

    public static void main(String[] args) {
        try (InputStream input = URI.create(EMPLOYEES_URL).toURL().openStream()) {
            OutputStream output = new FileOutputStream("resumen.txt");
            List<Employee> employess = new LineEmployeeLoader(new TsvEmployeeDeserializer(), input).load();
            List<DepartmentStatistics> statistics = new DepartmentSummarizer().summarize(employess);
            StatisticsWriter writer = new TextStatisticsWriter(output);
            writer.write(statistics);
        } catch (IOException e) {
            System.err.println("Error leyendo los datos: " + e.getMessage());
        } catch (InvalidRowException e) {
            System.err.println("Fila inválida. " + e.getMessage());
        }
    }
}
