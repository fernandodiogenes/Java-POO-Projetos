/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Cubo implements IFiguraGeometrica {
    //Atributos
    private double aresta = 0;
    //Métodos
    public Cubo(){};
    public Cubo(double aresta){
        this.aresta = aresta;
    }

    public double getAresta() {
        return aresta;
    }

    public void setAresta(double aresta) {
        this.aresta = aresta;
    }

    @Override
    public double calcularAreaTotal() {
        return (6.0 * aresta * aresta);
    }

    @Override
    public double calcularVolume() {
        return Math.pow(aresta, 3);
    }
    
    public double calcularAreaLateral(){
        return (4.0 * aresta * aresta);
    }
    
    public double calcularAreaDaFace(){
        return (aresta * aresta);
    }

    @Override
    public String obterTipoFigura() {
        return "Cubo";
    }
    
    
}
