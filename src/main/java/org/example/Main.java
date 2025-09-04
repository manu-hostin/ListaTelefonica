package org.example;

import org.example.dao.ContatoDAO;
import org.example.model.Contato;

import java.lang.classfile.attribute.SyntheticAttribute;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;

        System.out.println("""
                \n=========================== LISTA TELEFONICA =========================
                1. Cadastrar contato: Nome, Telefone, Email, Observação.
                2. Listar todos os contatos cadastrados.
                3. Buscar contato por nome.
                4. Atualizar dados de um contato (telefone, email, observação).
                5. Remover contato.
                6. Sair do sistema.
                """);
        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao) {
            case 1: {
                cadastrarContato();
                break;
            }
            case 2 :{
                listarContatos();
                break;
            }
            case 3:{
                buscarNome();
                break;
            }
            case 4:{
                atualizar();
                break;
            }
            case 6: {
                sair = true;
                break;
            }

        }
        if (!sair) {
            inicio();
        }
    }

    public static void cadastrarContato(){
        System.out.println("-- CADASTRAR CONTATO --");
        inserirDados(1, 0);
    }

    public static void listarContatos(){
        System.out.println ("=== Listar Contatos ===");
        var dao = new ContatoDAO();

        try{
            List<Contato> contatos = dao.listarContatos();
            List<Integer> idContatos = new ArrayList<>();

            for(Contato contato : contatos){
                System.out.println("ID: "+ contato.getId());
                System.out.println("Nome: "+ contato.getNome());
                System.out.println("Telefone: "+ contato.getTelefone());
                System.out.println("Email: "+ contato.getEmail());
                System.out.println("Observação: "+ contato.getObservacao());
            }

        } catch (SQLException erro){
            System.out.println("Erro de conexão");
            erro.printStackTrace();
        }


    }
    public static void buscarNome() {
        System.out.println("=== BUSCAR CONTATO ===");
        System.out.println("Digite o nome do contato que deseja buscar: ");
        String nome = SC.nextLine();

        var dao = new ContatoDAO();

        try {
            List<Contato> contatos = dao.buscarContato(nome);
            List<Integer> idContatos = new ArrayList<>();
            exibirContatos(contatos);

        } catch (SQLException e){
            System.out.println("Erro de conexão.");
            e.printStackTrace();
        }

    }
    public static List<Integer> exibirContatos (List<Contato> contatos){
        List<Integer> idContatos = new ArrayList<>();

        for(Contato contato : contatos){
            System.out.println("ID: "+ contato.getId());
            System.out.println("Nome: "+ contato.getNome());
            System.out.println("Telefone: "+ contato.getTelefone());
            System.out.println("Email: "+ contato.getEmail());
            System.out.println("Observação: "+ contato.getObservacao());

            idContatos.add(contato.getId());
        }
        return idContatos;
    }

    public static void atualizar(){
        System.out.println("-- ATUALIZAR CONTATO --");
        List<Integer> idContatos = new ArrayList<>();
        List<Contato> contatos = new ArrayList<>();
        var dao = new ContatoDAO();
        try{
            contatos = dao.listarContatos();
            idContatos = exibirContatos(contatos);
        } catch (SQLException e){
            e.printStackTrace();
        }
        System.out.println("ID do contato para edição:");
        int id = SC.nextInt();
        SC.nextLine();

        if(idContatos.contains(id)){
            inserirDados(2, id);
        } else {
            System.out.println("Opção inválida!");
            atualizar();
        }
    }

    public static void inserirDados(int opcao, int id){
        var dao = new ContatoDAO();
        System.out.println("Nome do contato:");
        String nome = SC.nextLine();

        System.out.println("Telefone do contato:");
        String telefone = SC.nextLine();

        System.out.println("Email do contato:");
        String email = SC.nextLine();

        System.out.println("Observação:");
        String observacao = SC.nextLine();

        switch (opcao){
            case 1 ->{
                try{
                    var contato = new Contato(nome, telefone, email, observacao);
                    dao.inserirContato(contato);
                    System.out.println("Contato inserido com sucesso!");
                } catch (SQLException e){
                    e.printStackTrace();
                }
            }
            case 2 ->{
                try{
                    var contato = new Contato(id, nome, telefone, email, observacao);
                    dao.atualizar(contato);
                } catch (SQLException e){
                    e.printStackTrace();
                }
            }
        }
    }

}

