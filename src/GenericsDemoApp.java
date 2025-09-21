public class GenericsDemoApp {
    public static void main(String[] args) {
        GenericsContainer<Character> characters = new GenericsContainer();
        GenericsContainer<Location> location = new GenericsContainer();
        GenericsContainer<Episode> episode = new GenericsContainer();


        Character leslie = new Character("Leslie Knope","Parks Department",4567894);
        Location JJsDiner = new Location("JJsDiner",12.47,"Lil Sebastian");
        Episode ronAndTammy = new Episode("Ron and Tammy pt 2", 23, "Some summary of the episode");

        characters.add(leslie);
        location.add(JJsDiner);
        episode.add(ronAndTammy);

        System.out.println(characters);
        System.out.println(location);
        System.out.println(episode);
    }
}
