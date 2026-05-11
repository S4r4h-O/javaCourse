public class NextMain {

  static void main(String[] args) {

    Movie movie = Movie.getMovie("A", "Jaws");
    movie.watchMovie();

    Adventure jaws = (Adventure) Movie.getMovie("A", "Jaws");
    jaws.watchAdventure();

    Object comedy = Movie.getMovie("C", "Airplane");
    Comedy comedyMovie = (Comedy) comedy;
    comedyMovie.watchComedy();

    var airplane = Movie.getMovie("C", "Airplane");
    airplane.watchMovie();

    var plane = new Comedy("Airplane");
    plane.watchComedy();

    Object unknownObject = Movie.getMovie("Jaws", "Jaws");
    if (unknownObject.getClass().getSimpleName().equals("Comedy")) {
      Comedy c = (Comedy) unknownObject;
      c.watchComedy();
    } else if (unknownObject instanceof Adventure) {
      ((Adventure) unknownObject).watchAdventure();
    } else if (unknownObject instanceof ScienceFiction syfy) {
      syfy.watchScienceFiction();
    }
  }
}
