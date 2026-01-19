import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class Service {

    private static final int KEY = 3;

    private static String caesar(String text, int key) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {                 // wielkie litery
                int offset = (c - 'A' + key) % 26;
                if (offset < 0) offset += 26;
                sb.append((char)('A' + offset));
            } else if (c >= 'a' && c <= 'z') {          // małe litery
                int offset = (c - 'a' + key) % 26;
                if (offset < 0) offset += 26;
                sb.append((char)('a' + offset));
            } else if (c >= '0' && c <= '9') {          // cyfry
                int offset = (c - '0' + key) % 10;
                if (offset < 0) offset += 10;
                sb.append((char)('0' + offset));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    private static String encrypt(String text) {
        return caesar(text, KEY);
    }

    private static String decrypt(String text) {
        return caesar(text, -KEY);
    }

    public void addStudent(Student student) throws IOException {
        try (FileWriter f = new FileWriter("db.txt", true);
             BufferedWriter b = new BufferedWriter(f)) {

            String line = student.ToString();
            String encrypted = encrypt(line);

            b.append(encrypted);
            b.newLine();
        }
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();

        try (FileReader f = new FileReader("db.txt");
             BufferedReader reader = new BufferedReader(f)) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String decrypted = decrypt(line);
                ret.add(Student.Parse(decrypted));
            }
        }

        return ret;
    }

    public Student findStudentByName(String name) throws IOException {
        try (FileReader f = new FileReader("db.txt");
             BufferedReader reader = new BufferedReader(f)) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String decrypted = decrypt(line);
                Student student = Student.Parse(decrypted);

                // Porównanie imienia ignorując wielkość liter i białe znaki
                if (student.GetName().trim().equalsIgnoreCase(name.trim())) {
                    return student;
                }
            }
        }

        return null;
    }
}
