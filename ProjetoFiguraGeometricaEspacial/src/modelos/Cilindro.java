/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Cilindro implements IFiguraGeometrica {

    protected double raio;
    protected double altura;

    public Cilindro() {
        this.raio = 0;
        this.altura = 0;
    }

    public Cilindro(double raio, double altura) {
        this.raio = raio;
        this.altura = altura;
    }

    public double calcularAreaLateral() {
        return 2 * Math.PI * raio * altura;
    }

    @Override
    public double calcularAreaTotal() {
        return 2 * Math.PI * raio * (altura + raio);
    }

    @Override
    public double calcularVolume() {
        return Math.PI * (raio * raio) * altura;
    }

    @Override
    public String obterTipoFigura() {
        return "Cilindro";
    }
}
