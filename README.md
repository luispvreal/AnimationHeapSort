# 🎬 Visualizador de Heap Sort — JavaFX

Projeto acadêmico desenvolvido em Java com **JavaFX** que realiza a **visualização animada** do algoritmo **Heap Sort** em tempo real. Cada troca de elementos é representada graficamente por botões que se movem na tela, permitindo acompanhar o funcionamento do algoritmo passo a passo.

---

## 🖥️ Demonstração

A aplicação exibe 7 botões na tela, cada um representando um elemento do vetor com um valor aleatório entre 1 e 50. Ao clicar em **"Iniciar"**, o Heap Sort é executado com animação:

- 🟡 **Amarelo** — elementos sendo comparados/trocados no momento
- 🟢 **Verde** — elementos já posicionados corretamente (ordenados)
- O vetor atual é exibido em tempo real no canto superior da tela

---

## 📁 Estrutura do Projeto

| Arquivo | Responsabilidade |
|---|---|
| `Principal.java` | Classe principal da aplicação JavaFX; gerencia a UI, a animação e a execução do Heap Sort em thread separada |
| `Main.java` | Classe de entrada gerada pelo template do IntelliJ (não utilizada na execução principal) |
| `pom.xml` | Configuração do projeto Maven com dependências JavaFX |

---

## ⚙️ Como Funciona

### Interface
A janela (`800x600`) é construída com `AnchorPane` e contém:
- **7 botões** posicionados horizontalmente, representando os elementos do vetor
- **Label** exibindo o estado atual do vetor (`Vet: [x] [x] ...`)
- **Botão "Iniciar"** que dispara a ordenação

### Algoritmo — Heap Sort
O Heap Sort é executado em uma `Thread` daemon separada (via `javafx.concurrent.Task`), evitando o bloqueio da UI. Para cada troca de posição:

1. Os dois botões envolvidos ficam amarelos (`#FFD700`)
2. Os botões se movem fisicamente na tela (`animarPermutacao`), deslizando 3px por frame com 30ms de intervalo
3. Os valores internos do vetor são atualizados
4. Após a troca, os botões aguardam 800ms antes da próxima operação
5. Ao final, todos os botões ficam verdes (`limegreen`)

Todas as atualizações visuais são enviadas para a thread da UI via `Platform.runLater()`.

---

## ▶️ Como Executar

**Pré-requisitos:** Java 17+, Maven 3.6+ e JavaFX configurado.

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/seu-repositorio.git
cd seu-repositorio

# Execute com Maven
mvn javafx:run
```

Ou importe o projeto no **IntelliJ IDEA** e execute a classe `Principal` diretamente.

---

## 🛠️ Tecnologias

- **Java 17+**
- **JavaFX** — interface gráfica e animações (`AnchorPane`, `Button`, `Label`, `Task`, `Platform.runLater`)
- **Maven** — gerenciamento de dependências e build
- **Thread / Task** — execução do algoritmo sem bloquear a UI

---

## 📚 Contexto Acadêmico

Projeto desenvolvido para a disciplina de **Estruturas de Dados / Pesquisa e Ordenação** do curso de Ciência da Computação, com foco na visualização didática do funcionamento interno do **Heap Sort** sobre vetores.
