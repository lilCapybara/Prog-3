package TP7;

public class ThreadHereda extends Thread {

    public ThreadHereda(String name) {
        super(name);
    }
    public void run() {
        for(int i=0; i<10; i++){
            System.out.println(i + " " + getName());
            System.out.println("Termina thread " + getName());
        }
    }

    public static void main(String[] args) {
        //El metodo start() inicia el thread, lo que provoca que el metodo run() se ejecute automaticamente
        new ThreadHereda("Thread1").start();
        new ThreadHereda("Thread2").start();
        new ThreadHereda("CARLOS").start();
        System.out.println("Termina thread main");
        new ThreadHereda("CARLOS").start();
        //El orden en que se muestran los resultados puede variar, ya que el sistema elige en que orden ejecutar los threads
    }

    //En el resultado, siempre aparecera "Termina thread main" al inicio ya que ,al ejecutar un thread, el sistema no espera a que este termine para ejecutar la siguiente
    //linea de codigo del main, sino que sigue su camino
}
