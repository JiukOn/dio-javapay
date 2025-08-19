
## 📜 Descrição do Projeto

Este projeto é uma aplicação simples em Java que demonstra a aplicação de dois padrões de projeto fundamentais: **Strategy** e **Singleton**.

O cenário é a simulação de um sistema de processamento de pagamentos que pode lidar com diferentes métodos (cartão de crédito, PayPal, Boleto) de forma flexível.

- **Padrão Strategy**: Permite que o sistema de processamento de pagamentos alterne entre diferentes algoritmos (métodos de pagamento) em tempo de execução. O cliente interage com uma interface comum e não precisa saber dos detalhes de cada método de pagamento.

- **Padrão Singleton**: Garante que a classe que gerencia o processador de pagamentos tenha apenas uma única instância em toda a aplicação, oferecendo um ponto de acesso global.

---

## 🚀 Como Executar

Para rodar a aplicação, compile e execute a classe `Main.java` a partir da linha de comando:

```bash
# Compile as classes
javac src/*.java

# Execute a classe principal
java -cp src Main