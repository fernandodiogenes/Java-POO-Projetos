/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/** 
 *
 * @author aluno
 */
public class NNatural {
    //atributos
    private long numero = 0;
    //métodos
    public NNatural(){}
    public NNatural(long numero) throws Exception{
        if(numero < 0) throw new Exception("O número não pode ser menor do que 0!");
        this.numero = numero;
    }
    public NNatural(NNatural objeto){
        numero = objeto.numero;  
        
    }

    public long getNumero() {
        return numero;
    }

    public void setNumero(long numero) throws Exception {
        if(numero < 0) throw new Exception("O número não pode ser menor do que 0!");
        this.numero = numero;
    }
    
    public NNatural CalcularFatorial() throws Exception {
        long fat = 1;
        for(long aux = numero; aux > 0; aux--) fat *= aux; //inicialização, condição, decremento
        NNatural resultado = new NNatural(fat);
        return resultado;
    }
    
    public boolean eNumeroPerfeito(){
        int somaDivisor = 0;
        for(int divisor = 1; divisor <= numero/2; divisor++){
            if(numero %divisor == 0) somaDivisor += divisor;
        }
        return(somaDivisor == numero);
    }
    
    public boolean eCapicua(){
        long inverso = 0;
        long original = this.numero;
        while (original > 0){
            long digito = original % 10;
            inverso = inverso * 10 + digito;
            original /= 10;
        }
        return (numero ==inverso);
    }
    
    public boolean eQuadradoPerfeito() {
     long raiz=0;
     raiz = (long) Math.sqrt(numero);
     return (raiz*raiz==numero);
}
    
    public boolean ePrimo() {
    if (numero <= 1) return false;
        for (long i = 2; i <= numero/2; i++) {
        if (numero % i== 0) {
            return false;
        }
    }
        return true;
}
    
    public NNatural calcularMDC(NNatural outro) throws Exception {
    long n1 = this.numero;
    long n2 = outro.getNumero();

    long menorNumero = n1;
    if (n2 < n1) {
        menorNumero = n2;
    }
    for (long i = menorNumero; i>=1; i--) {
        if (n1 % i== 0 && n2 % i==0) {
            return new NNatural(i);
        }
    }
        return new NNatural(1);
}
    
    public NNatural calcularMMC(NNatural outro) throws Exception {
    long n1 = this.numero;
    long n2 = outro.getNumero();

    if (n1==0 || n2==0) {
        return new NNatural(0);
    }

    long produto = n1 * n2;

    long mdc = this.calcularMDC(outro).getNumero();
    long mmc = produto / mdc;

    return new NNatural(mmc);
}
    
    public boolean saoPrimosEntreSi(NNatural outro) throws Exception {
    return (this.calcularMDC(outro).getNumero() == 1);
}
    
    public String calcularBaseDois() {
    if (this.numero == 0) {
        return "0";
    }
    String binario = "";
    long valor = this.numero;

    while (valor>0) {
        long resto = valor%2;
        binario = resto+ binario;
        valor = valor / 2;
    }
    return binario;
}
    
    public String calcularBaseOito() {
    if (this.numero== 0) {
        return "0";
    }

    String oito = "";
    long valor = this.numero;

    while (valor > 0) {
        long resto = valor % 8;
        oito = resto + oito;
        valor = valor / 8;
    }
    return oito;
}
    public String calcularBaseDezesseis() {
    if (this.numero==0) return "0";
    String hex = "";
    long valor = this.numero;
    while (valor>0){
        long resto = valor%16;
        String digito;

        if (resto == 10) digito = "A";
        else if (resto == 11) digito = "B";
        else if (resto==12) digito = "C";
        else if (resto == 13) digito = "D";
        else if (resto ==14) digito = "E";
        else if (resto == 15) digito = "F";
        else digito = String.valueOf(resto);

        hex = digito+ hex;
        valor=valor/16;
    }
    return hex;
}      
}
