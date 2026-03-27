package isetb.tp7.charityland;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AjouterActe extends AppCompatActivity {
Button b1;
    private  DataBaseHelper db;
EditText t1,t2;
Boolean  EditTextEmptyHold;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajouter_acte);
        db= new DataBaseHelper(this);
        t1=findViewById(R.id.edit_reference);
        t2=findViewById(R.id.edit_status);
        b1=findViewById(R.id.btn_ajoutacte);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CheckEditTextStatus();
                InsertDataIntoSQLiteDatabase();
                EmptyEditTextAfterDataInsert();
            }
        });}
        public void CheckEditTextStatus(){

            String reference = t1.getText().toString();
            String status = t2.getText().toString();

            if(TextUtils.isEmpty(reference) || TextUtils.isEmpty(status)){

                EditTextEmptyHold = false ;

            }
            else {

                EditTextEmptyHold = true ;
            }
        }
    public void InsertDataIntoSQLiteDatabase(){

        if(EditTextEmptyHold == true)
        {
            String reference = t1.getText().toString();
            String status = t2.getText().toString();
            Actes s =new Actes(reference,status);
            db.addactes(s);
            finish();
            Toast.makeText(AjouterActe.this,"Data Inserted Successfully", Toast.LENGTH_LONG).show();
            Intent i=new Intent(AjouterActe.this,MainActivity.class);
            startActivity(i);
        }
        else {

            Toast.makeText(AjouterActe.this,"Please Fill All The Required Fields.", Toast.LENGTH_LONG).show();

        }

    }
    public void EmptyEditTextAfterDataInsert(){

        t1.getText().clear();
        t2.getText().clear();

    }
    }
