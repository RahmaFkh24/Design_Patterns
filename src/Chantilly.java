public class Chantilly extends DecorateurBoisson {
public Chantilly(Boisson b) { super(b); }
public String description() { return boisson.description() + ", chantilly"; }
public double cout() { return boisson.cout() + 0.40; }
}