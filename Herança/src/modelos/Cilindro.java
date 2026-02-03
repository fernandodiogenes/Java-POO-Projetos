/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Cilindro extends FiguraGeometrica {
    //Atributos
    protected double altura = 0;
    //Métodos
    public Cilindro(){}
    public Cilindro(double raio, double altura){
        super(raio);
        this.altura = altura;
    }
    @Override
    public double calcularAreaTotal(){
        return(2.0 * Math.PI * raio * (altura + raio));
    }
    @Override
    public double calcularVolume(){
        return(Math.PI * raio * raio * altura);
    }
    @Override
    public String obterTipoFigura(){
        return ("CILINDRO");
    }
}
