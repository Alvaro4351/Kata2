package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

public class TsvEmployeeDeserializer implements EmployeeDeserializer {

    private static final String SEPARATOR = "\t";
    private static final int COLUMNS = 11;
    private static final int NAME = 0;
    private static final int DEPARTMENT = 3;
    private static final int YEARS_OF_EXPERIENCE = 8;


    @Override
    public Employee deserialize(String line) throws InvalidRowException {
        return deserialize(line.split(SEPARATOR, -1));
    }

    private Employee deserialize(String[] fields) throws InvalidRowException {
        checkColumnCount(fields);
        return new Employee(
                fields[NAME],
                requireText(fields[DEPARTMENT], "Department"),
                toInt(fields[YEARS_OF_EXPERIENCE], "Years of Experience")
        );
    }

    private void checkColumnCount(String[] fields) throws InvalidRowException {
        if (fields.length != COLUMNS){
            throw new InvalidRowException("Se esperaban " + COLUMNS + " columnas y hay " + fields.length);
        }
    }

    private int toInt(String value, String column) throws InvalidRowException {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e){
            throw new InvalidRowException(value + " no es un número valido en la columna " + column );
        }
    }

    private String requireText(String value, String column) throws InvalidRowException {
        if (value.isBlank()){
            throw new InvalidRowException("La columna " + column + " esta vacia");
        }
        return value;
    }


}
