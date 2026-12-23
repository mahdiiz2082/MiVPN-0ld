package com.mivpn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

private boolean connected = false;
private TextView status;
private Button connectButton;

@Override
public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    LinearLayout layout = new LinearLayout(this);
    layout.setOrientation(LinearLayout.VERTICAL);
    layout.setGravity(Gravity.CENTER);
    layout.setPadding(32, 32, 32, 32);
    layout.setBackgroundColor(Color.rgb(12, 18, 35));

    TextView title = new TextView(this);
    title.setText("MiVPN");
    title.setTextSize(34);
    title.setTypeface(null, Typeface.BOLD);
    title.setTextColor(Color.WHITE);
    title.setGravity(Gravity.CENTER);

    TextView subtitle = new TextView(this);
    subtitle.setText("Private connection");
    subtitle.setTextSize(16);
    subtitle.setTextColor(Color.LTGRAY);
    subtitle.setGravity(Gravity.CENTER);

    status = new TextView(this);
    status.setText("● Disconnected");
    status.setTextSize(18);
    status.setTextColor(Color.LTGRAY);
    status.setGravity(Gravity.CENTER);
    status.setPadding(0, 60, 0, 30);

    connectButton = new Button(this);
    connectButton.setText("CONNECT");
    connectButton.setTextSize(18);

    connectButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            connected = !connected;

            if (connected) {
                status.setText("● Demo mode — not connected");
                status.setTextColor(Color.YELLOW);
                connectButton.setText("DISCONNECT");
            } else {
                status.setText("● Disconnected");
                status.setTextColor(Color.LTGRAY);
                connectButton.setText("CONNECT");
            }
        }
    });

    TextView server = new TextView(this);
    server.setText("Server: Not configured");
    server.setTextSize(14);
    server.setTextColor(Color.LTGRAY);
    server.setGravity(Gravity.CENTER);
    server.setPadding(0, 35, 0, 0);

    layout.addView(title);
    layout.addView(subtitle);
    layout.addView(status);
    layout.addView(connectButton);
    layout.addView(server);

    setContentView(layout);
}

}
