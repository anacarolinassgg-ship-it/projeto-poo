# Sistema de Biblioteca

Projeto Integrador da disciplina de Programação Orientada a Objetos em Java.
Sistema de console de biblioteca para cadastrar itens do acervo e usuários, realizar empréstimos e devoluções.

## Como executar

Pelo VS Code: abrir a pasta do projeto e clicar em *Run* no arquivo `src/app/Main.java`.

Pelo terminal (na raiz do projeto):

    javac -d bin src/app/*.java src/modelo/*.java src/excecoes/*.java
    java -cp bin app.Main

## Funcionalidades

1. Cadastrar item (Livro, Revista ou DVD)
2. Cadastrar usuário (Aluno ou Professor)
3. Emprestar item
4. Devolver item
5. Listar acervo
6. Listar empréstimos ativos

## Regras de negócio

- Prazo de empréstimo por tipo: Livro 14 dias, Revista 7 dias, DVD 3 dias.
- Limite de empréstimos por perfil: Aluno 3, Professor 10.
- O sistema impede, com exceções próprias:
  - emprestar item já emprestado (`ItemIndisponivelException`);
  - ultrapassar o limite do usuário (`LimiteEmprestimosException`);
  - usar código, matrícula ou empréstimo inexistente (`NaoEncontradoException`);
  - cadastrar código ou matrícula repetidos (`CadastroDuplicadoException`).
- Entradas inválidas no menu (letras no lugar de números) não encerram o programa. (exceção padrão do Java)

## Estrutura

- `modelo`: classes do domínio (`ItemAcervo` abstrata, `Livro`, `Revista`, `Dvd`, `Usuario`, `TipoUsuario`, `Emprestimo`, `Biblioteca`)
- `excecoes`: exceções próprias das regras de negócio
- `app`: menu de console (`Main`)

## Uso de IA

Utilizei o Claude (Anthropic) como tutor para tirar dúvidas de conceitos e revisar erros. O código foi escrito por mim.
