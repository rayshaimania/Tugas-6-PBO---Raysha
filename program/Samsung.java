
public class Samsung implements Phone {
    private int volume;
    private boolean isPowerOn;

    public Samsung() {
        this.volume = 50;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Handphone menyala...");
        System.out.println("Selamat datang di SAMSUNG");
        System.out.println("Android version 13");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Handphone dimatikan");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume == MAX_VOLUME) {
                System.out.println("Volume Full!! (100%)");
            } else {
                this.volume += 10;
                System.out.println("Volume Samsung: " + this.volume);
            }
        } else {
            System.out.println("Nyalakan HP Samsung dulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume == MIN_VOLUME) {
                System.out.println("Volume 0%");
            } else {
                this.volume -= 10;
                System.out.println("Volume Samsung: " + this.volume);
            }
        } else {
            System.out.println("Nyalakan HP Samsung dulu!");
        }
    }
}