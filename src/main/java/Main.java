import java.util.List;

public class Main {
  public static void main(String[] args) {
    Service service = new Service();
    List<Student> studenci = service.pobierzStudentow();
    System.out.println("Liczba studentow: " + studenci.size());
  }
}