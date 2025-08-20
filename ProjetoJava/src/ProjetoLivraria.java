public class ProjetoLivraria {
    public static void main(String[] args) {
        Livro obj1 = new Livro();
        Livro obj2 = new Livro();

        obj1.titulo = "Harry Potter e a Pedra Filosofal";
        obj1.numeroPaginas = 304;
        obj1.anoPublicacao = 1997;
        obj1.preco = 25.90;

        obj2.titulo = "Clean Code";
        obj2.numeroPaginas = 464;
        obj2.anoPublicacao = 2008;
        obj2.preco = 149.90;

        System.out.println("=== OBJ1 ===");
        System.out.println("Título: " + obj1.titulo);
        System.out.println("Número de págs.: " + obj1.numeroPaginas);
        System.out.println("Ano Pub.: " + obj1.anoPublicacao);
        System.out.println("Preço: R$ " + obj1.preco);

        System.out.println("\n=== OBJ2 ===");
        System.out.println("Título: " + obj2.titulo);
        System.out.println("Número de págs.: " + obj2.numeroPaginas);
        System.out.println("Ano Pub.: " + obj2.anoPublicacao);
        System.out.println("Preço: R$ " + obj2.preco);

        obj1.cadastrar();
        double frete1 = obj1.calcFrete("66097-055");
        System.out.printf("Frete (obj1): R$ %.2f%n", frete1);
        obj1.vender();
        System.out.println(obj1.trocar());

        obj2.cadastrar();
        double frete2 = obj2.calcFrete("01001-000");
        System.out.printf("Frete (obj2): R$ %.2f%n", frete2);
        obj2.vender();
        System.out.println(obj2.trocar());
    }
}
