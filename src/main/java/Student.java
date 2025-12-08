public class Student {

  private String Name;
  private int Age;
  private String Field;

  public Student(String name, int age, String field) {
    Name = name;
    Age = age;
    Field = field;
  }

  public String GetName() { return Name; }
  public int GetAge() { return Age; }
  public String GetField() { return Field; }

  public String ToString() {
    return Name + " " + Age + " " + Field;
  }

  public boolean HasNameAndAge(String name, int age) {
    return this.Age == age && this.Name.equalsIgnoreCase(name);
  }

  public static Student Parse(String str) {
 
    String[] data = str.split(" ", 3);

    if (data.length < 2) {
      return new Student("ParseError", -1, "None");
    }

    String name = data[0];
    int age = Integer.parseInt(data[1]);
    String field;

    if (data.length == 2) {
      field = " - ";
    } else {
      field = data[2];
    }

    return new Student(name, age, field);
  }
}
