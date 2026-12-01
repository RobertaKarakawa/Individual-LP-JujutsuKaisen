package br.com.jujutsuacademy.model;

public class FeiticeiroComum extends Feiticeiro {
    public FeiticeiroComum(Integer id, String nome, Integer idade, Double energia,
                           TecnicaAmaldicoada tecnica) {
        super(id, nome, idade, "Comum", energia, tecnica);
    }

    @Override
    public Double calcularPoder() {
        return getEnergiaAmaldicoada() * 0.6 + getTecnica().getPoder() * 0.4;
    }
}
