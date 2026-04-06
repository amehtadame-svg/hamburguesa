package com.sena;

public class Hamburguesa {

    private String nombreCliente;
    private String tipoPan;
    private String tipoCarne;
    private int cantidadCarne;
    private boolean tieneQueso;
    private boolean tieneTocineta;
    private String Tamaño;
    double Precio;

    public Hamburguesa(String nombreCliente, String tipoPan, String tipoCarne, int cantidadCarne, boolean tieneQueso,
        boolean tieneTocineta, String Tamaño, double Precio){

            setnombreCLiente(nombreCliente);
            settipoPan(tipoPan);
            settipoCarne(tipoCarne);
            setcantidadCarne(cantidadCarne);
            settieneQueso(tieneQueso);
            settieneTocineta(tieneTocineta);
            setTamaño(Tamaño);
            setPrecio(Precio);

        }

    public String getnombreCliente(){
        return nombreCliente;
    }

    public String gettipoPan(){
        return tipoPan;
    }

    public String gettipoCarne(){
        return tipoCarne;
    }

    public int getcantidadCarne(){
        return cantidadCarne;
    }

    public boolean gettieneQueso(){
        return tieneQueso;
    }

    public boolean gettieneTocineta(){
        return tieneTocineta;
    }

    public String getTamaño(){
        return Tamaño;
    }

    public double getPrecio(){
        return Precio;
    }

    public void setnombreCLiente(String nombreCliente){
        if(nombreCliente == null || nombreCliente.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacio");
        }
        this.nombreCliente = nombreCliente;
    }

    public void settipoPan(String tipoPan){
        if(tipoPan == null || tipoPan.trim().isEmpty()){
            throw new IllegalArgumentException("El tipo de pan no puede estar vacio");
        }
        this.tipoPan = tipoPan;
    }

    public void settipoCarne(String tipoCarne){
        if(tipoCarne == null || tipoCarne.trim().isEmpty()){
            throw new IllegalArgumentException("El tipo de carne no puede estar vacio");
        }
        this.tipoCarne = tipoCarne;
    }

    public void setcantidadCarne(int cantidadCarne){
        if(cantidadCarne <= 0){
            throw new IllegalArgumentException("La cantidad de carne debe ser mayor que 0");
        }
        this.cantidadCarne = cantidadCarne;
    }

    public void settieneQueso(boolean tieneQueso){
        this.tieneQueso = tieneQueso;
    }

    public void settieneTocineta(boolean tieneTocineta){
        this.tieneTocineta = tieneTocineta;
    }

    public void setTamaño(String Tamaño){
        if(Tamaño == null || Tamaño.trim().isEmpty()){
            throw new IllegalArgumentException("El tamaño no puede estar vacio");
        }

        String tamañoPersonalizado = Tamaño.trim().toLowerCase();
        if(tamañoPersonalizado.equals("Pequeña") && tamañoPersonalizado.equals("Mediana") && tamañoPersonalizado.equals("Grande")){
            throw new IllegalArgumentException("El tamaño debe ser: Pequeño, Mediano, Grande");
        }

        this.Tamaño = Tamaño;
    }

    public void setPrecio(double Precio){
        if(Precio <= 0){
            throw new IllegalArgumentException("El precio tiene que ser mayor a 0");
        }
        this.Precio = Precio;
    }

    public void mostrarInformacion(){
        System.out.println("\n---------------------------------------------");
        System.out.println("Pedido para: " + nombreCliente);
        System.out.println("Tipo de Pan: " + tipoPan);
        System.out.println("Tipo de Carne: " + tipoCarne);
        System.out.println("Cantidad de Carnes: " + cantidadCarne);
        System.out.println("Tiene Queso?: " + (tieneQueso? "Si" : "No"));
        System.out.println("Tiene Tocineta?: " + (tieneTocineta? "Si" : "No"));
        System.out.println("Tamaño: " + Tamaño);
        System.out.println("Precio: " + Precio);
        System.out.println("---------------------------------------------");

    }
}