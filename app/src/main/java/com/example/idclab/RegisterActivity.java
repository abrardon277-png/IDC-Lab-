package com.example.idclab;
import android.app.Activity; import android.os.Bundle; import android.util.Patterns; import android.widget.*; import android.content.Intent;
import com.example.idclab.R;
public class RegisterActivity extends Activity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_register);
  EditText n=findViewById(R.id.name),e=findViewById(R.id.email),p=findViewById(R.id.password),c=findViewById(R.id.confirm);
  findViewById(R.id.create).setOnClickListener(v->{
   String name=n.getText().toString().trim(), email=e.getText().toString().trim(), pass=p.getText().toString(), confirm=c.getText().toString();
   if(name.isEmpty()){n.setError("Enter your name");return;}
   if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){e.setError("Enter a valid email");return;}
   if(pass.length()<6){p.setError("Use at least 6 characters");return;}
   if(!pass.equals(confirm)){c.setError("Passwords do not match");return;}
   new Prefs(this).saveUser(name,email,pass);
   Toast.makeText(this,"Account saved on this device. Please login.",Toast.LENGTH_LONG).show();
   finish();
  });
 }
}
