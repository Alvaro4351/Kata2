package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.IOException;

public interface EmployeeDeserializer {
    Employee deserialize(String line) throws InvalidRowException;
}
