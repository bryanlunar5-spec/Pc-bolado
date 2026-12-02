
package com.fredetendo.ultimatecloudpc;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    private LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(28, 28, 28, 28);
        layout.setBackgroundColor(Color.rgb(8, 11, 24));

        TextView title = new TextView(this);
        title.setText("FREDETENDO\nULTIMATE CLOUD PC");
        title.setTextColor(Color.CYAN);
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView status = new TextView(this);
        status.setText("\nWINDOWS CLOUD SYSTEM\n\nStatus: Aguardando servidor");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        Button connect = new Button(this);
        connect.setText("CONECTAR AO PC");
        layout.addView(connect);

        connect.setOnClickListener(v ->
            Toast.makeText(this,
                "Servidor ainda não configurado!",
                Toast.LENGTH_LONG).show()
        );

        setContentView(layout);
    }
}
