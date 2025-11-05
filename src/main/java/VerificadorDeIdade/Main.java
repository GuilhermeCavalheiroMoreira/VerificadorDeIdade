package VerificadorDeIdade;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input  = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();

        System.out.println("Digite a sua data de nascimento (dd/MM/yyyy): ");
        String dataNascimentoString = input.nextLine();


        // Aqui eu converti o texto em uma data real
        LocalDate dataNascimento = LocalDate.parse(dataNascimentoString, formato);

        // Aqui pega a data de hoje
        LocalDate hoje = LocalDate.now();

        // Aqui calculei a diferença entre as duas datas
        Period idade = Period.between(dataNascimento, hoje);

        int anos = idade.getYears();
        int meses = idade.getMonths();
        int dias = idade.getDays();


        String tipo;
        if(anos < 18){
           tipo = "Menor de idade";
        } else if(anos <=59){
            tipo = "Maior de idade";
        } else{
            tipo = "Você é idoso";
        }

        // Mensagem Final
        System.out.println("Resultado");
        System.out.printf("Oi %s, você tem %d anos, %d mesese e %d dias de idade.", nome, anos, meses, dias);
        System.out.printf(" Você é %s e nasceu em %s.%n", tipo, dataNascimento.format(formato));
        input.close();

    }
}