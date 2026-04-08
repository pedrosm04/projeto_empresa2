package model;

import javax.swing.JOptionPane;

public class Restaurante extends Empresa {

    private String tipoComida;
    private double PrecoMedio;

    public Restaurante() {
        this("", 0.0, "", "", "", "", "", "");
    }

    public Restaurante(String tipoComida, double PrecoMedio, String nome, String endereco, String cep, String cidade, String estado, String fone) {
        super(nome, endereco, cep, cidade, estado, fone);
        this.tipoComida = tipoComida;
        this.PrecoMedio = PrecoMedio;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public double getPrecoMedio() {
        return PrecoMedio;
    }

    public void setPrecoMedio(double PrecoMedio) {
        this.PrecoMedio = PrecoMedio;
    }

    @Override
    public void leitura() {
        super.leitura();
        setTipoComida(JOptionPane.showInputDialog("Qual tipo de comida do restaurante: "));
        setPrecoMedio(Double.parseDouble(JOptionPane.showInputDialog("Qual o preco medio do restaurante: ")));
    }
    @Override
    public String paraString(){
        return super.paraString() + "\nTipo de comida: " + getTipoComida() +
                "\nPreco Medio: " + getPrecoMedio();
    }
    @Override
    public void imprimir() {
        JOptionPane.showMessageDialog(null, paraString());

    }

}
