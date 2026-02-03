/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Paralelepipedo implements IFiguraGeometrica {

    private double comprimento;
    private double largura;
    private double altura;

    public Paralelepipedo() {
        this.comprimento = 0;
        this.largura = 0;
        this.altura = 0;
    }

    public Paralelepipedo(double comprimento, double largura, double altura) {
        this.comprimento = comprimento;
        this.largura = largura;
        this.altura = altura;
    }

    public double calcularDiagonal() {
        return Math.sqrt((comprimento * comprimento) + (largura * largura) + (altura * altura));
    }

    @Override
    public double calcularAreaTotal() {
        return 2 * ((comprimento * largura) + (comprimento * altura) + (largura * altura));
    }

    @Override
    public double calcularVolume() {
        return comprimento * largura * altura;
    }

    @Override
    public String obterTipoFigura() {
        return "Paralelepípedo";
    }
}
