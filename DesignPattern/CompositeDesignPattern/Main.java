package DesignPattern.CompositeDesignPattern;

public class Main {

    public static void main(String[] args) {

        Dir movies = new Dir("movies");
        File border = new File("border");
        File diwaar = new File("diwwar");

        Dir comedyMovies = new Dir("Comedy Movies");
        File welcome = new File("welcome");
        File hulchul = new File("hulchul");

        movies.addFileSystem(border);
        movies.addFileSystem(diwaar);

        comedyMovies.addFileSystem(welcome);
        comedyMovies.addFileSystem(hulchul);

        movies.addFileSystem(comedyMovies);

        movies.ls();
    }
}
