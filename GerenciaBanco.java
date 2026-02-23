/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gerenciabanco;

/**
 *
 * @author Lucca
 */

import java.util.Scanner;

class ContaBancaria {
  public String nome; 
  public String sobrenome;
  public String cpf;
  public float saldo;
  
  public ContaBancaria (String nome, String sobrenome, String cpf){
     this.nome = nome;
     this.sobrenome = sobrenome;
     this.cpf = cpf;
     this.saldo = 0;
     
      
  }
  public float consultarSaldo(){
      return saldo;
  }
  public void depositar(float valor){
   saldo += valor;
      System.out.println("Deposito de R$ + " +valor+ "Realizado com  sucesso!");   
  }
  
  public void sacar(float valor){
      if (saldo >= valor){
          saldo -= valor;
          System.out.println("Saque de R$" + valor + " Realizado com sucesso!");
      }else{
          System.out.println("Saldo insuficiente para ralizar o saque");
      }
      
  }
  public void exibirMenu(){
   Scanner scanner = new Scanner (System.in);
   int opcao;
   do{
      System.out.println("\n-----Menu-----");    
      System.out.println("1.Consultar saldo");
      System.out.println("2.Realizar o deposito");
      System.out.println("3.Realizar saque");
      System.out.println("4.Encerrar");
      System.out.println("Qual opcao que voce deseja escolher:");
      opcao = scanner.nextInt();
      
      switch(opcao){
         
          case 1:
          System.out.println("Saldo: R$"+ consultarSaldo());
          break;
         
          case 2:
         
          System.out.println("Digite o valor do deposito R$: ");
          float valorDeposito = scanner.nextFloat();
          depositar(valorDeposito);
          break;
         
          case 3:
         
          System.out.println("Digite o valor do saque R$: ");
          float ValorSaque = scanner.nextFloat();
          sacar(ValorSaque);
          break;
         
          case 4:
         
          System.out.println("Encerrando...");
          break;
          
          default:
          System.out.println("opcao invalida");
          
      }
              
   } while (opcao != 4);
   
   scanner.close();
   
   
   
   
  }
}
  public class GerenciaBanco {

    public static void main(String[] args) {
      Scanner scanner = new Scanner (System.in);
      
        System.out.println("Seja bem-Vindo ao sistema do banco");
        System.out.print("Qual e o seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Qual e o seu sobrenome: ");
        String sobrenome = scanner.nextLine();
        System.out.print("digite o CPF: ");
        String cpf = scanner.nextLine();
        
        
        ContaBancaria conta = new ContaBancaria(nome,sobrenome,cpf);
        
        conta.exibirMenu();
        
        System.out.println("Obrigado por acreditar no nosso servico!");
        scanner.close();
        
    }
}
