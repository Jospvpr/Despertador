package despertador;

public class DespertadorClass {

 
    private String color;
    private int hora;
    private int minutos;
    private boolean sonando;
    private String estado; 

    
    public DespertadorClass(String color, int hora, int minutos, boolean sonando, String estado) {
        this.color = color;
        this.hora = hora;
        this.minutos = minutos;
        this.sonando = sonando;
        this.estado = estado;
    }

   
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public boolean isSonando() {
        return sonando;
    }

    public void setSonando(boolean sonando) {
        this.sonando = sonando;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // 🔹 Métodos (5 diferentes)
    public void sonar() {
        sonando = true;
        System.out.println("¡El despertador está sonando!");
    }

    public void detener() {
        sonando = false;
        System.out.println("El despertador se detuvo.");
    }

    public void mostrarHora() {
        System.out.println("Hora actual: " + hora + ":" + minutos);
    }

    public void cambiarHora(int nuevaHora, int nuevosMinutos) {
        this.hora = nuevaHora;
        this.minutos = nuevosMinutos;
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Estado cambiado a: " + estado);
    }

}
