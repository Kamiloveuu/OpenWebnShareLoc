package com.example.aplication4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editUrl, editLocation, editShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editUrl = findViewById(R.id.text1);
        editLocation = findViewById(R.id.text2);
        editShare = findViewById(R.id.text3);
    }

    public void openWebsite(View view) {
        String url = editUrl.getText().toString();
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://" + url));
        startActivity(intent);
    }

    public void openLocation(View view) {
        String location = editLocation.getText().toString();
        Uri address = Uri.parse("geo:0,0?q=" + location);
        Intent intent = new Intent(Intent.ACTION_VIEW, address);
        startActivity(intent);
    }

    public void ShareText(View view) {
        String share = editShare.getText().toString();
        ShareCompat.IntentBuilder
                .from(this)
                .setChooserTitle("Share this text with : ")
                .setText(share)
                .setType("text/plain")
                .startChooser();

    }
}