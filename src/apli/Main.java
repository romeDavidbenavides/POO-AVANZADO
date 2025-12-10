package apli;
import model.Reserva;
import service.SistemaReservas;
public class Main {
    public static void main(String[] args) {
        SistemaReservas sistema = new SistemaReservas();
        Reserva r1= new Reserva(1085,"david","2025",2);
        Reserva r2= new Reserva(1020,"esteban","2019",2);


        sistema.agregarReserva(r1);
        sistema.agregarReserva(r2);

        r1.setCliente("David Benavides");

        System.out.println("LISTA DE RESERVAS:");
        sistema.listarReservas();
        System.out.println("Total de reservas: "+ sistema.contarReservas());
        sistema.eliminarReserva(1020);
        System.out.println("Total de reservas: "+ sistema.contarReservas());

    }
}
