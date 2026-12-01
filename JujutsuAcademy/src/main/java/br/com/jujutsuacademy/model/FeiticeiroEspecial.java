package br.com.jujutsuacademy.model;

public class FeiticeiroEspecial extends Feiticeiro {
    public FeiticeiroEspecial(Integer id, String nome, Integer idade, Double energia,
                              TecnicaAmaldicoada tecnica) {
        super(id, nome, idade, "Especial", energia, tecnica);
    }

    @Override
    public Double calcularPoder() {
        return getEnergiaAmaldicoada() * 0.5 + getTecnica().getPoder() * 0.5 + 20.0;
    }
}
