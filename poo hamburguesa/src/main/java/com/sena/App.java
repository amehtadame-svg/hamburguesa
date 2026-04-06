package com.sena;

public class App { 
    public static void main(String[] args) {

        Hamburguesa hamburguesa1 = new Hamburguesa("Ana", "Integral", "Res", 2, true, true, "Mediano", 29000);
        Hamburguesa hamburguesa2 = new Hamburguesa("Carlos", "Normal", "Pollo", 1, true, false, "Pequeño", 15000);

        hamburguesa1.mostrarInformacion();
        hamburguesa2.mostrarInformacion();
        
    }
}