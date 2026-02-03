/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Cone extends Cilindro {
    //Métodos
    public Cone(){}
    public Cone(double raio, double altura){
        super(raio, altura);
    }
    
    public double calcularGeratriz(){
        return Math.sqrt(Math.pow(raio, 2) + Math.pow(altura, 2));
    }
    @Override
    public double calcularAreLateral(){
        return (Math.PI * raio * calcularGeratriz());
    }
    @Override
    public double calcularAreaTotal(){
        return (Math.PI * raio * (calcularGeratriz() + raio));
    }
    @Override
    public double calcularVolume(){
        return (1.0/3.0 * super.calcularVolume());
    }
}
