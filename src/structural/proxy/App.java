package structural.proxy;

public class App {
    private static final MoviePlayerProxy moviePlayerProxy = new MoviePlayerProxy();

    static void main(String[] args) {
        goToMovieLibrary();
        goToFavoriteMovies();
    }

    private static void goToMovieLibrary() {
        System.out.println("Loading movie library...");
        moviePlayerProxy.playMedia();
    }

    private static void goToFavoriteMovies() {
        System.out.println("Loading favorite movies...");
        moviePlayerProxy.playMedia();
    }
}
