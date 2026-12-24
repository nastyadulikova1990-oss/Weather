package com.example.weather;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    private static final String FILE_NAME = "weather.txt";

    private TextView tvCity, tvCurrentTemp, tvCurrentCondition;
    private TextView tvDay1Temp, tvDay2Temp, tvDay3Temp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCity = findViewById(R.id.tvCity);
        tvCurrentTemp = findViewById(R.id.tvCurrentTemp);
        tvCurrentCondition = findViewById(R.id.tvCurrentCondition);
        tvDay1Temp = findViewById(R.id.tvDay1Temp);
        tvDay2Temp = findViewById(R.id.tvDay2Temp);
        tvDay3Temp = findViewById(R.id.tvDay3Temp);
    }


    public void saveText(View view) {
        try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            fos.write(buildWeatherText().getBytes(StandardCharsets.UTF_8));
            Toast.makeText(this, "Файл сохранён", Toast.LENGTH_SHORT).show();
        } catch (IOException ex) {
            Toast.makeText(this, "Ошибка сохранения", Toast.LENGTH_SHORT).show();
        }
    }


    public void shareWeather(View view) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, buildWeatherText());
        startActivity(Intent.createChooser(intent, "Отправить"));
    }

    private String buildWeatherText() {
        return "Город: " + tvCity.getText() + "\n"
                + "Сейчас: " + tvCurrentTemp.getText() + ", " + tvCurrentCondition.getText() + "\n"
                + tvDay1Temp.getText() + "\n"
                + tvDay2Temp.getText() + "\n"
                + tvDay3Temp.getText() + "\n";
    }
}
