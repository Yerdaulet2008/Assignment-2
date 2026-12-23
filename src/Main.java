public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2005);

        Song dawn = new Song("Dawn", aru, 185);
        Song river = new Song("River", aru, 204);          // same artist object as dawn
        Song road = new Song("Long Road", steppe, 250);
        Song mine = new Song("Yerdaulet", steppe, 199);    // put your name here

        System.out.println("--- Artists ---");
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Same artist object: " + (dawn.getArtist() == river.getArtist()));

        System.out.println("\n--- Invalid input ---");
        System.out.println(new Artist("  ", null, 1800));
        System.out.println(new Song(null, null, -5));

        Playlist morning = new Playlist("Morning", 10);
        Playlist study = new Playlist("Study", 5);
        morning.add(dawn);
        morning.add(river);
        morning.add(road);
        study.add(dawn);                                   // dawn is shared
        study.add(mine);

        morning.playAll();
        morning.playAll();
        study.playAll();

        dawn.like();
        dawn.like();
        road.like();

        System.out.println("\n--- Reports ---");
        morning.printReport();
        study.printReport();

        System.out.println("\n--- Shared song ---");
        System.out.println("Plays via Morning: " + morning.get(0).getPlays());
        System.out.println("Plays via Study:   " + study.get(0).getPlays());
        System.out.println("Same object: " + (morning.get(0) == study.get(0)));

        System.out.println("\n--- moveUp(2) ---");
        System.out.println("Result: " + morning.moveUp(2));
        morning.printReport();

        System.out.println("\n--- remove(0) ---");
        System.out.println("Removed: " + morning.remove(0));
        morning.printReport();

        System.out.println("\n--- mostPlayed() ---");
        System.out.println(study.mostPlayed());

        System.out.println("\n--- getSongs() returns a copy ---");
        Song[] copy = study.getSongs();
        copy[0] = null;
        System.out.println("copy[0] = " + copy[0]);
        System.out.println("study.get(0) = " + study.get(0));
    }
}
