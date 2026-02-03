/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author fifil
 */
public class Cliente {
    private String codigo;
    private String nome;
    private String endereco;
    private String email;
    private String telefone;
    
    public Cliente(){
        this.codigo = "";
        this.nome = "";
        this.endereco = "";
        this.email = "";
        this.telefone = "";
    }
    
    public Cliente(String codigo, String nome, String endereco, String email, String telefone){
        this.codigo = codigo;
        this.nome = nome;
        this.endereco = endereco;
        this.email = email;
        this.telefone = telefone;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    @Override
    public String toString() {
        return "Codigo: " + codigo + 
               "\nNome: " + nome + 
               "\nEndereco: " + endereco + 
               "\nEmail: " + email + 
               "\nTelefone: " + telefone;
    }
}
