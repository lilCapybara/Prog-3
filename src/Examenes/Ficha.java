package Examenes;

public class Ficha {

    private int contiguaCara1;
    private int contiguaCara2;
    private int cara1;
    private int cara2;

    public Ficha(int contiguaCara1, int contiguaCara2, int cara1, int cara2) {
        this.contiguaCara1 = contiguaCara1;
        this.contiguaCara2 = contiguaCara2;
        this.cara1 = cara1;
        this.cara2 = cara2;
    }

    public int getContiguaCara1() {
        return contiguaCara1;
    }

    public void setContiguaCara1(int contiguaCara1) {
        this.contiguaCara1 = contiguaCara1;
    }

    public int getContiguaCara2() {
        return contiguaCara2;
    }

    public void setContiguaCara2(int contiguaCara2) {
        this.contiguaCara2 = contiguaCara2;
    }

    public int getCara1() {
        return cara1;
    }

    public void setCara1(int cara1) {
        this.cara1 = cara1;
    }

    public int getCara2() {
        return cara2;
    }

    public void setCara2(int cara2) {
        this.cara2 = cara2;
    }
}
