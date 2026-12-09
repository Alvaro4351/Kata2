package software.ulpgc.katas;

import software.ulpgc.katas.io.InvalidRowException;
import software.ulpgc.katas.io.LineEmployeeLoader;
import software.ulpgc.katas.io.TsvEmployeeDeserializer;
import software.ulpgc.katas.model.DepartmentStatistics;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.stats.DepartmentSummarizer;
import software.ulpgc.katas.view.StatisticsWriter;
import software.ulpgc.katas.view.TextStatisticsWriter;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (InputStream input = new FileInputStream("src/main/resources/employees.tsv")) {
            List<Employee> employees = new LineEmployeeLoader(input, new TsvEmployeeDeserializer()).load();
            List<DepartmentStatistics> statistics = new DepartmentSummarizer().summarize(employees);
            StatisticsWriter writer = new TextStatisticsWriter(System.out);
            writer.write(statistics);
        } catch (FileNotFoundException e) {
            System.err.println("No se encuentra el fichero: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error leyendo los datos: " + e.getMessage());
        } catch (InvalidRowException e) {
            System.err.println("Fila inválida. " + e.getMessage());
        }
    }
}
