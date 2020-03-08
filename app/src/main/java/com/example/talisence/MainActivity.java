package com.example.talisence;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText editText,editText1;
    Button btn;
    String pwd,id;
    //CheckBox cb;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editText = (EditText) findViewById(R.id.editText);
        editText1 = (EditText) findViewById(R.id.editText1);
        btn = (Button) findViewById(R.id.button);
       // cb=(CheckBox) findViewById(R.id.checkBox);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                pwd = editText.getText().toString();
                id = editText1.getText().toString();
               /* if(cb.isChecked()&&partycode!=null)
                {
                    Toast.makeText(MainActivity.this,"GOT IT",Toast.LENGTH_SHORT);
                }*/
                Intent intent = new Intent(MainActivity.this,SecondActivity.class);
                intent.putExtra("PWD",pwd);
                intent.putExtra("ID",id);
                startActivity(intent);
            }
        });
    }

}
