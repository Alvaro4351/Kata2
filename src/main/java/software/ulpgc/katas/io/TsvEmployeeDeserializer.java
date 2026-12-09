package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

public class TsvEmployeeDeserializer implements EmployeeDeserializer {
    private static final String SEPARATOR = "\t";
    private static final int COLUMNS = 11;
    private static final int NAME = 0;
    private static final int DEPARTMENT = 3;
    private static final int YEARS_OF_EXPERIENCE = 8;

    @Override
    public Employee deserialize(String line) {
        return deserialize(line.split(SEPARATOR, -1));
    }

    private Employee deserialize(String[] fields) {
        checkColumnCount(fields);
        return new Employee(
                fields[NAME],
                requireText(fields[DEPARTMENT], "Department"),
                toInt(fields[YEARS_OF_EXPERIENCE], "Years of Experience")
        );
    }

    private void checkColumnCount(String[] fields) {
        if (fields.length != COLUMNS)
            throw new InvalidRowException("Expected " + COLUMNS + " columns but found " + fields.length);
    }

    private String requireText(String value, String column) {
        if (value.isBlank())
            throw new InvalidRowException("Column '" + column + "' is empty");
        return value;
    }

    private int toInt(String value, String column) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidRowException("'" + value + "' is not a valid number in column '" + column + "'");
        }
    }
}