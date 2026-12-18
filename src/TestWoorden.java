public class TestWoorden {
  static void main(String[] args) {
    System.out.println("*** Test: constructor");
    Woorden w = new Woorden();
    System.out.println(w);

    System.out.println("*** Test: telWoorden");
    w.telWoorden();
    System.out.println(w);
    System.out.println("*** Test: toonOverzicht");
    w.toonOverzicht();
    System.out.println("*** Test: verwijderEnToonMeestVoorkomende");
    w.verwijderEnToonMeestVoorkomende();
    System.out.println(w);
    w.verwijderEnToonMeestVoorkomende();
    System.out.println(w);
  }
}
