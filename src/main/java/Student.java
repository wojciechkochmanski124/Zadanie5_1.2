public class Student {

    private String Name;
    private int Age;
    private String Field;
    private String BirthDate;

    public Student(String name, int age, String field, String birthDate) {
        Name = name;
        Age = age;
        Field = field;
        BirthDate = birthDate;
    }

    public String GetName() { return Name; }
    public int GetAge() { return Age; }
    public String GetField() { return Field; }
    public String GetBirthDate() { return BirthDate; }

    public String ToString() {
        return Name + " " + Age + " " + Field + " " + BirthDate;
    }

    public boolean HasNameAndAge(String name, int age) {
        return this.Age == age && this.Name.equalsIgnoreCase(name);
    }

    public static Student Parse(String str) {
        // data
        String[] data = str.split(" ", 4);

        if (data.length < 4) {
            return new Student("ParseError", -1, "None", "Unknown");
        }

        String name = data[0];
        int age = Integer.parseInt(data[1]);
        String field = data[2];
        String birthDate = data[3];

        return new Student(name, age, field, birthDate);
    }
}
