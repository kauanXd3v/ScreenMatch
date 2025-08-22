public class Film {
    String nome;
    String autor;
    int pages;
    int releaseYear;
    String gender;
    boolean plan;
    double price;
    double somaAvaliation;
    double totalAvaliation;
    double mediaAvaliacao;

    void fichaTecnica(){
        System.out.println("Book name: " + nome);
        System.out.println("Autor: " + autor);
        System.out.println("Gender: " + gender);
        System.out.println("Pages: " + pages);
        System.out.println("Price: " + price);
        System.out.println("Release year: " + releaseYear);
    }

    void avaliar(double nota){
         somaAvaliation += nota;
         totalAvaliation++;
    }

    double media(){
        mediaAvaliacao =  somaAvaliation/totalAvaliation ;
        return mediaAvaliacao;
    }


}
