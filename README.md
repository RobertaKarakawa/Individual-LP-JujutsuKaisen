# Jujutsu Academy — Jogo do Abate

# Desenvolvido por **Roberta Arissa Karakawa**

## Orientações gerais 🚨

1. O projeto foi desenvolvido em **Java 17**, com interface gráfica **Swing** e banco de dados **MySQL**.
2. Abra o projeto pelo arquivo `pom.xml` para que o Maven carregue a dependência do MySQL.
3. Execute o script SQL antes de iniciar a aplicação.
4. Configure as variáveis de ambiente de conexão com o banco de dados.
5. A técnica amaldiçoada é sorteada pelo sistema. O jogador não pode escolhê-la.
6. Situações inválidas são informadas ao jogador por mensagens na própria interface.
7. Os cálculos de poder são regras simplificadas criadas para esta atividade, não valores oficiais do universo de Jujutsu Kaisen.

## Diagrama de classes

![Diagrama de classes](docs/diagrama-classes.png)

---

## 1. Sobre o projeto 📖

O **Jujutsu Academy** é uma aplicação inspirada no Jogo do Abate de *Jujutsu Kaisen*. Após Kenjaku ativar o ritual, pessoas despertam técnicas amaldiçoadas e são obrigadas a participar de um jogo mortal.

O jogador cria um participante, recebe uma técnica sorteada, informa as características do feiticeiro e escolhe um adversário. Ao final, o sistema compara os poderes e informa se o personagem sobreviveu ou foi derrotado.

## 3. Preparação do banco de dados 🗄️

### 3.1. Criar o banco e as tabelas

1. Abra o MySQL Workbench e conecte-se ao servidor local.
2. Abra o arquivo `database/jujutsu_academy.sql`.
3. Execute todo o script.
4. Atualize a área **Schemas** e confirme que o banco `jujutsu_academy` foi criado.

O script cria três tabelas:

| Tabela | Responsabilidade |
|---|---|
| `jogador` | Armazena o nome de quem está jogando. |
| `tecnica_amaldicoada` | Guarda as técnicas disponíveis, suas descrições e seus valores de poder. |
| `feiticeiro` | Armazena os feiticeiros criados pelos jogadores e os adversários cadastrados para o confronto. |

A tabela `feiticeiro` possui uma chave estrangeira para `tecnica_amaldicoada` e outra para `jogador`. O campo `adversario` diferencia os personagens disponíveis para enfrentar daqueles criados pelos jogadores.

### 3.2. Dados iniciais

O script cadastra as 13 técnicas correspondentes às constantes do enum. Também insere personagens que serão utilizados como adversários, como Megumi Fushiguro, Satoru Gojo, Maki Zenin e Choso.

Os `INSERT` dos adversários verificam se o personagem já existe antes de inserir, evitando duplicações quando o script é executado novamente.

## 4. Configuração da conexão com o MySQL 🔌

A classe responsável por abrir a conexão é `dao/Conexao.java`. Ela lê três variáveis de ambiente:

| Variável | Exemplo |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/jujutsu_academy?useSSL=false&serverTimezone=UTC` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | senha definida no MySQL |

## 5. Organização das classes Java ☕

### 5.1. Pacote `model` e pacote `exceptions`

#### Exceptions (pacote `br.com.jujutsuacademy.exceptions`)

Crie as exceções abaixo. Todas devem ser **unchecked**, ou seja, devem estender `RuntimeException`.

| Exception | Tipo |
|---|---|
| `DadosInvalidosException` | Unchecked (`extends RuntimeException`) |
| `EnergiaAmaldicoadaInvalidaException` | Unchecked (`extends RuntimeException`) |
| `ErroBancoDadosException` | Unchecked (`extends RuntimeException`) |

Cada classe de exceção deve possuir um construtor que receba uma mensagem (`String mensagem`) e encaminhe essa mensagem para o construtor da classe mãe utilizando `super(mensagem)`.

**`DadosInvalidosException`**
- Deve ser lançada quando os dados obrigatórios ou informações básicas do feiticeiro forem inválidos.

**`EnergiaAmaldicoadaInvalidaException`**
- Deve ser lançada quando a energia amaldiçoada informada não respeitar as regras de valor máximo, mínimo ou faixa etária.

**`ErroBancoDadosException`**
- Deve ser lançada quando ocorrer um problema ao consultar ou gravar informações no banco de dados, ou quando o nome de uma técnica do banco não corresponder ao enum.

---

#### Classe abstrata `Feiticeiro`

É a classe mãe dos feiticeiros Comum e Especial.

**Atributos**
- `Integer id`
- `String nome`
- `Integer idade`
- `String grau`
- `Double energiaAmaldicoada`
- `TecnicaAmaldicoada tecnica`

**Getters e Setters**
- Deve possuir getters para todos os atributos.
- Deve possuir apenas um setter: `setId(Integer id)`, utilizado para guardar o identificador gerado pelo banco de dados depois que o feiticeiro for cadastrado.
- Não deve possuir setters para nome, idade, grau, energia amaldiçoada ou técnica.

**Construtor**
- `Feiticeiro(Integer id, String nome, Integer idade, String grau, Double energiaAmaldicoada, TecnicaAmaldicoada tecnica)`
  - Deve iniciar todos os atributos recebidos.
  - Deve chamar `validarDados()` para verificar os dados básicos.
  - Caso a técnica seja `Restrição Celestial`, deve definir `energiaAmaldicoada` como `0.0`, independentemente do valor recebido.
  - Caso a técnica não seja `Restrição Celestial`, deve armazenar a energia recebida e chamar `validarEnergia()`.

### Métodos

**`calcularPoder()`**
- Método público e abstrato, sem argumentos, retorna `Double`. As classes filhas devem implementá-lo.

**`validarDados()`**
- Método privado, sem argumentos e sem retorno (`void`).
- Deve validar os dados básicos do feiticeiro, seguindo esta ordem:
  1. Caso `nome` seja `null` ou esteja vazio após remover espaços com `trim()`, lançar `DadosInvalidosException` com a mensagem `Informe o nome do feiticeiro.`.
  2. Caso `idade` seja `null` ou menor que `1`, lançar `DadosInvalidosException` informando que a idade deve ser de pelo menos 1 ano.
  3. Caso `grau` seja `null` ou diferente de `Comum` e `Especial` (ignorando maiúsculas e minúsculas), lançar `DadosInvalidosException`.
  4. Caso `tecnica` seja `null` ou o nome da técnica seja `null`, lançar `DadosInvalidosException` informando que não foi possível obter uma técnica válida.
- Se todas as verificações forem aprovadas, o método não deve lançar exceção.

**`validarEnergia()`**
- Método público, sem argumentos e sem retorno (`void`).
- Deve validar a energia amaldiçoada do feiticeiro, seguindo esta ordem:
  1. Caso `energiaAmaldicoada` seja `null`, lançar `EnergiaAmaldicoadaInvalidaException` solicitando o preenchimento da energia.
  2. Caso o valor seja `NaN` ou infinito, lançar `EnergiaAmaldicoadaInvalidaException`, pois a energia precisa ser um número válido.
  3. Caso a energia seja menor que `0`, lançar `EnergiaAmaldicoadaInvalidaException`, pois não são permitidos valores negativos.
  4. Caso a energia seja maior que `100`, lançar `EnergiaAmaldicoadaInvalidaException`. O poder nunca pode ultrapassar `100`, independentemente da idade ou técnica.
  5. Caso a técnica seja Restrição Celestial e a energia seja diferente de zero, ou caso outra técnica tenha energia zero, lançar `EnergiaAmaldicoadaInvalidaException`.
  6. Verificar se a técnica do feiticeiro é `Ilimitado`.
  7. Definir o limite de energia conforme a idade e a técnica:

| Idade | Limite sem Ilimitado | Limite com Ilimitado |
|---|---:|---:|
| 1 a 10 anos | 25 | 40 |
| 11 a 15 anos | 70 | 85 |
| 16 anos ou mais | 85 | 100 |

  8. Caso a energia informada seja maior que o limite definido para a idade, lançar `EnergiaAmaldicoadaInvalidaException` informando a idade, o limite permitido e, quando aplicável, que somente a técnica `Ilimitado` permite ultrapassar o limite normal.
- A técnica `Restrição Celestial` não utiliza esta validação para aceitar energia informada: o construtor deve definir a energia como `0.0` automaticamente antes de finalizar a criação do objeto.
- Se todas as verificações forem aprovadas, o método não deve lançar exceção.

**`getId()`**, **`getNome()`**, **`getIdade()`**, **`getGrau()`**, **`getEnergiaAmaldicoada()`** e **`getTecnica()`**
- Cada método deve retornar (`Integer`, `String`, `Integer`, `String`, `Double` e `TecnicaAmaldicoada`, respectivamente) o atributo correspondente.
- Não recebem argumentos.

**`setId(Integer id)`**
- Não retorna nada (`void`).
- Atualiza somente o identificador do feiticeiro.

**`toString()`**
- Retorna o nome do feiticeiro e seu grau no formato `Nome (Grau)`, para facilitar a identificação do personagem na lista de adversários.

---

#### Classe `FeiticeiroComum`

É uma classe filha de `Feiticeiro` e representa um feiticeiro de grau Comum.

**Construtor**
- `FeiticeiroComum(Integer id, String nome, Integer idade, Double energia, TecnicaAmaldicoada tecnica)`
  - Deve chamar o construtor da classe mãe (`super`).
  - Deve enviar o grau fixo `Comum` para a classe mãe.
  - A classe mãe fica responsável por iniciar os atributos e executar as validações.

**Getters e Setters**
- Não precisa criar getters ou setters próprios. Os atributos e getters são herdados de `Feiticeiro`.

**Métodos**

**`calcularPoder()`**
- Não recebe argumentos e retorna o poder do feiticeiro (`Double`).
- Deve calcular o poder utilizando a fórmula:

Poder = (energiaAmaldicoada * 0.6) + (poderDaTecnica * 0.4)


- O valor `poderDaTecnica` deve ser obtido pelo método `getPoder()` do objeto `tecnica`.

---

#### Classe `FeiticeiroEspecial`

É uma classe filha de `Feiticeiro` e representa um feiticeiro de grau Especial.

**Construtor**
- `FeiticeiroEspecial(Integer id, String nome, Integer idade, Double energia, TecnicaAmaldicoada tecnica)`
  - Deve chamar o construtor da classe mãe (`super`).
  - Deve enviar o grau fixo `Especial` para a classe mãe.
  - A classe mãe fica responsável por iniciar os atributos e executar as validações.

**Getters e Setters**
- Não precisa criar getters ou setters próprios. Os atributos e getters são herdados de `Feiticeiro`.

**Métodos**

**`calcularPoder()`**
- Não recebe argumentos e retorna o poder do feiticeiro (`Double`).
- Deve calcular o poder utilizando a fórmula:

Poder = (energiaAmaldicoada * 0.5) + (poderDaTecnica * 0.5) + 20


- O valor `poderDaTecnica` deve ser obtido pelo método `getPoder()` do objeto `tecnica`.

---

#### Enum `TecnicaAmaldicoada`

Crie um enum com as constantes abaixo. Cada constante recebe nome, descrição e poder, conforme o catálogo SQL fornecido. O enum é a fonte dos valores usados no cálculo.

| Constante | Nome | Descrição | Poder |
|---|---|---|---:|
| `PUNHO_DIVERGENTE` | Punho Divergente | Impacto físico seguido por energia amaldiçoada. | 25 |
| `DEZ_SOMBRAS` | Dez Sombras | Técnica de invocação e controle de shikigamis. | 35 |
| `ILIMITADO` | Ilimitado | Manipulação do espaço através da energia amaldiçoada. | 50 |
| `MANIPULACAO_DE_SANGUE` | Manipulação de Sangue | Controle e manipulação do próprio sangue. | 32 |
| `CONSTRUCAO` | Construção | Criação de objetos a partir de energia amaldiçoada. | 28 |
| `RESTRICAO_CELESTIAL` | Restrição Celestial | Capacidade física extraordinária em troca da ausência de energia amaldiçoada. | 45 |
| `BOOGIE_WOOGIE` | Boogie Woogie | Troca a posição de alvos ao bater palmas, desde que possuam energia amaldiçoada. | 38 |
| `COPIAR` | Copiar | Permite reproduzir técnicas amaldiçoadas de outros feiticeiros. | 48 |
| `MANIPULACAO_DE_ESPIRITOS_AMALDICOADOS` | Manipulação de Espíritos Amaldiçoados | Permite controlar espíritos amaldiçoados absorvidos. | 46 |
| `TRANSFIGURACAO_OCIOSA` | Transfiguração Ociosa | Altera a forma da alma e, consequentemente, do corpo. | 49 |
| `TECNICA_DA_PROPORCAO` | Técnica da Proporção | Cria um ponto fraco ao dividir o alvo na proporção de sete para três. | 34 |
| `FALA_AMALDICOADA` | Fala Amaldiçoada | Utiliza comandos verbais reforçados por energia amaldiçoada. | 40 |
| `TRANSPLANTE_DE_CEREBRO` | Transplante de Cérebro | Permite transferir o cérebro para assumir outro corpo e suas possibilidades. | 47 |

**Atributos:** `String nome`, `String descricao`, `Integer poder`, todos privados e finais.

**Construtor:** `TecnicaAmaldicoada(String nome, String descricao, Integer poder)` — inicializa os três atributos. Não é público.

**Getters e setters:** apenas getters para todos os atributos.

**Métodos**
- `getNome()`, `getDescricao()`, `getPoder()`: retornam respectivamente `String`, `String`, `Integer`.
- `toString()`: retorna o nome (`String`).

---

#### Classe `Jogador`

**Atributos:** `Integer id`, `String nome`, `Feiticeiro feiticeiro`, `Integer vitorias`, `Integer derrotas`.

**Construtor:** `Jogador(Integer id, String nome, Feiticeiro feiticeiro)`
- Inicializa os três atributos recebidos e inicia vitórias e derrotas em zero. O ID pode ser nulo antes do cadastro ou para adversários fixos.

**Getters e setters:** getters para todos os atributos; nenhum setter.

**Métodos**
- `getId()`, `getNome()`, `getFeiticeiro()`, `getVitorias()`, `getDerrotas()`: retornam os respectivos atributos, sem argumentos.
- `registrarVitoria()`: retorna `void`, incrementa vitórias em 1.
- `registrarDerrota()`: retorna `void`, incrementa derrotas em 1.
- `toString()`: retorna o `toString()` do feiticeiro.

---

#### Classe `JogoDoAbate`

**Atributo:** `List<Jogador> jogadores`, privado e final.

**Construtor:** `JogoDoAbate()` — inicia a lista vazia.

**Getters e setters:** apenas `getJogadores()`, que retorna uma cópia da lista (`List<Jogador>`).

**Métodos**

- `validarJogador(Jogador jogador)` — retorna `void`.
  1. Caso jogador, feiticeiro ou nome sejam nulos, ou o nome esteja vazio/em branco, lance `DadosInvalidosException`.
  2. Chame `validarEnergia()` do feiticeiro; propague `EnergiaAmaldicoadaInvalidaException` se inválida.
  3. Percorra a lista. Se o mesmo objeto já estiver cadastrado, ou o ID positivo e não nulo do feiticeiro coincidir com outro ID, lance `DadosInvalidosException`.
  
  
- `cadastrarJogador(Jogador jogador)` — retorna `void`. Chame `validarJogador(jogador)` e somente se não houver exceção adicione à lista.


- `listarAdversarios(Jogador jogador)` — retorna `List<Jogador>`. Se o jogador não estiver cadastrado, lance `DadosInvalidosException`. Percorra a lista e retorne todos menos o próprio objeto recebido.


- `sortearTecnica()` — retorna `TecnicaAmaldicoada`. Obtenha as constantes com `values()`, sorteie um índice entre zero (inclusive) e o tamanho do array (exclusive) com `Random.nextInt` e retorne a constante correspondente.


- `verificarVitoria(Jogador jogador, Jogador adversario)` — retorna `Boolean`.
  1. Caso algum argumento seja nulo, sejam o mesmo objeto ou algum não esteja na lista, lance `DadosInvalidosException` sem alterar os contadores.
  2. Compare os resultados de `calcularPoder()` dos feiticeiros.
  3. Se o poder do jogador for maior ou igual, registre uma vitória para ele e uma derrota para o adversário; retorne `true`.
  4. Caso contrário, registre uma derrota para ele e uma vitória para o adversário; retorne `false`.

Os contadores são mantidos em memória durante a execução, não no banco.

### 5.2. Pacote `dao`

#### Classe `Conexao`

Sem atributos, getters ou setters; construtor padrão.
- `public static Connection conectar() throws SQLException`: leia `DB_URL`, `DB_USER`, `DB_PASSWORD` com `System.getenv().getOrDefault`, utilizando os padrões da seção 5 (senha vazia). Retorne `DriverManager.getConnection(url, usuario, senha)`; propague `SQLException`.

#### Classe `JujutsuDAO`

Sem atributos, getters ou setters; construtor padrão. Use `PreparedStatement` e try-with-resources para fechar conexão, comandos e resultados.

**Métodos**

- `cadastrarJogador(Jogador jogador)` — retorna `Jogador`.
  - Recebe um objeto previamente validado por `JogoDoAbate.validarJogador`.
  - Abra conexão e desative autocommit. Insira o nome na tabela `jogador` e obtenha a chave gerada com `RETURN_GENERATED_KEYS`.
  - Insira na tabela `feiticeiro` o nome, idade, grau, energia, ID da técnica (subconsulta pelo nome do enum), ID do jogador e `adversario = FALSE`.
  - Obtenha a chave gerada do feiticeiro. Se qualquer chave não for retornada, lance `SQLException`.
  - Confirme a transação (`commit`), atualize o ID do feiticeiro e retorne um novo `Jogador` com o ID gerado, nome e feiticeiro.
  - Em caso de `SQLException` durante a transação, execute `rollback`; converta a falha SQL em `ErroBancoDadosException` com mensagem explicativa.
  

- `listarJogadores()` — retorna `List<Jogador>`.
  - Crie uma lista vazia. Consulte `feiticeiro` com `JOIN tecnica_amaldicoada` pelo ID da técnica e `LEFT JOIN jogador` pelo ID do jogador, ordenando pelo nome do feiticeiro.
  - Para cada registro, chame `buscarTecnica` pelo nome da técnica e `criarFeiticeiro` com os dados da linha.
  - Crie um `Jogador` com o ID e nome do jogador; para personagens fixos sem jogador associado, utilize ID nulo e nome do feiticeiro.
  - Adicione cada objeto à lista e retorne-a (vazia se não houver registros). Em falha SQL, lance `ErroBancoDadosException`.


- `private TecnicaAmaldicoada buscarTecnica(String nome)` — percorra `TecnicaAmaldicoada.values()`; retorne a constante cujo nome seja igual ao argumento. Se não encontrar, lance `ErroBancoDadosException`.


- `private Feiticeiro criarFeiticeiro(Integer id, String nome, Integer idade, String grau, Double energia, TecnicaAmaldicoada tecnica)` — retorne `FeiticeiroEspecial` se grau for Especial, ignorando maiúsculas/minúsculas; caso contrário retorne `FeiticeiroComum`, passando os demais argumentos ao construtor.

### 5.3. Pacote `ui`

Contém as telas gráficas construídas com Swing.

**`TelaInicial`**

Apresenta a introdução do Jogo do Abate. Ao clicar em iniciar, encaminha o jogador para o sorteio da técnica.

**`TelaSorteioTecnica`**

Sorteia uma constante do enum por meio de JogoDoAbate. Mostra o nome, a descrição e o poder da técnica. O jogador não escolhe a técnica.

**`TelaPerguntaGrau`**

Apresenta a pergunta: **“Satoru é o feiticeiro mais forte?”**. Se a resposta for **Sim**, o jogador poderá escolher entre grau Comum e Especial. Se responder **Não**, o grau ficará definido como Comum.

**`TelaCadastro`**

Solicita o nome do jogador, nome do feiticeiro, idade e energia amaldiçoada. Também apresenta a técnica sorteada e o grau permitido pela resposta anterior. Antes de salvar, cria o objeto `Feiticeiro`, fazendo com que as validações da classe sejam executadas.

Se a técnica for Restrição Celestial, a tela preenche a energia com zero e impede que o campo seja editado. Se a idade ou a energia forem inválidas, uma mensagem explica o que precisa ser corrigido.

**`TelaAdversario`**

Carrega os adversários da lista de JogoDoAbate, permite selecionar um deles e solicita a comparação. A tela apresenta o poder dos dois feiticeiros e informa se o jogador sobreviveu ou foi derrotado.

A classe `Main` cria um único `JogoDoAbate`, carrega os jogadores do DAO, cadastra cada um na lista e compartilha essa instância com as telas. No cadastro, valide o jogador, salve pelo DAO e adicione o objeto retornado à lista.

## 6. Fluxo de utilização do sistema 🎮

1. O jogador abre o sistema e lê a história do Jogo do Abate.
2. Clica em **Iniciar jogo**.
3. O sistema sorteia uma técnica amaldiçoada e apresenta o resultado.
4. O jogador responde se Satoru é o feiticeiro mais forte.
5. Se responder **Sim**, pode escolher o grau Comum ou Especial. Se responder **Não**, será obrigatoriamente Comum.
6. O jogador informa seus dados e a energia amaldiçoada permitida para sua idade e técnica.
7. O sistema valida os dados e salva o jogador e o feiticeiro no MySQL.
8. O jogador escolhe um adversário cadastrado.
9. O sistema compara os poderes e apresenta o resultado do confronto.

## 7. Executar o projeto ▶️

1. Confirme que o banco foi criado e que as variáveis de ambiente estão configuradas.
2. Abra `src/main/java/br/com/jujutsuacademy/Main.java`.
3. Execute a classe `Main`.

## 8. Observações finais ℹ️

- A técnica é sorteada novamente quando uma nova partida é iniciada.
- A regra de Restrição Celestial sempre prevalece: energia amaldiçoada igual a zero.
- A técnica Ilimitado aumenta o limite de energia conforme a faixa etária, mas não permite ultrapassar 100.
- A resposta “Sim” à pergunta sobre Satoru libera a escolha do grau Especial; ela não define automaticamente esse grau.
- O resultado do confronto utiliza uma comparação simplificada dos valores calculados pelas classes de feiticeiro.
