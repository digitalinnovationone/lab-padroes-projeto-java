# Escopo do Projeto — Módulo de Pagamentos

Este documento define os limites e objetivos (o que está dentro e o que está fora do escopo) para a implementação da funcionalidade de pagamento no projeto `padroes-projeto-java`.

---

## Objetivo
Demonstrar a aplicação prática de padrões de projeto (**Strategy**, **Factory** e **Facade**) através de uma simulação de processamento de pagamentos integrada a uma API REST com Spring Boot.

---

## 🎯 O que está DENTRO do escopo (In-Scope)

1. **Simulação de Pagamentos:**
   - Criação de um fluxo onde o usuário envia uma requisição informando o cliente, o valor e a forma de pagamento desejada.
   
2. **Padrão Strategy de Pagamento:**
   - Implementação de pelo menos 2 estratégias de pagamento fictícias para demonstrar a alternância dinâmica de comportamento:
     - **Pix**: Gera uma chave copia-e-cola fictícia no formato padrão do Pix BR Code.
     - **Boleto**: Gera uma linha digitável fictícia de código de barras.

3. **Arquitetura Orientada a Design Patterns:**
   - **Strategy**: `MetodoPagamentoStrategy` define o contrato.
   - **Factory/Selector**: Seleção dinâmica da estratégia com base no tipo recebido (ex: `"PIX"` ou `"BOLETO"`).
   - **Facade**: O `PagamentoRestController` encapsula as operações do domínio de pagamento.

4. **Persistência Simples (Opcional/H2):**
   - Gravação da transação no banco de dados H2 com os status `PENDENTE` e `PAGO` (para fins de simulação de transações).

5. **Documentação via Swagger:**
   - Exposição dos novos endpoints de pagamento na interface do Swagger UI.

---

## 🚫 O que está FORA do escopo (Out-of-Scope)

1. **Integração Real com Gateways/Bancos:**
   - Nenhuma conexão real com APIs de bancos (como Banco Central, Efí, Mercado Pago, etc.) será feita. Toda a geração é estática e simulada localmente.
   
2. **Geração de QR Code Binário (Imagem):**
   - Não será gerada a imagem do QR Code do Pix, apenas o texto copia-e-cola para manter o projeto leve e focado no Spring Data/Web/Design Patterns.

3. **Webhooks e Confirmação de Pagamento Assíncrona:**
   - Não teremos escuta de notificações externas de pagamento (Webhooks) para alterar o status da transação. As atualizações de status serão simuladas via endpoints manuais.

4. **Segurança de Dados de Cartão:**
   - Por se tratar de simulação, não haverá processamento de cartões reais ou requisitos de segurança complexos (como PCI-DSS).
