public class LivroDeNotas {
    private  String nomeDisciplina;

    LivroDeNotas(String n){
        setNomeDisciplina(n);;
    }

    //setter
    public void setNomeDisciplina (String n){
        if(n.length() >= 5)
            nomeDisciplina = n;
    }

    //getter
    public String getNomeDisciplina(){
        return nomeDisciplina;
    }

    void  exibirMensagem() {
       // System.out.println("Bem-vindo ao livro de notas de " + nomeDisciplina);
        System.out.printf("Bem-vindo ao livro de notas de %s\n", nomeDisciplina);
    }
}