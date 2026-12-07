import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
//Exercícios de Clean Code

//Exercício 1: Nomes Significativos
void main() {
    public static double calcularValorTotal(double valor, int quantidade){
        double valorTotal = valor * quantidade;
        return valorTotal;
    }


//Exercício 2: Evitar Comentários Desnecessários
    public static boolean ver ( int id){
        if (id >= 18) {
            return true;
        }
        return false;
    }
}

//Exercício 3: Evitar Números Mágicos
public static final double VALOR_LIMITE = 200.0;
public static final double TAXA_DESCONTO = 0.10;
public static final double TAXA_ADICIONAL = 15.0;

public static double calcularTotal(double valor) {
    if (valor > VALOR_LIMITE) {
        return valor - (valor * TAXA_DESCONTO);
    }

    return valor + TAXA_ADICIONAL;
}

//Exercício 4: Padrões de Nomenclatura
public class CalculoDeBonus {

    static final double TAXA_BONUS = 0.2;

    public static double calcularValor(double salarioBase) {
        double valorFinal = salarioBase * TAXA_BONUS;
        return valorFinal;
    }
}

//Exercício 5: Funções Pequenas e Bem Definidas
//Crie um programa com um vetor de 5 notas. Em vez de fazer tudo no método main , divida a lógica em
//funções pequenas e focadas: uma para somar as notas, uma para calcular a média, uma para encontrar a
//maior nota e outra para exibir os resultados.
public class Notas {

    public static double somarNotas(double[] notas) {
        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma;
    }

    public static double calcularMedia(double[] notas) {
        return somarNotas(notas) / notas.length;
    }

    public static double encontrarMaiorNota(double[] notas) {
        double maiorNota = notas[0];

        for (double nota : notas) {
            if (nota > maiorNota) {
                maiorNota = nota;
            }
        }

        return maiorNota;
    }

    public static void exibirResultados(double[] notas) {
        System.out.println("Soma: " + somarNotas(notas));
        System.out.println("Média: " + calcularMedia(notas));
        System.out.println("Maior nota: " + encontrarMaiorNota(notas));
    }

    public static void main(String[] args) {
        double[] notas = {8.0, 7.5, 9.0, 6.5, 10.0};

        exibirResultados(notas);
    }
}

//Exercício 6: Evitar Código Duplicado (DRY)
public class MediaTurmas {

    public static double calcularMedia(double[] notas) {
        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma / notas.length;
    }

    public static void main(String[] args) {

        double[] turmaA = {7.5, 8.0, 6.5, 9.0};
        double[] turmaB = {5.0, 6.0, 7.0, 8.0};

        System.out.println("Média A: " + calcularMedia(turmaA));
        System.out.println("Média B: " + calcularMedia(turmaB));
    }
}

//Exercício 7: Evitar Aninhamento Excessivo
public static boolean aprovarEmprestimo(double renda, int idade, boolean nomeLimpo) {

    if (idade < 18) {
        return false;
    }

    if (!nomeLimpo) {
        return false;
    }

    if (renda < 2500.0) {
        return false;
    }

    return true;
}

//Exercício 8: Princípio da Responsabilidade Única (SRP)
//Desenvolva um programa que leia o nome e a idade de um usuário via Scanner , valide se a idade é
//maior ou igual a 18 e grave o resultado em um arquivo cadastro.txt . Separe cada responsabilidade
//(ler dados, validar idade e salvar no arquivo) em funções distintas.

public class Cadastro {

    public static String lerNome(Scanner scanner) {
        System.out.print("Digite seu nome: ");
        return scanner.nextLine();
    }

    public static int lerIdade(Scanner scanner) {
        System.out.print("Digite sua idade: ");
        return scanner.nextInt();
    }

    public static boolean validarIdade(int idade) {
        return idade >= 18;
    }

    public static void salvarCadastro(String nome, int idade, boolean aprovado) {

        try (FileWriter arquivo = new FileWriter("cadastro.txt")) {

            arquivo.write("Nome: " + nome + "\n");
            arquivo.write("Idade: " + idade + "\n");
            arquivo.write("Maior de idade: " + aprovado + "\n");

            System.out.println("Cadastro salvo com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar o cadastro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nome = lerNome(scanner);
        int idade = lerIdade(scanner);

        boolean aprovado = validarIdade(idade);

        salvarCadastro(nome, idade, aprovado);

        scanner.close();
    }
}

//Exercício 9: Tratamento Específico de Exceções
public class LerAlunos {

    public static void lerAlunos() {

        try (BufferedReader leitor = new BufferedReader(
                new FileReader("alunos.txt"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo alunos.txt não encontrado!");

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        lerAlunos();
    }
}

//Exercício 10: Refatoração Completa
public class SistemaComissao {

    public static final double LIMITE_VENDA_BAIXA = 1000.0;
    public static final double LIMITE_VENDA_MEDIA = 5000.0;

    public static final double TAXA_COMISSAO_BAIXA = 0.05;
    public static final double TAXA_COMISSAO_MEDIA = 0.10;
    public static final double TAXA_COMISSAO_ALTA = 0.15;

    public static double calcularComissao(double valorVenda) {

        if (valorVenda <= 0) {
            return 0;
        }

        if (valorVenda < LIMITE_VENDA_BAIXA) {
            return valorVenda * TAXA_COMISSAO_BAIXA;
        }

        if (valorVenda <= LIMITE_VENDA_MEDIA) {
            return valorVenda * TAXA_COMISSAO_MEDIA;
        }

        return valorVenda * TAXA_COMISSAO_ALTA;
    }

    public static void exibirComissao(double valorVenda) {

        double comissao = calcularComissao(valorVenda);

        System.out.println("Valor da venda: R$ " + valorVenda);
        System.out.println("Comissão: R$ " + comissao);
    }

    public static void main(String[] args) {

        double valorVenda = 6000.0;

        exibirComissao(valorVenda);
    }
}