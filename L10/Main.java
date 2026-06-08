public class Main {

    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa(
                "João",
                20,
                "123.456.789-00",
                "joao@email.com"
        );

        Carro carro = new Carro(
                "Toyota",
                "Corolla",
                2024
        );

        pessoa.falar();
        pessoa.andar();

        carro.acelerar();
        carro.frear();
    }
}