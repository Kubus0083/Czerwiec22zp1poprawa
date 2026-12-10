package com.example.czerwiec22zp1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Główna aktywność aplikacji "Domek w górach".
 * Aplikacja obsługuje licznik polubień z możliwością dodawania, usuwania,
 * zapisywania stanu oraz resetowania.
 */
public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "DomekPrefs";
    private static final String KEY_LIKES = "likes_count";

    private int polubieniaLicznik = 0;

    private TextView textViewPolubienia;
    private Button buttonPolub;
    private Button buttonUsun;
    private Button buttonZapisz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inicjalizujWidoki();
        wczytajZapisanyStan();
        odswiezLicznik();
        ustawSluchaczeZdarzen();
    }

    /**
     * Inicjalizuje referencje do elementów interfejsu użytkownika.
     */
    private void inicjalizujWidoki() {
        textViewPolubienia = findViewById(R.id.textViewPolubienia);
        buttonPolub = findViewById(R.id.buttonPolub);
        buttonUsun = findViewById(R.id.buttonUsun);
        buttonZapisz = findViewById(R.id.buttonZapisz);
    }

    /**
     * Ustawia słuchacze zdarzeń dla przycisków.
     */
    private void ustawSluchaczeZdarzen() {
        buttonPolub.setOnClickListener(v -> dodajPolubienie());
        buttonUsun.setOnClickListener(v -> usunPolubienie());
        buttonZapisz.setOnClickListener(v -> zapiszStan());

        // Dodatkowa funkcjonalność: Długie przyciśnięcie "USUŃ" resetuje licznik do 0
        buttonUsun.setOnLongClickListener(v -> {
            resetujLicznik();
            return true;
        });
    }

    /**
     * Inkrementuje licznik polubień i aktualizuje widok.
     */
    private void dodajPolubienie() {
        polubieniaLicznik++;
        odswiezLicznik();
    }

    /**
     * Dekrementuje licznik polubień (nie mniej niż 0) i aktualizuje widok.
     */
    private void usunPolubienie() {
        if (polubieniaLicznik > 0) {
            polubieniaLicznik--;
            odswiezLicznik();
        } else {
            Toast.makeText(this, getString(R.string.toast_min_likes), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Dodatkowa funkcjonalność: Resetuje licznik do 0 z powiadomieniem Toast.
     */
    private void resetujLicznik() {
        polubieniaLicznik = 0;
        odswiezLicznik();
        Toast.makeText(this, "Licznik polubień został zresetowany do 0", Toast.LENGTH_SHORT).show();
    }

    /**
     * Aktualizuje tekst wyświetlający liczbę polubień.
     */
    private void odswiezLicznik() {
        String tekst = getString(R.string.likes_count_format, polubieniaLicznik);
        textViewPolubienia.setText(tekst);
    }

    /**
     * Dodatkowa funkcjonalność: Zapisuje stan polubień w SharedPreferences.
     */
    private void zapiszStan() {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt(KEY_LIKES, polubieniaLicznik);
        editor.apply();

        String komunikat = getString(R.string.toast_saved, polubieniaLicznik);
        Toast.makeText(this, komunikat, Toast.LENGTH_SHORT).show();
    }

    /**
     * Dodatkowa funkcjonalność: Wczytuje zapisaną liczbę polubień z SharedPreferences.
     */
    private void wczytajZapisanyStan() {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        polubieniaLicznik = preferences.getInt(KEY_LIKES, 0);
    }
}
