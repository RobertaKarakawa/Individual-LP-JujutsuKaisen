package br.com.jujutsuacademy.model;

public enum TecnicaAmaldicoada {
    PUNHO_DIVERGENTE("Punho Divergente", "Impacto físico seguido por energia amaldiçoada.", 25),
    DEZ_SOMBRAS("Dez Sombras", "Técnica de invocação e controle de shikigamis.", 35),
    ILIMITADO("Ilimitado", "Manipulação do espaço através da energia amaldiçoada.", 50),
    MANIPULACAO_DE_SANGUE("Manipulação de Sangue", "Controle e manipulação do próprio sangue.", 32),
    CONSTRUCAO("Construção", "Criação de objetos a partir de energia amaldiçoada.", 28),
    RESTRICAO_CELESTIAL("Restrição Celestial", "Capacidade física extraordinária em troca da ausência de energia amaldiçoada.", 45),
    BOOGIE_WOOGIE("Boogie Woogie", "Troca a posição de alvos ao bater palmas, desde que possuam energia amaldiçoada.", 38),
    COPIAR("Copiar", "Permite reproduzir técnicas amaldiçoadas de outros feiticeiros.", 48),
    MANIPULACAO_DE_ESPIRITOS_AMALDICOADOS("Manipulação de Espíritos Amaldiçoados", "Permite controlar espíritos amaldiçoados absorvidos.", 46),
    TRANSFIGURACAO_OCIOSA("Transfiguração Ociosa", "Altera a forma da alma e, consequentemente, do corpo.", 49),
    TECNICA_DA_PROPORCAO("Técnica da Proporção", "Cria um ponto fraco ao dividir o alvo na proporção de sete para três.", 34),
    FALA_AMALDICOADA("Fala Amaldiçoada", "Utiliza comandos verbais reforçados por energia amaldiçoada.", 40),
    TRANSPLANTE_DE_CEREBRO("Transplante de Cérebro", "Permite transferir o cérebro para assumir outro corpo e suas possibilidades.", 47);
    private final String nome;
    private final String descricao;
    private final Integer poder;
    TecnicaAmaldicoada(String nome, String descricao, Integer poder) {
        this.nome = nome; this.descricao = descricao; this.poder = poder;
    }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public Integer getPoder() { return poder; }
    public String toString() { return nome; }
}
