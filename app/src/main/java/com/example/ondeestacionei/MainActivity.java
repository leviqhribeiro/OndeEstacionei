package com.example.ondeestacionei;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    double latitude = 0.0;
    double longitude = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnMapa = findViewById(R.id.btnMapa);
        TextView txtStatus = findViewById(R.id.txtStatus);

        LocationManager locationManager =
                (LocationManager) getSystemService(LOCATION_SERVICE);

        btnSalvar.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Salvar localização")
                    .setMessage("Deseja salvar este local como posição do carro?")
                    .setPositiveButton("Sim", (dialog, which) -> {

                        if (ActivityCompat.checkSelfPermission(this,
                                Manifest.permission.ACCESS_FINE_LOCATION)
                                != PackageManager.PERMISSION_GRANTED) {

                            ActivityCompat.requestPermissions(
                                    this,
                                    new String[]{
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                    },
                                    1);

                            return;
                        }

                        Location location =
                                locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);

                        if (location != null) {

                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            try {

                                Geocoder geocoder =
                                        new Geocoder(this, Locale.getDefault());

                                List<Address> addresses =
                                        geocoder.getFromLocation(latitude, longitude, 1);

                                if (addresses != null && !addresses.isEmpty()) {

                                    Address endereco = addresses.get(0);

                                    String rua = endereco.getThoroughfare();
                                    String cidade = endereco.getLocality();
                                    String estado = endereco.getAdminArea();

                                    String texto = "Carro estacionado em:\n\n";

                                    if (rua != null)
                                        texto += rua + "\n";

                                    if (cidade != null)
                                        texto += cidade;

                                    if (estado != null)
                                        texto += " - " + estado;

                                    texto += "\n\nCoordenadas:\n" +
                                            latitude + ", " + longitude;

                                    txtStatus.setText(texto);

                                } else {

                                    txtStatus.setText("Coordenadas:\n" + latitude + ", " + longitude
                                    );
                                }

                            } catch (Exception e) {

                                txtStatus.setText(
                                        "Coordenadas:\n" + latitude + ", " + longitude);
                            }

                        } else {

                            txtStatus.setText("GPS não encontrado");
                        }

                    })
                    .setNegativeButton("Cancelar", null)
                    .show();

        });

        btnMapa.setOnClickListener(v -> {

            if(latitude == 0.0 && longitude == 0.0){
                txtStatus.setText("Salve a localização primeiro");
                return;
            }

            Uri uri = Uri.parse("geo:" + latitude + "," + longitude +
                    "?q=" + latitude + "," + longitude);

            Intent intent = new Intent(Intent.ACTION_VIEW, uri);

            startActivity(intent);

        });

    }
}