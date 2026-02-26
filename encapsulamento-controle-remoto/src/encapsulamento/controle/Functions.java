package encapsulamento.controle;

public class Functions implements Controlador {
    //atributos
    private  int volume;
   private boolean on;
   private boolean play;
   //metodos especiais

    public Functions(boolean off, boolean on, int volume) {
        this.play = true;
        this.on = true;
        this.volume = volume;


    }
    //construtor vazio
    public Functions() {
        this(false, false, 50);
    }

    public boolean isPlay() {
        return play;
    }

    public boolean isOn() {
        return on;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {

        this.volume = volume;
           }

    public void setOn(boolean on) {
        this.on = on;
    }

    public void setPlay(boolean play) {
        this.play = play;
    }

    @Override
    public void on() {
        this.setOn(true);
    }

    @Override
    public void off() {
        this.setOn(false);
    }

    @Override
    public void openMenu() {
        System.out.println("-----MENU-----");
        System.out.println("is On? " + this.isOn());
        System.out.println("is playing? " + this.isPlay());
        System.out.print("Volume: " + this.getVolume());
        for (int i = 1; i <= this.getVolume(); i+=10){
            System.out.print("|");
        }
    }

    @Override
    public void closeMenu() {
        System.out.println();
        System.out.println("Fechando menu...");
    }

    @Override
    public void increaseVolume() {
        if (this.isOn()) {
            this.setVolume(this.getVolume()+5);
        }
    }

    @Override
    public void decreaseVolume() {
        if (this.isOn()) {
            this.setVolume(this.getVolume()-5);
        }
    }

    @Override
    public void mute() {
        if (this.isOn() && this.getVolume() > 0) {
            this.setVolume(0);
        }
    }

    @Override
    public void unmute() {
        if (this.isOn() && this.getVolume() == 0) {
            this.setVolume(50);
        }
    }

    @Override
    public void play() {
        if (this.isOn() && !(this.isOn())){
            this.setOn(true);
        }
    }

    @Override
    public void pause() {
        if (this.isOn() && this.isPlay()){
            this.setPlay(false);
        }
    }
}
