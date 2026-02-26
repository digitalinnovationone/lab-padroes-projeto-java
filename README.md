# Explorando Padrões de Projetos na Prática com Java

Repositório com as implementações dos padrões de projeto explorados no Lab "Explorando Padrões de Projetos na Prática com Java". Especificamente, este projeto explorou alguns padrões usando Java puro:
- Singleton
- Strategy
- Facade

---------------------------------------------------------------------------------------------

Para o desafio, foi incluído o padrão Java puro **Observer**, trazendo uma evolução ao projeto:

**Observer**: foi implementado para que o robô notifique automaticamente seus observadores sempre que executa uma ação de movimento.

Isso permite desacoplar a lógica de execução (robô) da lógica de reação (observadores). 

Exemplo de saída no console: ``` Notificação: O robô executou a ação -> Movendo-se normalmente... Notificação: O robô executou a ação -> Movendo-se defensivamente... Notificação: O robô executou a ação -> Movendo-se agressivamente... ```

## Diagrama UML (Observer + Strategy)

 O diagrama abaixo mostra como o padrão Observer foi integrado ao projeto, em conjunto com o Strategy:

                +-------------------+
                |     Observer      |
                +-------------------+
                | + update(acao)    |
                +-------------------+
                        ^
                        |
                +-------------------+
                |  ConsoleObserver  |
                +-------------------+
                | + update(acao)    |
                +-------------------+

                +-------------------+
                |       Robo        |
                +-------------------+
                | - comportamento   |
                | - observers[]     |
                +-------------------+
                | + setComportamento|
                | + mover()         |
                | + addObserver()   |
                | - notifyObservers |
                +-------------------+
                        |
                        v
                +-------------------+
                |   Comportamento   |
                +-------------------+
                | + mover()         |
                +-------------------+
                        ^
        -----------------------------------
        |                |                |
+----------------+ +----------------+ +----------------+
|Comportamento   | |Comportamento   | |Comportamento   |
|Normal          | |Defensivo       | |Agressivo       |
+----------------+ +----------------+ +----------------+
| + mover()      | | + mover()      | | + mover()      |
+----------------+ +----------------+ +----------------+
