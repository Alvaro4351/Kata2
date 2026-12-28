package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;



public interface EmployeeDeserializer {
    Employee deserialize(String line) throws InvalidRowException;
}
