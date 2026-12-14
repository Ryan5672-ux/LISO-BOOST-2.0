package com.lisoboost.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 30, 25, 30);
        layout.setBackgroundColor(Color.rgb(5, 10, 25));

        TextView title = new TextView(this);
        title.setText("LISO BOOST 2.0");
        title.setTextSize(28);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("SISTEMA PRONTO");
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setGravity(Gravity.CENTER);

        Button optimize = new Button(this);
        optimize.setText("OTIMIZAR JOGOS");

        optimize.setOnClickListener(v ->
            status.setText("OTIMIZAÇÃO SOLICITADA")
        );

        Button fps = new Button(this);
        fps.setText("MODO 60 FPS");

        fps.setOnClickListener(v ->
            status.setText("60 FPS: DEPENDE DO JOGO E DA TELA")
        );

        Button turbo = new Button(this);
        turbo.setText("GAME TURBO");

        turbo.setOnClickListener(v ->
            status.setText("PROCURE O GAME TURBO DA XIAOMI")
        );

        layout.addView(title);
        layout.addView(status);
        layout.addView(optimize);
        layout.addView(fps);
        layout.addView(turbo);

        setContentView(layout);
    }
}
