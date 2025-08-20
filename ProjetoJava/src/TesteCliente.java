public class TesteCliente {
    public static void main(String[] args) {
        Livro l = new Livro();
        l.titulo = "O Senhor dos Anéis";
        l.numeroPaginas = 1216;
        l.anoPublicacao = 1954;
        l.preco = 199.90;

        Cliente c = new Cliente();
        c.nome = "Samara";
        c.email = "samara@testezinho.com";
        c.cpf = "123.456.789-00";

        c.comprar(l);
        c.devolver(l);
    }
}
