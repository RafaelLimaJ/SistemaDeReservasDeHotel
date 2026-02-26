package com.sistemadereservasdehotel.entitys;

public class Hospedes {
    private String nome;
    private String TipoDeQuarto; // Mantido com T maiúsculo (Seu original)
    private int DiasDeEstadia;   // Mantido com D maiúsculo (Seu original)
    private double valorDiaria;  // Atributo obrigatório do projeto

    // 1. Construtor Vazio
    public Hospedes() {}

    // 2. Construtor Completo (Usando as suas variáveis exatas)
    public Hospedes(String nome, String TipoDeQuarto, int DiasDeEstadia, double valorDiaria) {
        this.nome = nome;
        this.TipoDeQuarto = TipoDeQuarto;
        this.DiasDeEstadia = DiasDeEstadia;
        this.valorDiaria = valorDiaria;
    }

    // 3. Método para calcular o valor total (Retorna double como exigido)
    public double calcularValorTotal() {
        return this.DiasDeEstadia * this.valorDiaria;
    }

    // 4. Método toString (Para a listagem)
    @Override
    public String toString() {
        return "Nome: " + this.nome +
                "\nTipo de quarto: " + this.TipoDeQuarto +
                "\nDias de estadia: " + this.DiasDeEstadia +
                "\nValor da diária: R$ " + this.valorDiaria +
                "\nValor Total da reserva: R$ " + calcularValorTotal();
    }

    // ==========================================
    // GETTERS E SETTERS
    // ==========================================

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoDeQuarto() {
        return TipoDeQuarto;
    }

    public void setTipoDeQuarto(String tipoDeQuarto) {
        this.TipoDeQuarto = tipoDeQuarto;
    }

    public int getDiasDeEstadia() {
        return DiasDeEstadia;
    }

    public void setDiasDeEstadia(int diasDeEstadia) {
        this.DiasDeEstadia = diasDeEstadia;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }
}