public class Main {
    public static void main(String[] args) {
        Artist queen = new Artist("Queen", "rock", 1970);
        Artist radiohead = new Artist("Radiohead", "alt rock", 1985);

        Song bohemian = new Song("Bohemian Rhapsody", queen, 354);
        Song karma = new Song("Karma Police", radiohead, 264);
        Song surprises = new Song("No Surprises", radiohead, 229);

        Playlist classics = new Playlist("Classic & Alt", 5);
        System.out.println("Add bohemian: " + classics.add(bohemian));
        System.out.println("Add duplicate: " + classics.add(bohemian));
        System.out.println("Add karma: " + classics.add(karma));
        System.out.println("Add surprises: " + classics.add(surprises));

        bohemian.play();
        bohemian.play();
        bohemian.like();
        karma.play();

        System.out.println("Move surprises up: " + classics.moveUp(2));
        classics.printReport();

        Song mostPlayed = classics.mostPlayed();
        System.out.println("Most played: " + (mostPlayed != null ? mostPlayed.getTitle() : "none"));

        Song[] snapshot = classics.getSongs();
        snapshot[0] = null;
        System.out.println("After mutating getSongs() copy, first song is still: " + classics.get(0).getTitle());

        Song removed = classics.remove(1);
        System.out.println("Removed: " + (removed != null ? removed.getTitle() : "none"));
        classics.printReport();
    }
}