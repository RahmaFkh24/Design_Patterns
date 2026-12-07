public class Lait extends DecorateurBoisson {
public Lait(Boisson b) { super(b); }
public String description() { return boisson.description() + ", lait"; }
public double cout() { return boisson.cout() + 0.30; }
}