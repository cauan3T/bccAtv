public class Cliente {
    String nome;
    String email;
    String cpf;

    void comprar(Livro livro) {
        System.out.println(nome + " comprou: " + livro.titulo);
    }

    void devolver(Livro livro) {
        System.out.println(nome + " devolveu: " + livro.titulo);
    }
}
