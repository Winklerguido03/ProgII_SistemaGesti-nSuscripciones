import entities.Suscripción;

import java.util.ArrayList;
import java.util.List;

public class GestorSuscripciones {

    List<Suscripción> listaSuscripciones=new ArrayList<>();

    public GestorSuscripciones(){}

    public void RegistrarNuevaSuscripcion(Suscripción suscripción){
        listaSuscripciones.add(suscripción);
    }

    public void VisualizarSuscripciones(){
        for (Suscripción suscripción:listaSuscripciones){
            System.out.println(listaSuscripciones.toString());
        }
    }

    public void FiltrarSuscripciones(){

    }

}
