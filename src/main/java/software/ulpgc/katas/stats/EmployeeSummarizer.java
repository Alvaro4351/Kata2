package software.ulpgc.katas.stats;

import software.ulpgc.katas.model.DepartmentStatistics;
import software.ulpgc.katas.model.Employee;

import java.util.List;

public interface EmployeeSummarizer {
    List<DepartmentStatistics> summarize(List<Employee> employees);
}
