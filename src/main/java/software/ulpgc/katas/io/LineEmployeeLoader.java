package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.IntStream;

public class LineEmployeeLoader implements EmployeeLoader{
    private final InputStream input;
    private final EmployeeDeserializer deserializer;

    public LineEmployeeLoader(InputStream input, EmployeeDeserializer deserializer) {
        this.input = input;
        this.deserializer = deserializer;
    }

    @Override
    public List<Employee> load() throws IOException {
        return load(readlines());
    }

    private List<Employee> load(List<String> lines) {
        return IntStream.range(1, lines.size())
                .filter(index -> !lines.get(index).isBlank())
                .mapToObj(index -> deserialize(lines.get(index), index + 1))
                .toList();
    }

    private Employee deserialize(String line, int lineNumber) {
        try{
            return deserializer.deserialize(line);
        } catch (InvalidRowException e) {
            throw new InvalidRowException("Line " + lineNumber + ": " + e.getMessage());
        }
    }

    private List<String> readlines() throws IOException {
        return new String(input.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
    }
}
