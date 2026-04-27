package entities;

import enums.TipoSuscripcion;

public class Suscripción {

    private int idUsuario;
    private int diasVigencia;
    private int codSuscripción;
    private TipoSuscripcion tipo;

    private int contador = 0;

    public Suscripción() {
    }

    public Suscripción(int idUsuario, int diasVigencia, int codSuscripción) {
        this.idUsuario = idUsuario;
        this.diasVigencia = diasVigencia;
        this.codSuscripción = contador++;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getDiasVigencia() {
        return diasVigencia;
    }

    public void setDiasVigencia(int diasVigencia) {
        this.diasVigencia = diasVigencia;
    }

    public int getCodSuscripción() {
        return codSuscripción;
    }

    public void setCodSuscripción(int codSuscripción) {
        this.codSuscripción = codSuscripción;
    }

    public TipoSuscripcion getTipo() {
        return tipo;
    }

    public void setTipo(TipoSuscripcion tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Suscripción{" +
                "idUsuario=" + idUsuario +
                ", diasVigencia=" + diasVigencia +
                ", codSuscripción=" + codSuscripción +
                '}';
    }
}
