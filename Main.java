import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        StudentDAO dao = new StudentDAO();
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Add  2.Delete  3.Search  4.List all  5.Exit");
            String choice = in.nextLine();
            switch (choice) {
                case "1" -> {
                    System.out.print("Name: "); String n = in.nextLine();
                    System.out.print("Email: "); String e = in.nextLine();
                    System.out.print("Major: "); String m = in.nextLine();
                    System.out.print("GPA: ");
                    try {
                        double g = Double.parseDouble(in.nextLine());
                        dao.add(new Student(0, n, e, m, g));
                        System.out.println("Added.");
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid GPA.");
                    }
                }
                case "2" -> {
                    System.out.print("ID: ");
                    try {
                        int id = Integer.parseInt(in.nextLine());
                        System.out.println(dao.delete(id) ? "Deleted." : "Not found.");
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid ID.");
                    }
                }
                case "3" -> {
                    System.out.print("Name: ");
                    dao.search(in.nextLine()).forEach(System.out::println);
                }
                case "4" -> dao.getAll().forEach(System.out::println);
                case "5" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}