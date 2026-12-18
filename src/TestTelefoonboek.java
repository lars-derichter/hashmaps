public class TestTelefoonboek {
  static void main(String[] args) {
    Telefoonboek telefoonboek = new Telefoonboek();
    System.out.println("*** Test: telefoonboek ***");
    System.out.println(telefoonboek);
    System.out.println("*** Test: aantal contacten: " + telefoonboek.telContacten());
    System.out.println("nummer van Jan: " + telefoonboek.zoekTelefoonNummer("Jan"));
    System.out.println("nummer van Theo: " + telefoonboek.zoekTelefoonNummer("Theo"));
    System.out.println("*** Test: VoegToe");
    telefoonboek.voegToe("Lars", "123");
    System.out.println(telefoonboek);
    System.out.println("*** Test: isGevonden");
    System.out.println("Zit Lars in mijn contacten? " + telefoonboek.isGevonden("Lars"));
    System.out.println("Zit Enhar in mijn contacten? " + telefoonboek.isGevonden("Enhar"));
    System.out.println("*** Test: alleNamen");
    telefoonboek.alleNamen();
    System.out.println("*** Test alleNummers");
    telefoonboek.alleNummers();
    System.out.println("*** Test: toonContacts");
    telefoonboek.toonContacts();
    System.out.println("*** Test: verwijderDubbeleNummers");
    telefoonboek.verwijderDubbeleNummers();
    telefoonboek.toonContacts();
  }
}
