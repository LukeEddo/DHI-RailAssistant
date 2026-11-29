package com.deathhound.railassistant;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;

    final int black = Color.rgb(12, 12, 16);
    final int gold = Color.rgb(255, 195, 55);

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(black);
        root.setPadding(dp(16), dp(30), dp(16), dp(20));

        scroll.addView(root);
        setContentView(scroll);

        addText("DHI EXPRESS", 32, gold);
        addText("RAIL ASSISTANT", 18, Color.WHITE);

        addRoute("TO WORK",
                "Cringila → Minto");

        addRoute("RETURN HOME",
                "Minto → Cringila");

        addRoute("TO BERRY",
                "Cringila → Berry");

        addRoute("RETURN HOME",
                "Berry → Cringila");

        Button transport = new Button(this);
        transport.setText("TRANSPORT NSW");
        transport.setOnClickListener(v -> openTransport());
        root.addView(transport, buttonParams());

        addText("Powered by caffeine and stubbornness",
                13, gold);
    }

    int dp(int value) {
        return Math.round(value *
            getResources().getDisplayMetrics().density);
    }

    void addText(String value, int size, int colour) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(colour);
        text.setGravity(Gravity.CENTER);
        text.setPadding(0, dp(8), 0, dp(8));
        root.addView(text);
    }

    LinearLayout.LayoutParams buttonParams() {
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(76));

        p.setMargins(0, dp(8), 0, dp(8));
        return p;
    }

    void addRoute(String title, String route) {
        Button button = new Button(this);
        button.setText(title + "\n" + route);
        button.setTextSize(17);
        button.setAllCaps(false);
        button.setTextColor(gold);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(38, 38, 45)));

        button.setOnClickListener(v -> openTransport());

        root.addView(button, buttonParams());
    }

    void openTransport() {
        Intent intent = new Intent(
            Intent.ACTION_VIEW,
            Uri.parse(
                "https://transportnsw.info/trip"));

        startActivity(intent);
    }
}
