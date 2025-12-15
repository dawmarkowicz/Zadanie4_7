import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Service {

  private final int KLUCZ = 3;

  private String odszyfruj(String tekst) {
    String wynik = "";

    for (int i = 0; i < tekst.length(); i++) {
      char znak = tekst.charAt(i);
      znak -= KLUCZ;
      wynik += znak;
    }
    return wynik;
  }

  public List<Student> pobierzStudentow() {
    List<Student> studenci = new ArrayList<>();
    try {
      BufferedReader br = new BufferedReader(new FileReader("db.txt"));
      String linia;

      while ((linia = br.readLine()) != null) {
        String odszyfrowanaLinia = odszyfruj(linia);
        String[] dane = odszyfrowanaLinia.split(" ");
        String imie = dane[0];
        String nazwisko = dane[1];
        int wiek = Integer.parseInt(dane[2]);
        studenci.add(new Student(imie, nazwisko, wiek));
      }
      br.close();
    } catch (IOException e) {
      e.printStackTrace();
    }
    return studenci;
  }
}