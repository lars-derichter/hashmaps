public class TestWachtrij {
  public static void main(String[] args) {
    Wachtrij wachtrij = new Wachtrij();
    System.out.println("*** Test: voegToe");
    wachtrij.voegToe("Aalap");
    wachtrij.voegToe("Joshue");
    wachtrij.voegToe("Lars");
    wachtrij.voegToe("Enhar");
    System.out.println(wachtrij);
    System.out.println("*** Test: bediend");
    wachtrij.bediend("Joshue");
    wachtrij.bediend("Lars");
    System.out.println(wachtrij);
    System.out.println("*** Test: toonOverzicht");
    wachtrij.toonOverzicht();
    System.out.println("*** Test: toonAantallen");
    wachtrij.toonAantallen();

  }
}
