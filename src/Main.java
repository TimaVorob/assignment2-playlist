public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Stomach book", "noise pop", 2021);
        Artist artist2 = new Artist("Femtanyl", "digital hardcore", 2023);
        Artist me = new Artist("me", "hypothetical", 2026);

        Artist invalidArtist = new Artist("   ", "", 1850);
        Song invalidSong = new Song("", null, -1000000000);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();

        Song s1 = new Song("FUKOUNA GIRL", artist1, 234);
        Song s2 = new Song("Tragedy", artist1, 333);
        Song s3 = new Song("Tima", me, 67);
        Song s4 = new Song("ALL THE TIME", artist2, 158);

        Playlist p1 = new Playlist("Morning", 6);
        Playlist p2 = new Playlist("Evening", 7);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s3);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s3.like();

        System.out.println("=== Reports ===");
        p1.printReport();
        System.out.println();
        p2.printReport();
        System.out.println();

        System.out.println("Shared song plays in Morning: " + p1.get(2).getPlays());
        System.out.println("Shared song plays in Evening: " + p2.get(0).getPlays());
        System.out.println();

        System.out.println("moveUp(2) on Morning: " + p1.moveUp(2));
        System.out.println("Most played in Morning: " + p1.mostPlayed());
        System.out.println("Removed from Morning: " + p1.remove(0));
        System.out.println("Morning after remove:");
        p1.printReport();
        System.out.println();

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("After setting copy[0] = null, p1.get(0) is still: " + p1.get(0));
    }
}