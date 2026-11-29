
package com.example.iotmonitor;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Switch;
import android.graphics.Color;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants
    TextView tvTitle, tvStatus, tvTemperature;
    TextView tvHumidity, tvLedStatus, tvAlert;
    TextView tvLastMeasurement;

    EditText etThreshold;

    Switch switchLed;

    Button btnSimulate, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Liaison des composants XML et Java
        tvTitle = findViewById(R.id.tvTitle);
        tvStatus = findViewById(R.id.tvStatus);
        tvTemperature = findViewById(R.id.tvTemperature);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvLedStatus = findViewById(R.id.tvLedStatus);
        tvAlert = findViewById(R.id.tvAlert);
        tvLastMeasurement = findViewById(R.id.tvLastMeasurement);

        etThreshold = findViewById(R.id.etThreshold);

        switchLed = findViewById(R.id.switchLed);

        btnSimulate = findViewById(R.id.btnSimulate);
        btnReset = findViewById(R.id.btnReset);

        // Gestion des marges système
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        // Génération d'une mesure simulée
        btnSimulate.setOnClickListener(v -> {

            Random random = new Random();

            double temperature = 20 + random.nextDouble() * 15;
            int humidite = 30 + random.nextInt(51);

            // Affichage de la température
            tvTemperature.setText(String.format(
                    Locale.FRANCE,
                    "Température : %.1f °C",
                    temperature
            ));

            // Affichage de l'humidité
            tvHumidity.setText("Humidité : " + humidite + " %");

            tvStatus.setText("État : mesure simulée");

            // Affichage de l'heure de dernière mesure
            String heure = new SimpleDateFormat(
                    "HH:mm:ss",
                    Locale.FRANCE
            ).format(new Date());

            tvLastMeasurement.setText(
                    "Dernière mesure : " + heure
            );

            // Gestion du seuil d'alerte
            String seuilTexte = etThreshold.getText()
                    .toString().trim();

            if (seuilTexte.isEmpty()) {

                tvAlert.setText("Seuil invalide");
                tvAlert.setTextColor(Color.parseColor("#FF9800"));

            } else {

                try {

                    double seuil = Double.parseDouble(
                            seuilTexte.replace(",", "."));

                    if (temperature >= seuil) {

                        tvAlert.setText(
                                "Alerte : température élevée");

                        tvAlert.setTextColor(Color.RED);

                    } else {

                        tvAlert.setText("Température normale");

                        tvAlert.setTextColor(
                                Color.parseColor("#4CAF50"));
                    }

                } catch (NumberFormatException e) {

                    tvAlert.setText("Seuil invalide");

                    tvAlert.setTextColor(
                            Color.parseColor("#FF9800"));
                }
            }

            Log.d("IoTMonitor",
                    "Mesure générée : " + temperature
                            + " °C, " + humidite + " %");
        });

        // Contrôle de la LED
        switchLed.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        tvLedStatus.setText("LED : ON");

                        tvLedStatus.setTextColor(
                                Color.parseColor("#4CAF50"));

                        Log.d("IoTMonitor", "LED activée");

                    } else {

                        tvLedStatus.setText("LED : OFF");

                        tvLedStatus.setTextColor(Color.GRAY);

                        Log.d("IoTMonitor", "LED désactivée");
                    }
                });

        // Réinitialisation de l'application
        btnReset.setOnClickListener(v -> {

            tvTemperature.setText("Température : -- °C");

            tvHumidity.setText("Humidité : -- %");

            tvStatus.setText("État : non connecté");

            tvLastMeasurement.setText(
                    "Dernière mesure : --:--:--");

            tvAlert.setText("Alerte : aucune");

            tvAlert.setTextColor(Color.BLACK);

            etThreshold.setText("");

            switchLed.setChecked(false);

            Log.d("IoTMonitor", "Interface réinitialisée");
        });
    }
}
