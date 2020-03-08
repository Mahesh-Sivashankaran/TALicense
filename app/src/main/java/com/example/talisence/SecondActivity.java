package com.example.talisence;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;


public class SecondActivity extends AppCompatActivity {


    Button click1;
    public  static TextView data1;
    Partydtls process1 = new Partydtls();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        Bundle b=getIntent().getExtras();

        final String partycode=b.getString("PWD");
        final String username=b.getString("ID");
        click1 = (Button)findViewById(R.id.button2);
        data1 = (TextView)findViewById(R.id.fetcheddata);


        process1.pwd=partycode;
        process1.id=username;
        process1.execute();
        click1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(SecondActivity.this,ThirdActivity.class);
                intent1.putExtra("PWD",partycode);
                intent1.putExtra("ID",username);
                startActivity(intent1);
            }
        });
    }

}
