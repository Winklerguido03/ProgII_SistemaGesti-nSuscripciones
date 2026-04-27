package entities;

import exceptions.PinInvalidoException;

public class SuscripciónFamiliar extends Suscripción{

    private int PinAccesoFamiliar;

    public SuscripciónFamiliar(int idUsuario,int diasVigencia,int codSuscripción,int PinAccesoFamiliar){
        super(idUsuario,diasVigencia,codSuscripción);
        validarPin(PinAccesoFamiliar);
        this.PinAccesoFamiliar=PinAccesoFamiliar;
    }

    public void validarPin(int pin) throws PinInvalidoException {
        if (pin <1000 || pin >9999){
            throw new PinInvalidoException("El pin debe tener 4 cifras");
        }
    }
}
