package software.ulpgc.katas.view;

import software.ulpgc.katas.model.DepartmentStatistics;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class TextStatisticsWriter implements StatisticsWriter{
    private static final String ROW = "%s: %d empleados, %.2f años de experiencia media";
    private final OutputStream output;

    public TextStatisticsWriter(OutputStream output) {
        this.output = output;
    }

    @Override
    public void write(List<DepartmentStatistics> statistics) throws IOException {
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(output, StandardCharsets.UTF_8));
        for (DepartmentStatistics departmentStatistics: statistics){
            writer.println(format(departmentStatistics));
        }
        writer.flush();
        if (writer.checkError()) throw new IOException("No se ha podido escribir el resumen");
    }

    private String format(DepartmentStatistics statistics){
        return String.format(ROW,
                statistics.department(),
                statistics.employess(),
                statistics.averageYearsOfExperience()
                );
    }
}
