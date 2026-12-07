public class Caramel extends DecorateurBoisson {
public Caramel(Boisson b) { super(b); }
public String description() { return boisson.description() + ", caramel"; }
public double cout() { return boisson.cout() + 0.50; }
}