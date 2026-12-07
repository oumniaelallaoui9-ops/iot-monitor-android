
package com.example.iotmonitor;

import android.os.Bundle;
import android.graphics.Color;
import android.util.Log;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private TextView tvTitle, tvStatus, tvTemperature,
            tvHumidity, tvLedStatus, tvAlert, tvLastMeasurement;

    private EditText etThreshold;
    private Button btnSimulate, btnReset;
    private Switch switchLed;

    private Random random = new Random();

    private double currentTemperature = -1;
    private boolean isAlert = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Récupération des composants XML
        tvTitle = findViewById(R.id.tvTitle);
        tvStatus = findViewById(R.id.tvStatus);
        tvTemperature = findViewById(R.id.tvTemperature);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvLedStatus = findViewById(R.id.tvLedStatus);
        tvAlert = findViewById(R.id.tvAlert);
        tvLastMeasurement = findViewById(R.id.tvLastMeasurement);

        etThreshold = findViewById(R.id.etThreshold);

        btnSimulate = findViewById(R.id.btnSimulate);
        btnReset = findViewById(R.id.btnReset);

        switchLed = findViewById(R.id.switchLed);

        // État initial
        tvStatus.setText("État : non connecté");
        tvLedStatus.setText("LED : OFF");
        tvAlert.setText("Aucune alerte");
        tvLastMeasurement.setText("Dernière mesure : aucune");

        updateLedColor();

        switchLed.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {

                tvLedStatus.setText("LED : ACTIVÉE");
                tvLedStatus.setTextColor(Color.GREEN);

                Log.d("IoTMonitor", "La LED est activée");

            } else {

                tvLedStatus.setText("LED : DÉSACTIVÉE");
                tvLedStatus.setTextColor(Color.GRAY);

                Log.d("IoTMonitor", "La LED est désactivée");
            }

            updateLedColor();
        });

        // Bouton générer une mesure
        btnSimulate.setOnClickListener(v -> generateMeasurement());

        // Bouton réinitialiser
        btnReset.setOnClickListener(v -> resetInterface());
    }

    // Génération des mesures aléatoires
    private void generateMeasurement() {

        currentTemperature = 20 + random.nextDouble() * 15;

        int humidity = 30 + random.nextInt(51);

        tvTemperature.setText(String.format(
                Locale.getDefault(),
                "Température : %.1f °C",
                currentTemperature
        ));

        tvHumidity.setText("Humidité : " + humidity + " %");

        tvStatus.setText("État : mesure simulée");
        tvStatus.setTextColor(Color.BLUE);

        // Date et heure de la dernière mesure
        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());

        String dateHeure = dateFormat.format(new Date());

        tvLastMeasurement.setText("Dernière mesure : " + dateHeure);

        // Vérification du seuil
        checkTemperatureThreshold();

        Log.d("IoTMonitor", "Nouvelle mesure générée");
        Log.d("IoTMonitor", "Température : " + currentTemperature + " °C");
        Log.d("IoTMonitor", "Humidité : " + humidity + " %");
    }

    // Vérification du seuil de température
    private void checkTemperatureThreshold() {

        String thresholdText = etThreshold.getText().toString().trim();

        if (thresholdText.isEmpty()) {

            tvAlert.setText("Veuillez saisir un seuil");
            tvAlert.setTextColor(Color.GRAY);

            isAlert = false;
            updateLedColor();

            return;
        }

        try {

            double threshold = Double.parseDouble(
                    thresholdText.replace(',', '.')
            );

            if (currentTemperature >= threshold) {

                isAlert = true;

                tvAlert.setText("ALERTE : température élevée !");
                tvAlert.setTextColor(Color.RED);

                Log.d("IoTMonitor", "Alerte : température élevée");

            } else {

                isAlert = false;

                tvAlert.setText("Température normale");
                tvAlert.setTextColor(Color.GREEN);

                Log.d("IoTMonitor", "Température normale");
            }

        } catch (NumberFormatException e) {

            isAlert = false;

            tvAlert.setText("Seuil invalide");
            tvAlert.setTextColor(Color.RED);

            Log.e("IoTMonitor", "Erreur : seuil invalide");
        }

        updateLedColor();
    }

    // Mise à jour de la couleur de la LED
    private void updateLedColor() {

        if (!switchLed.isChecked()) {

            tvLedStatus.setTextColor(Color.GRAY);

        } else if (isAlert) {

            tvLedStatus.setTextColor(Color.RED);

        } else {

            tvLedStatus.setTextColor(Color.GREEN);
        }
    }

    // Réinitialisation de l'interface
    private void resetInterface() {

        tvStatus.setText("État : non connecté");
        tvStatus.setTextColor(Color.BLACK);

        tvTemperature.setText("Température : -- °C");
        tvHumidity.setText("Humidité : -- %");

        tvAlert.setText("Aucune alerte");
        tvAlert.setTextColor(Color.BLACK);

        tvLastMeasurement.setText("Dernière mesure : aucune");

        switchLed.setChecked(false);

        tvLedStatus.setText("LED : OFF");
        tvLedStatus.setTextColor(Color.GRAY);

        etThreshold.setText("");

        currentTemperature = -1;
        isAlert = false;

        Log.d("IoTMonitor", "Interface réinitialisée");
    }
}
