
package despertador;


public class Despertador {

  
    public static void main(String[] args) {
        DespertadorClass d1 = new DespertadorClass("Rojo", 6, 30, false, "Feliz");

        d1.mostrarHora();
        d1.sonar();
        d1.detener();
        d1.cambiarHora(7, 0);
        d1.cambiarEstado("Activo");
    }
    
}
