public class Carro {

    private String marca;
    private String modelo;
    private int ano;

    public Carro() {
    }

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void acelerar() {
        System.out.println(modelo + " está acelerando.");
    }

    public void frear() {
        System.out.println(modelo + " está freando.");
    }
}