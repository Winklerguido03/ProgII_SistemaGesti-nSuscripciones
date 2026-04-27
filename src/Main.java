import entities.Suscripción;
import entities.SuscripciónEstándar;
import entities.SuscripciónFamiliar;
import entities.SuscripciónPremium;

public class Main{

   public static void main(String[] args) {

       GestorSuscripciones gestor =new GestorSuscripciones();

       SuscripciónEstándar sE=new SuscripciónEstándar(1,50,);
       SuscripciónFamiliar sF=new SuscripciónFamiliar(1,40,);
       SuscripciónPremium sP=new SuscripciónPremium(2,30)

       gestor.RegistrarNuevaSuscripcion(sE);
       gestor.VisualizarSuscripciones();
       gestor.FiltrarSuscripciones();
    }
}


