public class TesteLivroDeNotas {
    public static void main(String[] args) {
        LivroDeNotas livro1 = new LivroDeNotas("POO");
       // livro1.setNomeDisciplina = ("POO");
      //  livro1.exibirMensagem ();
        var livro2 = new LivroDeNotas("Engenharia de Software");
        //livro2.setNomeDisciplina = ("Engenharia de Software");
       // livro2.exibirMensagem();

        System.out.println(livro1.getNomeDisciplina());
        System.out.println(livro2.getNomeDisciplina());
    }
}
