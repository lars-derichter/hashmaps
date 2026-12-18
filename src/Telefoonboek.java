import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Telefoonboek {
  private HashMap<String, String> contacts = new HashMap<>();

  public Telefoonboek() {
    contacts.put("Jan", "123");
    contacts.put("Jozef", "456");
    contacts.put("Jos", "789");
  }

  public int telContacten() {
    return contacts.size();
  }

  public String zoekTelefoonNummer(String naam) {

//    // Manier 1: check op waarde null
//    if(contacts.get(naam)!=null){
//      return contacts.get(naam);
//    }
//    else {
//      return "unknown";
//    }

//    // Manier 2: eerst checken of key bestaat:
//    if (contacts.containsKey(naam)) {
//      return contacts.get(naam);
//    }
//    else {
//      return "unknown";
//    }

    // Manier 3: default
    return contacts.getOrDefault(naam, "unknown"); // returnt waarde voor naam als die
    // bestaat en anders de default
  }

  public void voegToe(String naam, String telefoonnummer) {
    contacts.put(naam, telefoonnummer);
  }

  public boolean isGevonden(String naam) {
    return contacts.containsKey(naam);
  }

  public void alleNamen() {
    for (String naam : contacts.keySet()) {
      System.out.println(naam);
    }
  }

  public void alleNummers() {
    for (String nummer : contacts.values()) {
      System.out.println(nummer);
    }
  }

  public void toonContacts() {
    for (String naam : contacts.keySet()) {
      System.out.println(naam + ": " + contacts.get(naam) );
    }
  }

  public void verwijderDubbeleNummers() {
    ArrayList<String> gezien = new ArrayList<>();
    Iterator it = contacts.entrySet().iterator();
    while (it.hasNext()) {
      Map.Entry pair = (Map.Entry)it.next();
      String nummer = (String) pair.getValue();
      if (gezien.contains(nummer)) {
        it.remove();
      }
      else {
        gezien.add(nummer);
      }
    }
  }

  @Override
  public String toString() {
    return "Telefoonboek{" +
      "contacts=" + contacts +
      '}';
  }
}
