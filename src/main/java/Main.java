/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Service s = new Service();
    Scanner sc = new Scanner(System.in);

    while (true) { // menu wyboru
      System.out.println("\n1 - Dodaj studenta");
      System.out.println("2 - Pokaż wszystkich studentów");
      System.out.println("0 - Wyjście");
      System.out.print("Wybierz opcję: ");

      int option = sc.nextInt();
      sc.nextLine();

      try {
        if (option == 1) {
          System.out.print("Podaj imię: ");
          String name = sc.nextLine();

          System.out.print("Podaj wiek: ");
          int age = sc.nextInt();
          sc.nextLine();

          s.addStudent(new Student(name, age));
          System.out.println("Dodano studenta.");
        } else if (option == 2) {
          var students = s.getStudents();
          for (Student current : students) {
            System.out.println(current.ToString());
          }
        } else if (option == 0) {
          break;
        }
      } catch (IOException e) {
        System.out.println("Błąd: " + e.getMessage());
      }
    }
  }
}
