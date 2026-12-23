public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        Song s = new Song("Dawn", a, 185);
        Song t = new Song("River", a, 204);

        // normal
        check("artist toString", a.toString().equals("Aru Nova (pop, since 2018)"));
        check("duration 185 is 3:05", s.duration().equals("3:05"));
        Playlist p = new Playlist("Test", 2);
        check("add works", p.add(s) && p.getCount() == 1);
        s.play();
        s.play();
        check("like after play", s.like());
        check("likeRate is 0.5", s.likeRate() == 0.5);

        // boundary
        check("year 1900 is kept", new Artist("A", "g", 1900).getDebutYear() == 1900);
        check("year 2027 is unknown", new Artist("A", "g", 2027).getDebutYear() == 0);
        check("3600 seconds is kept", new Song("x", a, 3600).getSeconds() == 3600);
        check("3601 seconds is unknown", new Song("x", a, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1", new Playlist("x", 0).getCapacity() == 1);
        check("capacity 101 becomes 100", new Playlist("x", 101).getCapacity() == 100);
        p.add(t);
        check("add to full playlist", !p.add(new Song("y", a, 10)));

        // invalid
        check("blank artist name", new Artist(" ", "g", 2000).getName().equals("Unknown artist"));
        check("null artist", new Song("x", null, 10).getArtist().getName().equals("Unknown artist"));
        check("like without play", !t.like() && t.getLikes() == 0);
        check("add null", !new Playlist("x", 3).add(null));
        Playlist d = new Playlist("x", 3);
        d.add(s);
        check("add duplicate", !d.add(s) && d.getCount() == 1);
        check("remove bad index", p.remove(-1) == null && p.getCount() == 2);
        check("moveUp(0)", !p.moveUp(0) && p.get(0) == s);

        // copy and order
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == s);
        p.remove(0);
        check("remove shifts songs left", p.get(0) == t && p.get(1) == null);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
