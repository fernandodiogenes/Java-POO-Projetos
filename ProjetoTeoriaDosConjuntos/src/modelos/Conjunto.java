/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author aluno
 */
public class Conjunto {
    //Atributos
    private int tamanho = 0;
    private int indiceDeUso = 0;
    private int[] array;
    //Métodos
    public Conjunto(int tamanho) throws Exception {
        if(tamanho<0) throw new Exception("O tamanho não pode ser menor que 0!");
        array = new int [tamanho];
        this.tamanho = tamanho;
        indiceDeUso = 0;
}

    public int getTamanho() {
        return tamanho;
    }

    public int getIndiceDeUso() {
        return indiceDeUso;
    }
    
    public void incluir(int elemento) throws Exception {
        if(tamanho == indiceDeUso) throw new Exception("O conjunto está cheio!");
        if(buscar(elemento)) throw new Exception("O elemento já existe!");
        array[indiceDeUso] = elemento;
        indiceDeUso++;
    }
    private boolean buscar(int elemento){
        for(int pos = 0; pos < indiceDeUso; pos ++){
            if(array[pos] == elemento) return true;
        }
        return false;
    }
    
    public String obterDadosDoArray(){
        String str = "";
        for(int pos = 0; pos < indiceDeUso; pos++){
            str += array[pos] + " | ";
        }
        return str;
    }
    
    public Conjunto gerarUniao(Conjunto obj) throws Exception{
        int tam = this.indiceDeUso + obj.indiceDeUso;
        Conjunto aux = new Conjunto(tam);
        for(int pos = 0; pos < this.indiceDeUso; pos++){
            aux.array[pos] = this.array[pos];
        }
        aux.indiceDeUso = this.indiceDeUso;
        for(int pos = 0; pos < obj.indiceDeUso; pos++){
            try{
                aux.incluir(obj.array[pos]);
            } catch (Exception e){
            }
        }
        return aux;
    }
    
    public Conjunto gerarInterseccao(Conjunto obj) throws Exception{
        int tam = this.indiceDeUso;
        if(tam > obj.indiceDeUso) tam = obj.indiceDeUso;
        Conjunto aux = new Conjunto(tamanho);
        for(int pos = 0; pos <indiceDeUso; pos++){
            if(obj.buscar(array[pos])){
                aux.array[aux.indiceDeUso] = array[pos];
                aux.indiceDeUso++;
            }
        }
        return aux;
    }
}