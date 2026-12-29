# Sistema de Inventário de RPG

Sistema de gerenciamento de inventário desenvolvido em Java, com o objetivo de simular o armazenamento e a organização de itens presentes em um jogo de RPG. O projeto utiliza conceitos de Programação Orientada a Objetos (POO), estruturas de dados e interface gráfica para permitir o gerenciamento dos itens.

## Funcionalidades

- Cadastro e gerenciamento de armas.
- Cadastro e gerenciamento de armaduras.
- Cadastro e gerenciamento de consumíveis.
- Cadastro e gerenciamento de materiais.
- Organização dos itens em categorias.
- Armazenamento dos dados em arquivo de texto.
- Carregamento automático do inventário ao iniciar o programa.
- Salvamento das alterações realizadas no inventário.

## Tecnologias utilizadas

- **Java:** linguagem utilizada no desenvolvimento do sistema.
- **Java Swing:** biblioteca utilizada para a criação da interface gráfica.
- **Programação Orientada a Objetos:** utilizada na organização das classes e na representação dos diferentes tipos de itens.
- **Arrays:** utilizados para armazenar e organizar os itens do inventário.
- **Arquivos TXT:** utilizados para a persistência dos dados.

## Estrutura do projeto

O projeto foi organizado em classes responsáveis pela representação dos itens, gerenciamento do inventário, persistência dos dados e execução do sistema.

- `iten`: classe abstrata que serve como base para os diferentes tipos de itens.
- `armas`: representa os itens do tipo arma.
- `armadura`: representa os itens do tipo armadura.
- `consumivel`: representa os itens consumíveis.
- `materiais`: representa os materiais armazenados no inventário.
- `estruturaArray`: responsável pela organização e armazenamento dos itens.
- `Main`: classe principal responsável pela inicialização do programa.

## Organização do inventário

O sistema utiliza arrays com capacidades definidas para cada categoria de item:

| Categoria | Capacidade |
|---|---:|
| Armas | 5 |
| Armaduras | 2 |
| Consumíveis | 10 |
| Materiais | 30 |

## Persistência de dados

Para manter os dados entre diferentes execuções, o sistema utiliza um arquivo chamado `inventario.txt`.

As informações são armazenadas em linhas de texto, utilizando ponto e vírgula (`;`) como separador entre os atributos dos itens.

Ao iniciar o programa, os dados são carregados automaticamente do arquivo. Quando ocorrem alterações no inventário, as informações são salvas novamente, permitindo que os itens cadastrados permaneçam disponíveis após fechar o sistema.

## Interface gráfica

A interface foi desenvolvida utilizando Java Swing, com elementos como botões, campos de texto, listas e painéis para facilitar a interação com o inventário.

O objetivo é permitir que o usuário gerencie os itens sem precisar interagir diretamente com o código ou utilizar o terminal.

## Como executar

1. Clone o repositório:

   ```bash
   [git clone URL_DO_REPOSITORIO](https://github.com/tuituir900/sistema-de-inventario-em-java.git)
   ```

2. Abra o projeto em uma IDE compatível com Java, como IntelliJ IDEA ou Eclipse.

3. Localize a classe `Main`.

4. Execute o método `main` para iniciar o sistema.

## Objetivo acadêmico

O projeto foi desenvolvido com a finalidade de aplicar na prática conceitos estudados em programação, principalmente Programação Orientada a Objetos, abstração, organização de classes, manipulação de arrays, interface gráfica e manipulação de arquivos para persistência de dados.

## Autor

Desenvolvido por **Arthur Gabriel Santos Brito**.
