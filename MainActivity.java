
package com.example.loginsqlite;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        db = openOrCreateDatabase("gebruikersDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS gegevens (inlognaam TEXT PRIMARY KEY, wachtwoord TEXT)");
    }

    public void onClick(View view) {
        EditText etUser = findViewById(R.id.etInlognaam);
        EditText etPass = findViewById(R.id.etWachtwoord);

        String gebruiker = etUser.getText().toString();
        String ww = etPass.getText().toString();

        switch (view.getId()) {
            case R.id.btnRegistreren:
                Cursor c = db.rawQuery("SELECT * FROM gegevens WHERE inlognaam=?", new String[]{gebruiker});
                if (c.getCount() > 0) {
                    Toast.makeText(this, "Gebruiker bestaat al", Toast.LENGTH_SHORT).show();
                } else {
                    db.execSQL("INSERT INTO gegevens VALUES (?,?)", new Object[]{gebruiker, ww});
                    Toast.makeText(this, "Geregistreerd", Toast.LENGTH_SHORT).show();
                }
                c.close();
                break;

            case R.id.btnInloggen:
                Cursor cur = db.rawQuery("SELECT wachtwoord FROM gegevens WHERE inlognaam=?", new String[]{gebruiker});
                if (cur.moveToFirst() && cur.getString(0).equals(ww)) {
                    startActivity(new Intent(this, HomeActivity.class));
                } else {
                    Toast.makeText(this, "Inloggen mislukt", Toast.LENGTH_SHORT).show();
                }
                cur.close();
                break;
        }
    }
}
