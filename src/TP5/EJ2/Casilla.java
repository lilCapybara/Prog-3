package TP5.EJ2;

public class Casilla {
    private int filaCasilla;
    private int columnasCasilla;
    private int valorCasilla;
    private boolean norte;
    private boolean sur;
    private boolean este;
    private boolean oeste;
    private boolean visitada;

    public Casilla(int filaCasilla, int columnasCasilla, int valorCasilla, boolean norte, boolean sur, boolean este, boolean oeste, boolean visitada) {
        this.filaCasilla = filaCasilla;
        this.columnasCasilla = columnasCasilla;
        this.valorCasilla = valorCasilla;
        this.norte = norte;
        this.sur = sur;
        this.este = este;
        this.oeste = oeste;
        this.visitada = visitada;
    }

    public int getFilaCasilla() {
        return filaCasilla;
    }

    public void setFilaCasilla(int filaCasilla) {
        this.filaCasilla = filaCasilla;
    }

    public int getColumnasCasilla() {
        return columnasCasilla;
    }

    public void setColumnasCasilla(int columnasCasilla) {
        this.columnasCasilla = columnasCasilla;
    }

    public int getValorCasilla() {
        return valorCasilla;
    }

    public void setValorCasilla(int valorCasilla) {
        this.valorCasilla = valorCasilla;
    }

    public boolean isNorte() {
        return norte;
    }

    public void setNorte(boolean norte) {
        this.norte = norte;
    }

    public boolean isSur() {
        return sur;
    }

    public void setSur(boolean sur) {
        this.sur = sur;
    }

    public boolean isEste() {
        return este;
    }

    public void setEste(boolean este) {
        this.este = este;
    }

    public boolean isOeste() {
        return oeste;
    }

    public void setOeste(boolean oeste) {
        this.oeste = oeste;
    }

    public boolean isVisitada() {
        return visitada;
    }

    public void setVisitada(boolean visitada) {
        this.visitada = visitada;
    }
}
