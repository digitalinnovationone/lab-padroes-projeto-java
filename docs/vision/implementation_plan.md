# Plano de Implementação — Módulo de Pagamentos (Pix e Boleto)

Este plano detalha o passo a passo para a implementação do módulo de pagamentos aplicando os padrões **Strategy** (para os métodos de pagamento) e **Facade** (no controlador REST). A persistência será feita em banco de dados H2.

O desenvolvimento está estruturado em **duas Sprints** com controle de versão em branches separadas no Git, com validação de qualidade por meio de testes JUnit 5/Mockito e preenchimento de checklist de Pull Request.

---

## 🛠️ Detalhes das Sprints

### Sprint 1: Domínio e Estratégias de Pagamento
* **Branch do Git:** `feat/sprint1`
* **Objetivo:** Criar as entidades de persistência, os repositórios JPA, a interface `MetodoPagamentoStrategy` e as duas estratégias de pagamento (`Pix` e `Boleto`).
* **Critério de Aceitação:** Testes unitários para as estratégias cobrindo a geração correta dos códigos simulados de Pix e Boleto.

### Sprint 2: Serviços e Exposição REST
* **Branch do Git:** `feat/sprint2`
* **Objetivo:** Criar o `PagamentoService` que coordenará o uso das estratégias (atuando como Factory), expor as funcionalidades no `PagamentoRestController` (Facade) e testar o fluxo integrado ponta a ponta.
* **Critério de Aceitação:** Testes unitários do serviço e testes de integração do endpoint REST.

---

## 📐 Proposta de Design e Classes

### 1. Modelo de Dados e Repositórios
* **[NEW] [Pagamento.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/model/Pagamento.java):**
  Representa a transação. Contém:
  - `Long id` (Geração automática)
  - `BigDecimal valor`
  - `String tipoPagamento` (PIX, BOLETO)
  - `String status` (PENDENTE, PAGO)
  - `String dadosTransacao` (Cópia e cola do Pix ou código de barras do Boleto)
  - `@ManyToOne Cliente cliente` (Associação com o Cliente existente)

* **[NEW] [PagamentoRepository.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/repository/PagamentoRepository.java):**
  Repositório JPA herdando de `CrudRepository<Pagamento, Long>`.

### 2. Padrão Strategy
* **[NEW] [MetodoPagamentoStrategy.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/service/MetodoPagamentoStrategy.java):**
  ```java
  public interface MetodoPagamentoStrategy {
      String processar(BigDecimal valor);
  }
  ```
* **[NEW] [PagamentoPixStrategy.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/service/impl/PagamentoPixStrategy.java):**
  Gera a linha copia-e-cola fictícia do Pix (ex: `00020101021226870014br.gov.bcb.pix...`).
* **[NEW] [PagamentoBoletoStrategy.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/service/impl/PagamentoBoletoStrategy.java):**
  Gera a linha digitável fictícia de boleto bancário (ex: `34191.79001 01043.513184...`).

### 3. Orquestração e Fachada (Facade)
* **[NEW] [PagamentoService.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/service/PagamentoService.java):**
  Interface do serviço de negócios.
* **[NEW] [PagamentoServiceImpl.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/service/impl/PagamentoServiceImpl.java):**
  Resolve a estratégia dinamicamente baseado na string informada (PIX ou BOLETO), salva o registro de `Pagamento` associado ao `Cliente` com status `PENDENTE` e retorna o resultado.
* **[NEW] [PagamentoRestController.java](file:///d:/TOSHIBA320GB/wamp/www/gos/SantanderBootcamp/padroes-projeto-java/src/main/java/br/com/padroes/controller/PagamentoRestController.java):**
  Endpoints:
  - `POST /pagamentos` (Recebe DTO com `clienteId`, `valor` e `tipoPagamento`).
  - `GET /pagamentos/{id}` (Consulta o status do pagamento).

---

## 🧪 Estrutura de Testes (JUnit 5 + Mockito)

Todos os novos testes devem seguir a nomenclatura `deve...()` e a estrutura **Arrange-Act-Assert (AAA)**:
```java
@Test
void deve[Comportamento]Quando[Cenario]() {
    // Arrange
    
    // Act
    
    // Assert
}
```

---

## 📋 Checklist de Pull Request (PR)

Antes de mesclar cada Sprint para a branch principal (`main`), realizaremos o checklist:
* **Arquitetura:** Responsabilidade Única? Nomes adequados? SOLID respeitado?
* **Código:** Limpo? Sem duplicidade (DRY)? Métodos pequenos?
* **Testes:** Há testes para os cenários? Todos passam com sucesso?
