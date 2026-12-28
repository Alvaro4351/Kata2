package software.ulpgc.katas.view;

import software.ulpgc.katas.model.DepartmentStatistics;

import java.io.IOException;
import java.util.List;

public interface StatisticsWriter {
    void write(List<DepartmentStatistics> statistics) throws IOException;
}
