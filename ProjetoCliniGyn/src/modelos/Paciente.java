/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Paciente {
    //Atributos
    private String nome;
    private float peso;
    private float altura;
    private String sexo;    
    
     public Paciente(String nome, float peso, float altura, String sexo) throws Exception {
        if (peso <= 0) throw new Exception("O peso deve ser maior que 0.");
        if (altura <= 0) throw new Exception("A altura deve ser maior que 0.");
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
        this.sexo = sexo;
    }
     
     public String getNome() {
        return nome;
    }

    public float getPeso() {
        return peso;
    }
    
    public float getAltura() {
        return altura;
    }
    
    public String getSexo() {
        return sexo;
    }
    
    public float calcularIMC(){
        return peso / (altura * altura);
    }
    
    public String calcularFaixaDeRisco(){
    float imc = calcularIMC();

    if (imc < 20) return "Abaixo do peso ideal";
    if (imc <= 25) return "Peso normal";
    if (imc <= 30) return "Excesso de peso";
    if (imc <= 35) return "Obesidade";
    return "Obesidade mórbida";
}
    
    public float calcularPesoIdeal(){
    if (sexo.equals("Masculino")) {
        return (72.7f * altura) - 58f;
    } else {
        return (62.1f * altura) - 44.7f;
    }
}

    }
    
