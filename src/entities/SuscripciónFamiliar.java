package entities;

public class SuscripciónFamiliar extends Suscripción{

    private int PinAccesoFamiliar;

    public SuscripciónFamiliar(int idUsuario,int diasVigencia,int codSuscripción,int PinAccesoFamiliar){
        super(idUsuario,diasVigencia,codSuscripción);
        this.PinAccesoFamiliar=PinAccesoFamiliar;
    }
}
