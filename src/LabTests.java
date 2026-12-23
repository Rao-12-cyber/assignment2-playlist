public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }
    public static void main(String[] args) {
        Artist batan = new Artist( "Queen", "pop-music", 1985);
        check("Artist normal name , trim and year", batan.getName().equals("Queen") && batan.getDebutYear() == 1985 && batan.isActiveIn(2000));

        Song VAQAR = new Song ( "Boheiman Rhapsody", batan, 200 );
        VAQAR.play();
        VAQAR.play();
        boolean firstLike = VAQAR.like();
        check("Normal song title, seconds", VAQAR.getPlays() == 2 && VAQAR.getLikes() == 1 && firstLike && VAQAR.duration().equals("3:20"));

        Playlist band = new Playlist("Classic", 5);
        check("Normal capacity", band.add(VAQAR) && band.getCount() == 1 && band.get(0) == VAQAR);

        Artist aEdge = new Artist("Edge", "pop", 1900);
        check("Artist debutYear=1900 valid", aEdge.getDebutYear() == 1900 && aEdge.isActiveIn(1900));

        Playlist pClampLow = new Playlist("Tiny", 0);
        Playlist pClampHigh = new Playlist("Huge", 999);
        check("Playlist capacity clamped 1..100",
                pClampLow.getCapacity() == 1 && pClampHigh.getCapacity() == 100);

        Song sZeroPlay = new Song("Unplayed", batan, 120);
        check("Song likeRate 0.0 when plays=0",
                sZeroPlay.likeRate() == 0.0 && !sZeroPlay.like());

        // 3. Invalid cases
        Artist aBad = new Artist("   ", "", 3000);
        check("Artist defaults on blank/invalid",
                aBad.getName().equals("Unknown artist") && aBad.getGenre().equals("other") && aBad.getDebutYear() == 0);

        Song sBad = new Song(null, null, -5);
        check("Song defaults on null/invalid duration",
                sBad.getTitle().equals("Untitled") && sBad.getArtist().getName().equals("Unknown artist") && sBad.duration().equals("-:--"));

        check("Playlist rejects null, duplicate, bad remove",
                !band.add(null) && !band.add(VAQAR) && band.remove(99) == null && band.get(-1) == null);

        // 4. Defensive copy check for getSongs()
        Song s2 = new Song("No Surprises", batan, 229);
        band.add(s2);
        Song[] copy = band.getSongs();
        copy[0] = null;
        check("getSongs() returns defensive copy",
                copy.length == 2 && band.get(0) == VAQAR && band.getCount() == 2);

        System.out.println("Passed: " + passed + ", Failed: " + failed);

}


}
