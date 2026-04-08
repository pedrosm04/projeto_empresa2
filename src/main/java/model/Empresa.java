package model;

import javax.swing.JOptionPane;

public class Empresa {

    private String nome;
    private String endereco;
    private String cep;
    private String cidade;
    private String estado;
    private String fone;

    public Empresa() {
        this("", "", "", "", "", "");
    }

    public Empresa(String nome, String endereco, String cep, String cidade, String estado, String fone) {
        this.nome = nome;
        this.endereco = endereco;
        this.cep = cep;
        this.cidade = cidade;
        this.estado = estado;
        this.fone = fone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFone() {
        return fone;
    }

    public void setFone(String fone) {
        this.fone = fone;
    }

    public void leitura() {
        setNome(JOptionPane.showInputDialog("Digite o nome da empresa: "));
        setEndereco(JOptionPane.showInputDialog("Digite o endereco da empresa: "));
        setCidade(JOptionPane.showInputDialog("Digite o cidade da empresa: "));
        setCep(JOptionPane.showInputDialog("Digite o cep da empresa: "));
        setEstado(JOptionPane.showInputDialog("Digite o estado da empresa: "));
        setFone(JOptionPane.showInputDialog("Digite o telefone da empresa: "));
    }

    public String paraString() {
        return "Nome: " + getNome()
                + "\nEndereço: " + getEndereco()
                + "\nCidade: " + getCidade()
                + "\nCep: " + getCep()
                + "\nEstado: " + getEstado()
                + "\nFone: " + getFone();
    
    }
    

    public void imprimir() {
        System.out.println(paraString());

    }

}

