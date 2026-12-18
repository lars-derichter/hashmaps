import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Woorden {
  private HashMap<String, Integer> woordenTel = new HashMap<>();
  private String zin;

  public Woorden() {
    this.zin = JOptionPane.showInputDialog("Geef een zin");
  }

  public void telWoorden() {
    for (String woord : zin.split(" ")) {
      if (woordenTel.containsKey(woord)) {
        woordenTel.put(woord, woordenTel.get(woord) + 1);
      }
      else {
        woordenTel.put(woord, 1);
      }
    }
  }

  public void toonOverzicht() {
    for (String woord : woordenTel.keySet()) {
      System.out.println(woord + ": " + woordenTel.get(woord));
    }
  }

  public void verwijderEnToonMeestVoorkomende() {
    int grootsteAantal = 0;
    for (int aantal : woordenTel.values()) {
      if (aantal > grootsteAantal) {
        grootsteAantal = aantal;
      }
    }
    ArrayList<String> meestVoorkomende = new ArrayList<>();
    Iterator it = woordenTel.entrySet().iterator();
    while (it.hasNext()) {
      Map.Entry pair = (Map.Entry) it.next();
      if ((int) pair.getValue() == grootsteAantal) {
        meestVoorkomende.add((String) pair.getKey());
        System.out.println(pair.getKey());
        it.remove();
      }
    }
  }

  @Override
  public String toString() {
    return "Woorden{" +
      "woordenTel=" + woordenTel +
      ", zin='" + zin + '\'' +
      '}';
  }
}
