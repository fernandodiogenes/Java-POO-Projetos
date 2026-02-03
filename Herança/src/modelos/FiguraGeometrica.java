/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
abstract public class FiguraGeometrica {
    //Atributos
    protected double raio = 0;
    //Métodos
    public FiguraGeometrica(){
    
}
    public FiguraGeometrica(double raio){
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }
    
    abstract public double calcularAreaTotal();
    abstract public double calcularVolume();
    abstract public String obterTipoFigura();
    }
