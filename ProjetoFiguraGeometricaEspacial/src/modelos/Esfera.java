/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Esfera implements IFiguraGeometrica {

    private double raio;

    public Esfera() {
        this.raio = 0;
    }

    public Esfera(double raio) {
        this.raio = raio;
    }

    public double calcularDiametro() {
        return 2 * raio;
    }

    @Override
    public double calcularAreaTotal() {
        return 4 * Math.PI * (raio * raio);
    }

    @Override
    public double calcularVolume() {
        return (4.0 / 3.0) * Math.PI * (raio * raio * raio);
    }

    @Override
    public String obterTipoFigura() {
        return "Esfera";
    }
}
