package Examenes;

public class Persona {
    private int id;
    private int fuerza;

    public Persona(int id, int fuerza) {
        this.id = id;
        this.fuerza = fuerza;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }
}
