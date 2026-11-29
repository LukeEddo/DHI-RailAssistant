package com.deathhound.railassistant;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.WindowManager;
import android.widget.*;
import java.io.InputStream;

public class MainActivity extends Activity {

    FrameLayout root;

    final String homeImage = "dhi_express_home.png";
    final String eggImage = "fat_thumb_approved.png";

    final String transportUrl =
        "https://transportnsw.info/trip";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        getWindow().addFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        immersive();
        home();
    }

    void immersive() {
        getWindow().getDecorView()
            .setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
                View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);

        if (hasFocus) {
            immersive();
        }
    }

    Bitmap loadImage(String filename) {
        try (InputStream stream =
                getAssets().open(filename)) {

            return BitmapFactory.decodeStream(stream);

        } catch (Exception e) {
            return null;
        }
    }

    void home() {

        root = new FrameLayout(this);
        root.setBackgroundColor(Color.BLACK);

        setContentView(root);

        ImageView background = new ImageView(this);

        Bitmap bitmap = loadImage(homeImage);

        if (bitmap == null) {
            Toast.makeText(this,
                "Home screen image not found",
                Toast.LENGTH_LONG).show();
        }

        background.setImageBitmap(bitmap);
        background.setScaleType(
            ImageView.ScaleType.FIT_XY);

        root.addView(background,
            new FrameLayout.LayoutParams(-1, -1));

        root.post(() -> {

            // TO WORK
            hotspot(
                0.030f, 0.438f,
                0.940f, 0.072f,
                "To Work",
                () -> journey(
                    "Cringila", "Minto"));

            // RETURN HOME FROM WORK
            hotspot(
                0.030f, 0.516f,
                0.940f, 0.068f,
                "Return Home from Work",
                () -> journey(
                    "Minto", "Cringila"));

            // VISIT LILY
            hotspot(
                0.030f, 0.590f,
                0.940f, 0.068f,
                "Visit Lily",
                () -> journey(
                    "Cringila", "Berry"));

            // RETURN HOME FROM BERRY
            hotspot(
                0.030f, 0.663f,
                0.940f, 0.068f,
                "Return Home from Berry",
                () -> journey(
                    "Berry", "Cringila"));

            // TRANSPORT NSW
            hotspot(
                0.030f, 0.741f,
                0.940f, 0.068f,
                "Transport for NSW",
                () -> openTransport());

            // FAT THUMB EASTER EGG
            hotspot(
                0.045f, 0.820f,
                0.910f, 0.068f,
                "Fat Thumb Approved",
                () -> easterEgg());
        });
    }

    void hotspot(
            float x, float y,
            float width, float height,
            String description,
            Runnable action) {

        int screenWidth = root.getWidth();
        int screenHeight = root.getHeight();

        View button = new View(this);

        button.setBackgroundColor(
            Color.TRANSPARENT);

        button.setContentDescription(description);
        button.setClickable(true);
        button.setFocusable(true);

        FrameLayout.LayoutParams params =
            new FrameLayout.LayoutParams(
                Math.round(screenWidth * width),
                Math.round(screenHeight * height));

        params.leftMargin =
            Math.round(screenWidth * x);

        params.topMargin =
            Math.round(screenHeight * y);

        root.addView(button, params);

        button.setOnClickListener(
            v -> action.run());
    }

    void journey(String from, String to) {

        new AlertDialog.Builder(this)
            .setTitle(from + " \u2192 " + to)
            .setMessage(
                "From: " + from + " Station\n" +
                "To: " + to + " Station\n\n" +
                "Open Transport NSW to check " +
                "departures and plan your journey.")
            .setPositiveButton(
                "OPEN TRIP PLANNER",
                (dialog, which) -> openTransport())
            .setNegativeButton("BACK", null)
            .show();
    }

    void openTransport() {

        try {
            Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(transportUrl));

            startActivity(intent);

        } catch (Exception e) {

            Toast.makeText(this,
                "Unable to open Transport NSW",
                Toast.LENGTH_LONG).show();
        }
    }

    void easterEgg() {

        Bitmap bitmap = loadImage(eggImage);

        if (bitmap == null) {

            Toast.makeText(this,
                "Fat Thumb Approved!",
                Toast.LENGTH_LONG).show();

            return;
        }

        FrameLayout eggScreen =
            new FrameLayout(this);

        eggScreen.setBackgroundColor(Color.BLACK);

        ImageView stamp = new ImageView(this);

        stamp.setImageBitmap(bitmap);

        stamp.setScaleType(
            ImageView.ScaleType.FIT_CENTER);

        stamp.setContentDescription(
            "DHI Fat Thumb Approved. Tap to return.");

        eggScreen.addView(stamp,
            new FrameLayout.LayoutParams(-1, -1));

        setContentView(eggScreen);

        stamp.setScaleX(0.2f);
        stamp.setScaleY(0.2f);
        stamp.setAlpha(0f);

        stamp.animate()
            .scaleX(1f)
            .scaleY(1f)
            .alpha(1f)
            .setDuration(650)
            .start();

        stamp.setOnClickListener(v -> home());
    }

    @Override
    public void onBackPressed() {
        home();
    }
}
