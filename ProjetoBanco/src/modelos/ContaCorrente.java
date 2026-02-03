/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class ContaCorrente {
    //Atributos
    private String nomeCliente = "";
    private int numeroConta = 0;
    private int agencia = 0;
    private float saldo = 0;
    private float limite = 0;    
    
    //Métodos
    public ContaCorrente(String nomeCliente, int numeroConta,
            int agencia, float limite, float valorDeposito) throws Exception {
        if(numeroConta <=0) 
            throw new Exception("O número da conta não pode ser igual ou menor que 0!");
        if(agencia <=0)
            throw new Exception("O número da agência não pode ser igual ou menor que 0!");
        if(limite < 0)
            throw new Exception("O limite não pode ser menor que 0!");
        if(valorDeposito < 1000)
            throw new Exception("O valor do depósito não pode ser menor que 1000!");
        this.nomeCliente = nomeCliente;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = valorDeposito;
        this.limite = limite;

    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) throws Exception {
        if (numeroConta <= 0)
        throw new Exception("O número da conta não pode ser menor ou igual a 0!");
        this.numeroConta = numeroConta;
    }
    
    public int getAgencia(){
        return agencia;
    }
    
    public void setAgencia (int agencia) throws Exception {
        if (agencia<=0)
            throw new Exception("A agência da conta não pode ser menor ou igual a 0!");
        this.agencia = agencia;
    }

    public float getSaldo() {
        return saldo;
    }

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) throws Exception {
        if (limite<0)
            throw new Exception("O limite da conta não pode ser menor que 0!");
        this.limite = limite;
    }
    
    public float sacar(float valor) throws Exception{
        if(valor<=0)
            throw new Exception("O valor do saque não pode ser menor ou igual a 0!");
        if(valor > (saldo + limite))
            throw new Exception("Saldo insuficiente!");
        saldo -= valor;
        return valor;
    }
    
    public float depositar(float valor) throws Exception{
         if(valor<=0)
            throw new Exception("O valor do depósito não pode ser menor ou igual a 0!");
        saldo += valor;
        return valor;
    }
    
    public String emitirSaldo(){
        String saida = ("BANCO SEU DINHEIRO É MEU\n");
        saida += "Nome do Cliente: " + nomeCliente + "\n";
        saida += "Número da Conta: " + numeroConta + "\n";
        saida += "Número da Agência: " + agencia + "\n";
        saida += "Saldo: R$" + saldo + "\n";
        saida += "Limite: R$" + limite + "\n";
        return saida;
    }

    }
    
