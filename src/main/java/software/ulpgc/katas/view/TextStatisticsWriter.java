package software.ulpgc.katas.view;

import software.ulpgc.katas.model.DepartmentStatistics;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class TextStatisticsWriter implements StatisticsWriter{
    private static final String ROW = "%s: %d employees, %.2f average years of experience";
    private final OutputStream output;

    public TextStatisticsWriter(OutputStream output) {
        this.output = output;
    }

    @Override
    public void write(List<DepartmentStatistics> statistics) throws IOException {
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(output, StandardCharsets.UTF_8));
        statistics.stream()
                .map(this::format)
                .forEach(writer::println);
        writer.flush();
        if (writer.checkError()) throw new IOException("Could not write the summary");

    }

    private String format(DepartmentStatistics statistics) {
        return String.format(ROW,
                statistics.department(),
                statistics.employees(),
                statistics.averageYearsOfExperience()
        );
    }
}
