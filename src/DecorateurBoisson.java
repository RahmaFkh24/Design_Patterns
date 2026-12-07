public abstract class DecorateurBoisson implements Boisson {
protected final Boisson boisson; // l'objet enveloppé
protected DecorateurBoisson(Boisson boisson) { this.boisson = boisson; }
}