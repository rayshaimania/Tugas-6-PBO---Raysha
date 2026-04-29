
public class MacBook implements Phone {
    private int volume;
    private boolean isPowerOn;

    public MacBook() {
        this.volume = 50;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("MacBook menyala...");
        System.out.println("Hello, welcome to macOS");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("MacBook sedang dimatikan...");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume < MAX_VOLUME) {
                this.volume += 10;
                System.out.println("MacBook Volume: " + this.volume);
            } else {
                System.out.println("Volume Full!! (100%)");
            }
        } else {
            System.out.println("MacBook mati, tidak bisa atur volume!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume > MIN_VOLUME) {
                this.volume -= 10;
                System.out.println("MacBook Volume: " + this.volume);
            } else {
                System.out.println("Volume 0%");
            }
        } else {
            System.out.println("MacBook mati, tidak bisa atur volume!");
        }
    }
}