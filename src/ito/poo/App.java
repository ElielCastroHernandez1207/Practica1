package ito.poo;

public class App {
    static Mascota mascota;

    static void run(){
        mascota=new Mascota("satur", 2, "perro","chihuaha");
        System.out.println(mascota);
        mascota.CumpleAños();
        System.out.println("Despues de cumplir años:"+mascota);
    }

    public static void main(String[] args) {run();}
}

