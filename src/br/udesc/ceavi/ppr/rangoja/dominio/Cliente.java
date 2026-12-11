package br.udesc.ceavi.ppr.rangoja.dominio;

/** Cliente da plataforma. A distância (em km) até o restaurante é usada para validar o raio de entrega. */
public class Cliente {

    private final String nome;
    private final String telefone;
    private final double distanciaKm;

    public Cliente(String nome, String telefone, double distanciaKm) {
        this.nome = nome;
        this.telefone = telefone;
        this.distanciaKm = distanciaKm;
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public double getDistanciaKm() { return distanciaKm; }
}
