package encapsulamento.controle;
public interface Controlador {
    public abstract void on();
    public abstract void off();
    public abstract void openMenu();
    public abstract void closeMenu();
    public abstract void increaseVolume();
    public abstract void decreaseVolume();
    public abstract void mute();
    public abstract void unmute();
    public abstract void play();
    public abstract void pause();
}
