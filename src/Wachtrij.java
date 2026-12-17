import java.util.HashMap;

public class Wachtrij {
  private HashMap<String, Status> rij =  new HashMap();

  public void voegToe(String naam){
    // Nieuwe persoon start steeds als WACHTEND
    rij.put(naam, Status.WACHTEND);
    // let op als de key al bestaat, word geen nieuw paar aangemaakt
  }

  public void bediend(String naam){
    rij.put(naam, Status.BEDIEND);
  }

  public void toonOverzicht() {
    System.out.println("Wachtend:");
    for (String naam : rij.keySet()) {
      if (rij.get(naam) == Status.WACHTEND) {
        System.out.println(naam);
      }
    }
    System.out.println("Bediend:");
    for (String naam : rij.keySet()) {
      if (rij.get(naam) == Status.BEDIEND) {
        System.out.println(naam);
      }
    }
  }

  public void toonAantallen() {
    int wachtend = 0;
    int bediend = 0;

    for (Status status : rij.values()) {
      if (status == Status.WACHTEND) {
        wachtend++;
      }
      else { // als we geen enum zouden gebruiken, was else if veiliger
             // nu zijn er 100% zeker maar 2 opties voor status
        bediend++;
      }
      System.out.println("wachtend: " +wachtend + " bediend:" + bediend);
    }
  }

  @Override
  public String toString() {
    return "Wachtrij{" +
      "rij=" + rij +
      '}';
  }
}
