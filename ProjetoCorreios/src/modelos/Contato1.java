/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Contato1 {
    //Atributos
    private String nome = "";
    private String emailPessoal = "";
    private String emailTrabalho = "";
    private Telefone telefoneTrabalho = null;
    private Telefone telefonePessoal = null;
    private Endereco enderecoPessoal = null;
    private Endereco enderecoTrabalho = null;
    //Métodos
    public Contato1(){
    }
    public Contato1(String nome, String emailPessoal, String emailTrabalho, Telefone telefoneTrabalho,
            Telefone telefonePessoal, Endereco enderecoPessoal, Endereco enderecoTrabalho){
        this.nome = nome;
        this.emailPessoal = emailPessoal;
        this.emailTrabalho = emailTrabalho;
        this.telefoneTrabalho = telefoneTrabalho;
        this.telefonePessoal = telefonePessoal;
        this.enderecoPessoal = enderecoPessoal;
        this.enderecoTrabalho = enderecoTrabalho;
    
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmailPessoal() {
        return emailPessoal;
    }

    public void setEmailPessoal(String emailPessoal) {
        this.emailPessoal = emailPessoal;
    }

    public String getEmailTrabalho() {
        return emailTrabalho;
    }

    public void setEmailTrabalho(String emailTrabalho) {
        this.emailTrabalho = emailTrabalho;
    }

    public Telefone getTelefoneTrabalho() {
        return telefoneTrabalho;
    }

    public void setTelefoneTrabalho(Telefone telefoneTrabalho) {
        this.telefoneTrabalho = telefoneTrabalho;
    }

    public Telefone getTelefonePessoal() {
        return telefonePessoal;
    }

    public void setTelefonePessoal(Telefone telefonePessoal) {
        this.telefonePessoal = telefonePessoal;
    }

    public Endereco getEnderecoPessoal() {
        return enderecoPessoal;
    }

    public void setEnderecoPessoal(Endereco enderecoPessoal) {
        this.enderecoPessoal = enderecoPessoal;
    }

    public Endereco getEnderecoTrabalho() {
        return enderecoTrabalho;
    }

    public void setEnderecoTrabalho(Endereco enderecoTrabalho) {
        this.enderecoTrabalho = enderecoTrabalho;
    }

    @Override
    public String toString() {
        return "Contato1{" + "nome=" + nome + ", \nemailPessoal=" + emailPessoal + 
                ", \nemailTrabalho=" + emailTrabalho + ", \ntelefoneTrabalho=" + 
                telefoneTrabalho + ", \ntelefonePessoal=" + telefonePessoal + ", \nenderecoPessoal=" + 
                enderecoPessoal + ", \nenderecoTrabalho=" + enderecoTrabalho + '}';
    }
    
    
}
