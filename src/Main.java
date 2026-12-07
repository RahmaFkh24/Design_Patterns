import java.util.Locale;

public class Main {
    static void ticket(Boisson b) {
        String prix = String.format(Locale.FRANCE, "%.2f EUR", b.cout());
        System.out.println(b.description() + " => " + prix);
    }

    public static void main(String[] args) {
        ticket(new Espresso());
        ticket(new Chantilly(new Caramel(new Lait(new Espresso()))));
        ticket(new Caramel(new Caramel(new The()))); // double caramel !
    }
}