import java.io.IOException;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Service s = new Service();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Dodaj studenta");
            System.out.println("2 - Pokaż wszystkich studentów");
            System.out.println("3 - Pokaż studentów o podanym wieku i nazwisku");
            System.out.println("4 - Filtrowanie studentów po przedziale wiekowym");
            System.out.println("5 - Wyświetl liczbę studentów w bazie");
            System.out.println("6 - Znajdź studenta po imieniu i nazwisku");
            System.out.println("0 - Wyjście");
            System.out.print("Wybierz opcję: ");

            int option;
            try {
                option = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Niepoprawny wybór!");
                continue;
            }

            if (option == 1) {
                try {
                    System.out.print("Podaj imię i nazwisko (imię_nazwisko): ");
                    String name = sc.nextLine();

                    System.out.print("Podaj wiek: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Podaj kierunek studiów: ");
                    String field = sc.nextLine();

                    System.out.print("Podaj datę urodzenia (YYYY-MM-DD): ");
                    String birthDate = sc.nextLine();

                    s.addStudent(new Student(name, age, field, birthDate));
                    System.out.println("Student dodany!");

                } catch (Exception e) {
                    System.out.println("Błąd przy dodawaniu studenta!");
                }
            }

            else if (option == 2) {
                try {
                    var students = s.getStudents();
                    if (students.isEmpty()) {
                        System.out.println("Brak zapisanych studentów!");
                    }
                    for (Student current : students) {
                        System.out.println(current.ToString());
                    }
                } catch (IOException e) {
                    System.out.println("Błąd odczytu z pliku!");
                }
            }

            else if (option == 3) {
                try {
                    System.out.print("Podaj imię i nazwisko (imię_nazwisko): ");
                    String searchName = sc.nextLine();

                    System.out.print("Podaj wiek: ");
                    int searchAge = Integer.parseInt(sc.nextLine());

                    var students = s.getStudents();
                    boolean found = false;

                    for (Student current : students) {
                        if (current.HasNameAndAge(searchName, searchAge)) {
                            System.out.println(current.ToString());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Brak studentów o podanym nazwisku i wieku.");
                    }

                } catch (IOException e) {
                    System.out.println("Błąd odczytu z pliku!");
                } catch (NumberFormatException e) {
                    System.out.println("Niepoprawny wiek!");
                }
            }

            else if (option == 4) {
                try {
                    System.out.print("Podaj minimalny wiek: ");
                    int minAge = Integer.parseInt(sc.nextLine());

                    System.out.print("Podaj maksymalny wiek: ");
                    int maxAge = Integer.parseInt(sc.nextLine());

                    var students = s.getStudents();
                    boolean found = false;

                    for (Student current : students) {
                        if (current.GetAge() >= minAge && current.GetAge() <= maxAge) {
                            System.out.println(current.ToString());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Brak studentów w podanym przedziale wiekowym.");
                    }

                } catch (IOException e) {
                    System.out.println("Błąd odczytu z pliku!");
                } catch (NumberFormatException e) {
                    System.out.println("Niepoprawny wiek!");
                }
            }

            else if (option == 5) {
                try {
                    var students = s.getStudents();
                    System.out.println("Liczba studentów w bazie: " + students.size());
                } catch (IOException e) {
                    System.out.println("Błąd odczytu z pliku!");
                }
            }
            else if (option == 6) {
                try {
                    System.out.print("Podaj imię i nazwisko studenta do wyszukania: ");
                    String name = sc.nextLine();

                    Student found = s.findStudentByName(name);

                    if (found != null) {
                        System.out.println("Znaleziono studenta: ");
                        System.out.println(found.ToString());
                    } else {
                        System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
                    }
                } catch (IOException e) {
                    System.out.println("Błąd odczytu z pliku!");
                }
            }

            else if (option == 0) {
                System.out.println("Zamykanie programu...");
                break;
            }

            else {
                System.out.println("Nieznana opcja!");
            }
        }

        sc.close();
    }
}
