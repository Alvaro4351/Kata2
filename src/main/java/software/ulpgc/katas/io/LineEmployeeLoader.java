package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class LineEmployeeLoader implements EmployeeLoader{

    private final InputStream input;
    private final EmployeeDeserializer deserializer;

    public LineEmployeeLoader(InputStream input, EmployeeDeserializer deserializer) {
        this.input = input;
        this.deserializer = deserializer;
    }

    @Override
    public List<Employee> load() throws IOException, InvalidRowException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        reader.readLine();
        List<Employee> employees = new ArrayList<>();
        int lineNumber = 1;
        String line;
        while ((line = reader.readLine()) != null){
            lineNumber++;
            if(line.isBlank()) continue;
            employees.add(deserialize(line, lineNumber));
        }
        return employees;
    }

    private Employee deserialize(String line, int lineNumber) throws InvalidRowException {
        try{
            return deserializer.deserialize(line);
        } catch (InvalidRowException e){
            throw new InvalidRowException("Linea " + lineNumber + ": " + e.getMessage());
        }
    }
}
