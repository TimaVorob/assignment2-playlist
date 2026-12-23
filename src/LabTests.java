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
        check("Artist normal toString", a.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Track 1", a, 185);
        s1.play();
        s1.play();
        s1.like();
        check("Song duration normal", s1.duration().equals("3:05"));
        check("Song likeRate normal", s1.likeRate() == 0.5);

        // Boundary cases
        Artist aBound = new Artist("Old", "jazz", 1900);
        check("Artist debutYear 1900 valid", aBound.getDebutYear() == 1900 && aBound.isActiveIn(1900));

        Playlist pZero = new Playlist("ZeroCap", 0);
        check("Playlist capacity < 1 becomes 1", pZero.getCapacity() == 1);

        Playlist pOver = new Playlist("OverCap", 150);
        check("Playlist capacity > 100 becomes 100", pOver.getCapacity() == 100);

        Artist aBad = new Artist("", null, 2050);
        check("Artist invalid fields",
                aBad.getName().equals("Unknown artist") && aBad.getGenre().equals("other") && aBad.getDebutYear() == 0 && !aBad.isActiveIn(2020));

        Song sBad = new Song("  ", null, 4000);
        check("Song invalid fields",
                sBad.getTitle().equals("Untitled") && sBad.getArtist().getName().equals("Unknown artist") &&
                        sBad.getSeconds() == 0 && sBad.duration().equals("-:--"));

        check("Song like without play fails", !sBad.like());

        Playlist p = new Playlist("Mix", 3);
        p.add(s1);
        check("Playlist rejects duplicate song", !p.add(s1));

        Song s2 = new Song("Track 2", a, 120);
        p.add(s2);
        check("Playlist moveUp swaps elements", p.moveUp(1) && p.get(0) == s2);

        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == s2);

        System.out.println();
        System.out.println("PASS: " + passed + ", FAIL: " + failed);
    }
}