package service;
import model.Reserva;
import java.util.ArrayList;
public class SistemaReservas {
    //agregar una reserva
    //eliminar una reserva
    //listar reservas
    //contar reservas
    private ArrayList<Reserva> ListaReservas = new ArrayList();

    public void agregarReserva(Reserva reser){
        ListaReservas.add(reser);
    }
    public void eliminarReserva(int id){
        try{
        boolean existe=false;
        for(Reserva i:ListaReservas) {
            if (i.getId() == id) {
                ListaReservas.remove(i);
                existe = true;
                break;
            }
        }
        if(!existe){
            throw new Exception("La reserva con ID " + id + " no existe.");
        }

    } catch (Exception e) {
        System.out.println("Error al eliminar: " + e.getMessage());
    }



    }
    public void listarReservas(){

        if(ListaReservas.isEmpty()){
            System.out.println("No hay reservas activas");
        } else {
            for(Reserva reser : ListaReservas){
                    reser.mostrarInfo();
            }
        }
    }
    public int contarReservas(){
        return ListaReservas.size();
    }

}
