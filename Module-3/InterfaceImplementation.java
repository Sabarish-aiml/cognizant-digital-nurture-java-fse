public class InterfaceImplementation {
    public static void main(String[] args) {
        guitar g = new guitar();
        piano p = new piano();
        g.play();
        p.play();
    }
}

interface Playable {
    void play();
}

class guitar implements Playable {

    public void play() {
        System.out.println("Playing guitar");
    }

}

class piano implements Playable {
    public void play() {
        System.out.println("Playing piano");
    }
}
