/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Funcionario {
    //Atributos
    private int matricula;
    private String nome;
    private float dependentes;
    private float salariobase;    
    private float gratificacao;    

    public Funcionario(String nome, int matricula, float dependentes, float salariobase, float gratificacao) throws Exception {
    this.nome = nome;
    this.matricula = matricula;
    this.dependentes = dependentes;
     if (salariobase <= 0) {
        throw new Exception("O salário base deve ser maior que 0.");
    }
    this.salariobase = salariobase;

    if (gratificacao <= 0) {
        throw new Exception("O valor da gratificação deve ser maior que 0.");
    }
    this.gratificacao = gratificacao;
}
    
     public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getSalariobase() {
        return salariobase;
    }
    
    public float getGratificacao() {
        return gratificacao;
    }
    
    public float getDependentes() {
        return dependentes;
    }

    public void setDependentes(float dependentes) {
        this.dependentes = dependentes;
    }
    
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    
    public float calcularSalarioBruto(){
        return salariobase + gratificacao;
    }
    
    public float calcularDescontoIRPF(int dependentes){
    float salariobruto = calcularSalarioBruto();
    float aliquota;

    if (salariobruto < 2259.20f) aliquota = 0f;
    if (salariobruto >= 2259.20f && salariobruto < 2826.65f) aliquota = 0.075f;
    if (salariobruto >= 2826.66f && salariobruto < 3751.05f) aliquota = 0.15f;
    if (salariobruto >= 3751.05f && salariobruto < 4664.68f) aliquota = 0.225f;
    if (salariobruto >= 2826.66f && salariobruto < 3751.05f) aliquota = 0.15f;
    else aliquota = 0.275f;
    
    float irpfInicial = salariobruto * aliquota;
    float descontodependentes = dependentes * 123f;
    float irpfFinal = irpfInicial - descontodependentes;
    
    if (irpfFinal < 0) {
        irpfFinal = 0;
    }
    
    return irpfFinal;
}
    
    public float calcularDescontoINSS(){
    float salariobruto = calcularSalarioBruto();
    float aliquota;

    if (salariobruto < 1412.00f) aliquota = 0.075f;
    if (salariobruto >= 1412.00f && salariobruto < 2666.68f) aliquota = 0.09f;
    if (salariobruto >= 2666.68f && salariobruto < 4000.03f) aliquota = 0.12f;
    else aliquota = 0.14f;
    
    float descontoINSS = salariobruto * aliquota;
    
    return descontoINSS;
}
    
    public float calcularSalarioLiquido(int dependentes){
    float salariobruto = calcularSalarioBruto();
    float descontoINSS = calcularDescontoINSS();
    float irpfFinal = calcularDescontoIRPF(dependentes);

    float salarioliquido = salariobruto - descontoINSS - irpfFinal;
    return salarioliquido;
}
    
public String exibirContraCheque() {
    float salarioBruto = calcularSalarioBruto();
    float descontoINSS = calcularDescontoINSS();
    float irpfFinal = calcularDescontoIRPF((int) dependentes); // converte para int se dependentes for float
    float descontoDependentes = dependentes * 123f;
    float salarioLiquido = salarioBruto - descontoINSS - irpfFinal;

    String saida = "";
    saida += "Matrícula: " + matricula + "\n";
    saida += "Nome: " + nome + "\n";
    saida += "Número de dependentes: " + (int) dependentes + "\n";
    saida += "Salário Base: R$ " + String.format("%.2f", salariobase) + "\n";
    saida += "Valor da Gratificação: R$ " + String.format("%.2f", gratificacao) + "\n";
    saida += "Salário Bruto: R$ " + String.format("%.2f", salarioBruto) + "\n";
    saida += "Desconto INSS: R$ " + String.format("%.2f", descontoINSS) + "\n";
    saida += "Desconto IRPF: R$ " + String.format("%.2f", irpfFinal) + "\n";
    saida += "Desconto por Dependentes: R$ " + String.format("%.2f", descontoDependentes) + "\n";
    saida += "Salário Líquido: R$ " + String.format("%.2f", salarioLiquido) + "\n";

    return saida;
}

}
    
