package po.symulator;

import po.symulator.SkrzyniaBiegow;

import java.util.ArrayList;
import java.util.List;

public class Samochod {
    String nrRejest;
    String marka;
    String model;
    Silnik silnik;
    SkrzyniaBiegow skrzynia;

    public void uruchomSamochod(){
        silnik.uruchomSilnik();
        notifyListeners();
    }
    public void wylaczSamochod(){
        silnik.zatrzymajSilnik();
        notifyListeners();
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Samochod(String nrRejest, String marka, String model, Silnik silnik, SkrzyniaBiegow skrzynia){
        this.silnik=silnik;
        this.skrzynia=skrzynia;
        this.nrRejest=nrRejest;
        this.marka=marka;
        this.model=model;
    }
    //Do interfejsu SamochodListener:
    private final List<SamochodListener> listeners=new ArrayList<>();

    public void addListener(SamochodListener l){
        listeners.add(l);
    }
    public void removeListener(SamochodListener l){
        listeners.remove(l);
    }
    private void notifyListeners(){
        for (SamochodListener l : listeners){
            l.update();
        }
    }

    public static void main(String[] args) {
        Samochod s = new Samochod("KR69420", "Toyota", "Camry", new Silnik(0, 5500), new SkrzyniaBiegow(1, 6));
    }
}
