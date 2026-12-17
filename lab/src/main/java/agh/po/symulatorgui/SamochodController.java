package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import agh.po.symulator.SamochodListener;
import javafx.application.Platform;

public class SamochodController implements SamochodListener {
    // ===== Kontrolki z FXML (nazwy muszą być identyczne jak fx:id) =====
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button removeCarButton;

    // Samochód
    @FXML private TextField modelTextField;
    @FXML private TextField plateTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private Label stateLabel;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // Skrzynia biegów
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // Silnik
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button gasUpButton;
    @FXML private Button gasDownButton;

    // Sprzęgło
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private Label clutchStateLabel;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    // Mapa
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    // ===== Model =====
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;
    // ===== Obserwator =====
    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }
    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) {
            samochod.removeListener(this);
        }
        samochod = nowy;
        if (samochod != null) {
            samochod.addListener(this);
        }
        refresh();
    }
    @FXML
    public void initialize() {
        samochody.add(stworzSamochod("KR 12345", "Fiat", 180, "Fiat", "1.2", 6000, "Fiat", "M5", 5));
        samochody.add(stworzSamochod("KR 67890", "Audi", 240, "Audi", "TFSI", 7000, "Audi", "S-tronic", 6));

        carComboBox.setItems(samochody);


        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        mapPane.setOnMouseClicked(event -> {
            if (samochod != null) {
                Pozycja cel = new Pozycja(event.getX(), event.getY());
                samochod.jedzDo(cel);
            }
        });
    }

    // Każdy samochód dostaje własne komponenty; skrzynia i samochód dzielą to samo sprzęgło
    private Samochod stworzSamochod(String nrRejest, String model, double predkoscMax,
                                    String silnikProducent, String silnikModel, int maxObroty,
                                    String skrzyniaProducent, String skrzyniaModel, int iloscBiegow) {
        Sprzeglo sprzeglo = new Sprzeglo("Valeo", "Standard");
        Silnik silnik = new Silnik(silnikProducent, silnikModel, maxObroty);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(skrzyniaProducent, skrzyniaModel, iloscBiegow, sprzeglo);
        return new Samochod(nrRejest, model, predkoscMax, silnik, skrzynia, sprzeglo, new Pozycja());
    }

    // ===== Akcje =====
    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGasUpButton() {
        if (samochod == null) return;
        samochod.zwiekszObroty();
    }

    @FXML
    private void onGasDownButton() {
        if (samochod == null) return;
        samochod.zmniejszObroty();
    }

    @FXML
    private void onClutchPressButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onClutchReleaseButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    // Zadanie dodatkowe: usuwanie wybranego samochodu
    @FXML
    private void onRemoveCarButton() {
        Samochod wybrany = carComboBox.getSelectionModel().getSelectedItem();
        if (wybrany == null) {
            return;
        }
        samochody.remove(wybrany);
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }

    // ===== Widok =====
    private void refresh() {
        if (samochod == null) {
            carImageView.setVisible(false);
            return;
        }
        carImageView.setVisible(true);

        Silnik silnik = samochod.getSilnik();
        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        Sprzeglo sprzeglo = samochod.getSprzeglo();

        modelTextField.setText(samochod.getModel());
        plateTextField.setText(samochod.getNrRejest());
        speedTextField.setText(String.valueOf(samochod.getPredkosc()));
        stateLabel.setText(samochod.isWlaczony() ? "Włączony" : "Wyłączony");

        double waga = silnik.getWaga() + skrzynia.getWaga() + sprzeglo.getWaga();
        weightTextField.setText(String.valueOf(waga));

        gearTextField.setText(String.valueOf(skrzynia.getAktBieg()));
        rpmTextField.setText(String.valueOf(silnik.getObroty()));
        clutchStateLabel.setText(sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        pokazKomponent(skrzynia, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        pokazKomponent(silnik, engineNameTextField, enginePriceTextField, engineWeightTextField);
        pokazKomponent(sprzeglo, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);

        carImageView.setTranslateX(samochod.getAktPozycja().getX());
        carImageView.setTranslateY(samochod.getAktPozycja().getY());
    }

    // Wspólny kod dla silnika, skrzyni i sprzęgła (pola odziedziczone z Komponent)
    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga) {
        nazwa.setText(k.getNazwa());
        cena.setText(String.valueOf(k.getCena()));
        waga.setText(String.valueOf(k.getWaga()));
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}