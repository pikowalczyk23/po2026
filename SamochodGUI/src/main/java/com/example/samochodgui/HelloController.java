package com.example.samochodgui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import po.symulator.Pozycja;
import po.symulator.Samochod;
import po.symulator.Silnik;
import po.symulator.SkrzyniaBiegow;
import po.symulator.Sprzeglo;
import po.symulator.SamochodListener;
import javafx.scene.control.ComboBox;

public class HelloController implements SamochodListener{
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
    @FXML private ComboBox<Samochod> carComboBox;

    private ObservableList<Samochod> samochody =
            FXCollections.observableArrayList();

    @Override
    public void update(){
        refresh();
    }

    private Samochod samochod;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja pozycja;

    private boolean stanSprzegla = false;
    private int bieg = 1;
    private int obroty = 0;

    @FXML
    public void initialize() {
        samochody.add(new Samochod("WE 1357A", "Ford", "Focus", new Silnik(0, 6000), new SkrzyniaBiegow(1, 6)));
        samochody.add(new Samochod("KR 5654B", "Toyota", "Corolla", new Silnik(0, 6000), new SkrzyniaBiegow(1, 6)));
        samochody.add(new Samochod("SK 8766D", "Suzuki", "Swift", new Silnik(0, 6500), new SkrzyniaBiegow(1, 5)));
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        //silnik = new Silnik(0, 5500);
        //skrzynia = new SkrzyniaBiegow(1, 6);
        //sprzeglo = new Sprzeglo();
        //pozycja = new Pozycja();
        //samochod = new Samochod("KR11111", "Toyota", "Camry", silnik, skrzynia);

        samochod.addListener(this);


        bieg = 1;
        obroty = 0;
        stanSprzegla = false;
        refresh();
    }

    private void refresh() {

        //speedTextField.setText(String.valueOf(samochod.getPredkosc()));

        biegTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));

        obrotyTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
    }



    @FXML
    protected void onWlaczButtonClick() {
        samochod.uruchomSamochod();
        refresh();
    }

    @FXML
    protected void onWylaczButtonClick() {
        samochod.wylaczSamochod();
        obroty = 0;
        refresh();
    }

    @FXML
    protected void onZwiekszBiegClick() {
        skrzynia.zwiekszBieg(stanSprzegla);
        refresh();
    }

    @FXML
    protected void onZmniejszBiegClick() {
        skrzynia.zmniejszBieg();
        refresh();
    }

    @FXML
    protected void onZwiekszObrotyClick() {
        refresh();
    }

    @FXML
    protected void onZmniejszObrotyClick() {
        refresh();
    }

    @FXML
    protected void onWcisnijSprzegloClick() {
        refresh();
    }

    @FXML
    protected void onZwolnijSprzegloClick() {
        sprzeglo.zwolnijSprzeglo();
        refresh();
    }
    @FXML
    protected void onCarSelect() {
        samochod = carComboBox.getSelectionModel().getSelectedItem();
        if (samochod != null) {
            samochod.addListener(this);
        }
        refresh();
    }

    @FXML
    protected void onDodajNowyClick() {
        Samochod nowy = new Samochod(
                "KR 000" + (samochody.size() + 1),
                "Fiat",
                "Tipo",
                new Silnik(0, 5500),
                new SkrzyniaBiegow(1, 6)
        );
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        onCarSelect();
    }

    @FXML
    protected void onUsunClick() {
        Samochod wybrany = carComboBox.getSelectionModel().getSelectedItem();
        if (wybrany != null) {
            samochody.remove(wybrany);
            onCarSelect();
        }
    }
}