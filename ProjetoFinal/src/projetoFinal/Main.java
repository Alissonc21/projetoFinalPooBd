//Grupo:
//Alisson da Silva Pereira			  Matrícula: 2615050052
//João Gustavo Mendonça Nascimento	  Matrícula: 2615050034
//José Belmont Neto                   Matrícula: 2615050065
//Richard Emmanuel Alves de Castro    Matrícula: 2615050002


package projetoFinal;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Acoes acoes = new Acoes();

        String menu = "";
        while (!menu.equals("0")){
            System.out.println("""
                    ==========================================
                                     SS BANK
                    ==========================================
            
                      [1] Cadastrar novo cliente
                      [2] Cadastrar nova conta
                      [3] Buscar cliente por ID
                      [4] Listar todos os clientes
                      [5] Listar todas as contas
                      [6] Atualizar cadastro de cliente
                      [7] Excluir cliente
                      [8] Realizar depósito
                      [9] Realizar saque
                      [10] Consultar saldo
                      [0] Sair
            
                    ==========================================
                    """);
            menu = input.nextLine();

            switch (menu){
                case "1":
                    acoes.cadastrar();
                    break;
                case "2":
                    acoes.criarConta();
                    break;
                case "3":
                    acoes.buscarId();
                    break;
                case "4":
                    acoes.listar();
                    break;
                case "5":
                    acoes.listarContas();
                    break;
                case "6":
                    acoes.atualizrCliente();
                    break;
                case "7":
                    acoes.excluirCliente();
                    break;
                case "8":
                    acoes.depositar();
                    break;
                case "9":
                    acoes.sacar();
                    break;
                case "10":
                    acoes.cosultarSaldo();
                    break;
                case "0":
                    System.out.println("Obrigado por usar nosso sistema!");
                    break;
                default:
                    System.out.println("Opção invalida!");
                    break;

            }
        }
    }
}
