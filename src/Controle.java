import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Controle extends Remote {
    public void ligarDesligar() throws RemoteException;
    public void aumentarVolume() throws RemoteException;
    public void diminuirVolume() throws RemoteException;
    public void proximoCanal() throws RemoteException;
    public void canalAnterior() throws RemoteException;
    public void toggleMute() throws RemoteException;
    public String status() throws RemoteException;
}
