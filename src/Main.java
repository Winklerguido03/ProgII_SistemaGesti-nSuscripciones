import entities.Suscripción;
import entities.SuscripciónEstándar;
import entities.SuscripciónFamiliar;
import entities.SuscripciónPremium;
import exceptions.PinInvalidoException;

public class Main{

   public static void main(String[] args) {

       GestorSuscripciones gestor =new GestorSuscripciones();

       try{

           SuscripciónEstándar sE=new SuscripciónEstándar(1,50);
           SuscripciónPremium sP=new SuscripciónPremium(2,30);
           SuscripciónFamiliar sF=new SuscripciónFamiliar(1,40,1122);

           //Esto lanza excepción
           SuscripciónFamiliar sF2=new SuscripciónFamiliar(3,22,12345);

           gestor.RegistrarNuevaSuscripcion(sE);
           gestor.RegistrarNuevaSuscripcion(sP);
           gestor.RegistrarNuevaSuscripcion(sF);
           gestor.RegistrarNuevaSuscripcion(sF2);

       } catch (PinInvalidoException e) {
           System.out.println("Error: " + e.getMessage());
       }

       //visualizar todas las suscripciones
       gestor.VisualizarSuscripciones();

       //buscar
       Suscripción s = gestor.FiltrarSuscripciones(2);
       if (s != null) {
           System.out.println("Encontrada: " + s);
       }

    }
}


