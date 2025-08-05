package Examenes;

public class Prenda {
    private int peso;
    private String color;

    public Prenda(int peso, String color) {
        this.peso = peso;
        this.color = color;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
