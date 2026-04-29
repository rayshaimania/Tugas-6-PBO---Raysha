
public class Toshiba implements Phone {
    private int volume;
    private boolean isPowerOn;

    public Toshiba() {
        this.volume = 50;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Device menyala...");
        System.out.println("Selamat datang di TOSHIBA");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Sayonara...");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume < MAX_VOLUME)
                this.volume += 10;
            System.out.println("Volume Toshiba: " + this.volume);
        } else {
            System.out.println("Nyalakan Toshiba dulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume > MIN_VOLUME)
                this.volume -= 10;
            System.out.println("Volume Toshiba: " + this.volume);
        } else {
            System.out.println("Nyalakan Toshiba dulu!");
        }
    }
}