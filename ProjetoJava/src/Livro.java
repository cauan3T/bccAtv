public class Livro {
    String titulo;
    int numeroPaginas;
    int anoPublicacao;
    double preco;

    void cadastrar() {
        System.out.println("Cadastrando no banco de dados...");
    }

    double calcFrete(String cep) {
        double base = 10.0;
        return base + (numeroPaginas * 0.01);
    }

    void vender() {
        System.out.printf("Vendendo livro por R$ %.2f%n", preco);
    }

    String trocar() {
        return "Livro trocado!";
    }
}
