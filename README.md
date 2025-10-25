# Projeto de POO em Java

Este projeto foi desenvolvido para praticar os principais conceitos de **Programação Orientada a Objetos (POO)** utilizando a linguagem **Java**.

---

## 🧩 Objetivos do Projeto

- Implementar **classes e objetos**
- Aplicar **encapsulamento** com getters e setters
- Utilizar **herança** (`Aluno` e `Professor` herdando de `Pessoa`)
- Demonstrar **polimorfismo** com o método `apresentar()`
- Trabalhar com **interfaces** (`Avaliado`) e implementar métodos abstratos

---

## 🏗 Estrutura do Projeto

| Classe      | Descrição                                               |
|------------|--------------------------------------------------------|
| `Pessoa`   | Classe base com o atributo `nome` e método `apresentar()` |
| `Aluno`    | Herda de `Pessoa`, possui `matricula` e `curso`; implementa a interface `Avaliado` |
| `Professor`| Herda de `Pessoa`, possui `disciplina` |
| `Avaliado` | Interface com método `avaliarDesempenho()` |
| `Main`     | Classe principal que cria objetos e demonstra funcionalidades |

---

## 👨‍🎓 Aluno

- Nome: Jhonatan Sumback da Silva  
- Matrícula: 252735605  
- Curso: Análise e desenvolvimento de sistemas  

---

## 📜 Funcionalidades Demonstradas

1. **Classe e Objeto**
   - Criação de objetos `Aluno` e `Professor` no `main`.
2. **Encapsulamento**
   - Atributos privados com getters e setters.
3. **Herança**
   - `Aluno` e `Professor` herdam de `Pessoa`.
4. **Polimorfismo**
   - Sobrescrita do método `apresentar()` em `Aluno` e `Professor`.
5. **Interface**
   - Implementação da interface `Avaliado` pelo `Aluno` para avaliação de desempenho.

---

## 🖥 Saída Esperada

```text
Olá! Meu nome é Jhonatan Sumback da Silva, sou aluno do curso de Análise e desenvolvimento de sistemas.
Aluno Jhonatan Sumback da Silva obteve ótimo desempenho!
Olá! Eu sou o professor Marcos Augusto e leciono Programação Orientada a Objetos.
```
## 🚀 Tecnologias Utilizadas

- Java 17

- VS Code

- Git & GitHub

## Como rodar
1. Clone repositório
bash
```
git clone https://github.com/jholsumback/POO_Java_Conceitos.git 
```
2. Compile todos os arquivos Java:
bash
```
javac *.java
```
3. Execute o programa:
bash
```
java Main
```

## 📝 Autor
Jhonatan Sumback da Silva

[Linkedin](https://www.linkedin.com/feed/)
