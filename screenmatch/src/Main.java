public class Main {
    public static void main(String[] args) {
        Film myfilm = new Film();

        myfilm.nome = "The Da vinci code";
        myfilm.autor = "Dan Brown";
        myfilm.gender = "Romance";
        myfilm.plan = false;
        myfilm.pages = 464;
        myfilm.price = 34.99;
        myfilm.releaseYear = 2012;

        myfilm.fichaTecnica();

        myfilm.avaliar(10);
        myfilm.avaliar(9);
        myfilm.avaliar(10);
        myfilm.avaliar(7);

        System.out.println(myfilm.somaAvaliation);
        System.out.println(myfilm.totalAvaliation);
        System.out.println(myfilm.media());






    }


}
