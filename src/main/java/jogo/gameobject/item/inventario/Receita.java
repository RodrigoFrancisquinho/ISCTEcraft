package jogo.gameobject.item.inventario;

//
public class Receita {
    private String nome;
    private byte inputID;
    private int custo;
    private byte input2;
    private int custo2;
    private byte outputID;
    private int quantidade;

    public Receita(String nome, byte input, int custo,byte input2, int custo2, byte output, int qtd) {
        this.nome = nome;
        this.inputID = input;
        this.custo = custo;
        this.input2 = input2;
        this.custo2 = custo2;
        this.outputID = output;
        this.quantidade = qtd;
    }

    public byte getInput2() {
        return input2;
    }

    public void setInput2(byte input2) {
        this.input2 = input2;
    }

    public int getCusto2() {
        return custo2;
    }

    public void setCusto2(int custo2) {
        this.custo2 = custo2;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public byte getInputID() {
        return inputID;
    }

    public void setInputID(byte inputID) {
        this.inputID = inputID;
    }

    public int getCusto() {
        return custo;
    }

    public void setCusto(int custo) {
        this.custo = custo;
    }

    public byte getOutputID() {
        return outputID;
    }

    public void setOutputID(byte outputID) {
        this.outputID = outputID;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
