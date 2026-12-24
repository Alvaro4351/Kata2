package software.ulpgc.katas.stats;

import software.ulpgc.katas.model.DepartmentStatistics;
import software.ulpgc.katas.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class DepartmentSummarizer implements EmployeeSummarizer{
    @Override
    public List<DepartmentStatistics> summarize(List<Employee> employees) {
        return groupByDepartment(employees).entrySet().stream()
                .map(entry -> statisticsOf(entry.getKey(), entry.getValue()))
                .toList();
    }

    private Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::department, TreeMap::new, toList()));
    }

    private DepartmentStatistics statisticsOf(String department, List<Employee> employees) {
        return new DepartmentStatistics(
                department,
                employees.size(),
                averageYearsOfExperience(employees)
        );
    }

    private double averageYearsOfExperience(List<Employee> employees) {
        return employees.stream()
                .mapToInt(Employee::yearsOfExperience)
                .average()
                .orElse(0);
    }


}
