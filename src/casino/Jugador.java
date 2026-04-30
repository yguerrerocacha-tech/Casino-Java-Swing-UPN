package casino;

public class Jugador {
    private String nombre;
    private int monedas;

    public Jugador(String nombre, int monedas) {
        this.nombre = nombre;
        this.monedas = monedas;
    }

    public String getNombre() { return nombre; }
    public int getMonedas()   { return monedas; }

    public void ganar(int cantidad)  { monedas += cantidad; }
    public void perder(int cantidad) { monedas -= cantidad; }

    public boolean tieneSuficiente(int apuesta) {
        return monedas >= apuesta;
    }
}