package po.symulator;

public class Sprzeglo extends Komponent{
    boolean stanSprzegla; //true - wcisniete, false - puszczone

    public void wcisnijSprzeglo(){
        if(stanSprzegla==false) {
            stanSprzegla = true;
        }
    }
    public void zwolnijSprzeglo(){
        if(stanSprzegla==true) {
            stanSprzegla = false;
        }
    }
}
