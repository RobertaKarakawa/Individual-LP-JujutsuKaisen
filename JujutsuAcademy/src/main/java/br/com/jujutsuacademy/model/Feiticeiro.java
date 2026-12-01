package br.com.jujutsuacademy.model;

import br.com.jujutsuacademy.exceptions.DadosInvalidosException;
import br.com.jujutsuacademy.exceptions.EnergiaAmaldicoadaInvalidaException;

public abstract class Feiticeiro {
    public abstract Double calcularPoder();
    private Integer id;
    private String nome;
    private Integer idade;
    private String grau;
    private Double energiaAmaldicoada;
    private TecnicaAmaldicoada tecnica;

    public Feiticeiro(Integer id, String nome, Integer idade, String grau,
                      Double energiaAmaldicoada, TecnicaAmaldicoada tecnica) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.grau = grau;
        this.tecnica = tecnica;

        validarDados();

        if (tecnica.getNome().equalsIgnoreCase("Restrição Celestial")) {
            this.energiaAmaldicoada = 0.0;
        } else {
            this.energiaAmaldicoada = energiaAmaldicoada;
            validarEnergia();
        }
    }

    private void validarDados() {
        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("Informe o nome do feiticeiro.");
        }
        if (idade == null || idade < 1) {
            throw new DadosInvalidosException("A idade deve ser de pelo menos 1 ano.");
        }
        if (grau == null || (!grau.equalsIgnoreCase("Comum") && !grau.equalsIgnoreCase("Especial"))) {
            throw new DadosInvalidosException("O grau do feiticeiro deve ser Comum ou Especial.");
        }
        if (tecnica == null || tecnica.getNome() == null) {
            throw new DadosInvalidosException("Não foi possível sortear uma técnica amaldiçoada válida.");
        }
    }

    public void validarEnergia() {
        if (energiaAmaldicoada == null) {
            throw new EnergiaAmaldicoadaInvalidaException("Informe a quantidade de energia amaldiçoada.");
        }
        if (energiaAmaldicoada.isNaN() || energiaAmaldicoada.isInfinite()) {
            throw new EnergiaAmaldicoadaInvalidaException("A energia amaldiçoada deve ser um número válido.");
        }
        if (energiaAmaldicoada < 0) {
            throw new EnergiaAmaldicoadaInvalidaException("A energia amaldiçoada não pode ser negativa.");
        }
        if (energiaAmaldicoada > 100) {
            throw new EnergiaAmaldicoadaInvalidaException("O poder máximo permitido é 100. Informe um valor entre 0 e 100.");
        }

        if (tecnica == TecnicaAmaldicoada.RESTRICAO_CELESTIAL && energiaAmaldicoada != 0.0) {
            throw new EnergiaAmaldicoadaInvalidaException("Restrição Celestial exige energia zero.");
        }
        if (tecnica != TecnicaAmaldicoada.RESTRICAO_CELESTIAL && energiaAmaldicoada == 0.0) {
            throw new EnergiaAmaldicoadaInvalidaException("Somente Restrição Celestial permite energia zero.");
        }
        Boolean ilimitado = tecnica.getNome().equalsIgnoreCase("Ilimitado");
        Double limite;

        if (idade <= 10) {
            limite = ilimitado ? 40.0 : 25.0;
        } else if (idade <= 15) {
            limite = ilimitado ? 85.0 : 70.0;
        } else {
            limite = ilimitado ? 100.0 : 85.0;
        }

        if (energiaAmaldicoada > limite) {
            String motivo = "Para " + idade + " anos, o limite de energia é " + limite.intValue();
            if (!ilimitado) {
                motivo += ". Somente a técnica Ilimitado permite ultrapassar o limite normal da idade.";
            } else {
                motivo += " mesmo com a técnica Ilimitado.";
            }
            throw new EnergiaAmaldicoadaInvalidaException(motivo);
        }
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public Integer getIdade() { return idade; }
    public String getGrau() { return grau; }
    public Double getEnergiaAmaldicoada() { return energiaAmaldicoada; }
    public TecnicaAmaldicoada getTecnica() { return tecnica; }

    @Override
    public String toString() {
        return nome + " (" + grau + ")";
    }
}
