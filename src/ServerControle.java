import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ServerControle extends UnicastRemoteObject implements Controle {

    private boolean ligado;
    private int volume;
    private int canal;
    private boolean mute;

    public ServerControle() throws RemoteException {
        super();
        this.ligado = false;
        this.volume = 10;
        this.canal = 1;
        this.mute = false;
    }

    public void ligarDesligar() throws RemoteException {
        ligado = !ligado;
        System.out.println("servidor: a TELEVISÃO agora está "+(ligado ? "Ligada" : "Desligada"));
    }

    public void aumentarVolume() throws RemoteException {
        if (ligado && !mute && volume <100) {
            volume++;
        }
        System.out.println("servidor: volume -> " + volume);
    }

    public void diminuirVolume() throws RemoteException {
        if (ligado && !mute && volume > 0){
            volume--;
        }
        System.out.println("servidor: volume -> " + volume);
    }

    public void proximoCanal() throws RemoteException{
        if (ligado){
            canal++;
        }
        System.out.println("Servidor: Canal -> " + canal);
    }

    public void canalAnterior() throws RemoteException{
        if (ligado && canal > 1) {
            canal--;
        }
        System.out.println("Servidor: Canal -> " + canal);
    }

    public void toggleMute() throws RemoteException {
        if (ligado) {
            mute = !mute;
        }
        System.out.println("Servidor: Mute -> " + (mute ? "Ativado" : "Desativado"));
    }

    public String status() throws RemoteException {
        return "Ligado: " + ligado + " | Canal: " + canal + " | Volume: " + volume + " | Mute: " + mute;
    }

    public static void main(String[] args) {
        try {
            ServerControle controle = new ServerControle();
            Naming.rebind("ControleRemoto", controle);
            System.out.println("Servidor pronto! Objeto ControleRemoto registrado.");
        } catch (Exception e) {
            System.out.println("Erro no servidor: " + e);
        }
    }
}
