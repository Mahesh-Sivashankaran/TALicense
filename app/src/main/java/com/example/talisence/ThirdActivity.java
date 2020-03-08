package com.example.talisence;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;


public class ThirdActivity extends AppCompatActivity
{
    public  static TextView data;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);
        Bundle b1=getIntent().getExtras();

        final String partycode1=b1.getString("PARTYCODE");

        data = (TextView) findViewById(R.id.fetcheddata1);

        Dues process = new Dues();
        process.partycode=partycode1;
        process.execute();
    }
}

