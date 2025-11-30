public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.addsong("Heaven Sent");
        playlist.addsong("her");
        playlist.addsong("Flatline");
        playlist.addsong("About you");
        playlist.addsong("Golden Hour");

        playlist.displayPlaylist();
    }
}
