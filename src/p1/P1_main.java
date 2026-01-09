package p1;

public class P1_main {
public static void main(String[] args) {
    Betrag Betrag = new Betrag (0,0);

    System.out.println(Betrag.getEuro());
    System.out.println(Betrag.getCent());

    Betrag.setCent(0);

    System.out.println(Betrag.getEuro());
    System.out.println(Betrag.getCent());

    Betrag a = new Betrag(14,16);
    Betrag b = new Betrag(23,23);

    Betrag c = summe(a, b);
    System.out.println(c.getEuro());
    System.out.println(c.getCent());
    }

public static Betrag summe (Betrag a, Betrag b) {
    int euro = a.getEuro() + b.getEuro();
    int cent = a.getCent() + b.getCent();

    return new Betrag(euro, cent);
    }



}

