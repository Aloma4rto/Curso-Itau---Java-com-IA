public class Main {
    public static void main(String[] args) {
        runMusic(new Computer());
        runVideo(new Computer());
    }

    private static void runVideo(VideoPlayer videoPlayer) {
        videoPlayer.playVideo();
    }

    private static void runMusic(MusicPlayer musicPlayer) {
        musicPlayer.playMusic();
    }
}