package software.ulpgc.katas.stats;


import software.ulpgc.katas.model.DepartmentStatistics;
import software.ulpgc.katas.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class DepartmentSummarizer implements EmployeeSummarizer {

    @Override
    public List<DepartmentStatistics> summarize(List<Employee> employees) {
        Map<String, List<Employee>> byDepartment = groupByDepartment(employees);
        List<DepartmentStatistics> statistics = new ArrayList<>();
        for(String department: byDepartment.keySet()){
            statistics.add(summarizeOf(department, byDepartment.get(department)));
        }
        return statistics;
    }

    private Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        Map<String, List<Employee>> group = new TreeMap<>();
        for(Employee employee: employees){
            String department = employee.department();
            if ( ! group.containsKey(department)){
                group.put(department, new ArrayList<>());
            }
            group.get(department).add(employee);
        }
        return group;
    }

    private DepartmentStatistics summarizeOf(String department, List<Employee> employees) {
        return new DepartmentStatistics(department, employees.size(), averageYearsOfExperience(employees));
    }

    private double averageYearsOfExperience(List<Employee> employees) {
        int total = 0;
        for(Employee employee: employees){
            total += employee.yearsOfExperience();
        }
        return (double) total / employees.size();
    }
}
