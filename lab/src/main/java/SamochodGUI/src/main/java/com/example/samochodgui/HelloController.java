package com.example.samochodgui;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import po.symulator.Pozycja;
import po.symulator.Samochod;
import po.symulator.Silnik;
import po.symulator.SkrzyniaBiegow;
import po.symulator.Sprzeglo;

public class HelloController {
    @FXML private TextField modelTextField;
    @FXML private TextField nrRejestracyjnyTextField;
    @FXML private TextField wagaSamochoduTextField;
    @FXML private TextField predkoscTextField;

    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;

    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;

    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField sprzegloStanTextField;

    @FXML private Pane mapaPane;

    private Samochod samochod;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja pozycja;

    private boolean stanSprzeglaGui = false;
    private int biegGui = 1;
    private int obrotyGui = 0;

    @FXML
    public void initialize() {
        silnik = new Silnik(0, 5500);
        skrzynia = new SkrzyniaBiegow(1, 6);
        sprzeglo = new Sprzeglo();
        pozycja = new Pozycja();
        samochod = new Samochod("KR69420", silnik, skrzynia);

        biegGui = 1;
        obrotyGui = 0;
        stanSprzeglaGui = false;
        refresh();
    }

    private void refresh() {
        nrRejestracyjnyTextField.setText("KR69420");
        modelTextField.setText(skrzynia.getModel() != null ? skrzynia.getModel() : "");
        obrotyTextField.setText(String.valueOf(obrotyGui));
        biegTextField.setText(String.valueOf(biegGui));
        sprzegloStanTextField.setText(stanSprzeglaGui ? "Wciśnięte" : "Zwolnione");
    }

    @FXML
    protected void onWlaczButtonClick() {
        samochod.uruchomSamochod();
        if (obrotyGui == 0) {
            obrotyGui = 800;
        }
        refresh();
    }

    @FXML
    protected void onWylaczButtonClick() {
        samochod.wylaczSamochod();
        obrotyGui = 0;
        refresh();
    }

    @FXML
    protected void onZwiekszBiegClick() {
        skrzynia.zwiekszBieg(stanSprzeglaGui);
        if (stanSprzeglaGui && biegGui < 6) {
            biegGui++;
        }
        refresh();
    }

    @FXML
    protected void onZmniejszBiegClick() {
        skrzynia.zmniejszBieg();
        if (biegGui > 1) {
            biegGui--;
        }
        refresh();
    }

    @FXML
    protected void onZwiekszObrotyClick() {
        if (obrotyGui > 0 && obrotyGui + 500 <= 5500) {
            obrotyGui += 500;
        }
        refresh();
    }

    @FXML
    protected void onZmniejszObrotyClick() {
        if (obrotyGui - 500 >= 800) {
            obrotyGui -= 500;
        }
        refresh();
    }

    @FXML
    protected void onWcisnijSprzegloClick() {
        sprzeglo.wcisnijSprzeglo();
        stanSprzeglaGui = true;
        refresh();
    }

    @FXML
    protected void onZwolnijSprzegloClick() {
        sprzeglo.zwolnijSprzeglo();
        stanSprzeglaGui = false;
        refresh();
    }
}