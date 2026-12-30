package com.example.idclab;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.util.Patterns; import android.widget.*;
import com.example.idclab.R;
public class LoginActivity extends Activity {
 @Override protected void onCreate(Bundle b) { super.onCreate(b); setContentView(R.layout.activity_login);
  EditText email=findViewById(R.id.email), pass=findViewById(R.id.password);
  findViewById(R.id.login).setOnClickListener(v -> {
   String e=email.getText().toString().trim(), p=pass.getText().toString();
   if(!Patterns.EMAIL_ADDRESS.matcher(e).matches()){email.setError("Enter a valid email");return;}
   if(p.length()<6){pass.setError("Password must be at least 6 characters");return;}
   Prefs prefs=new Prefs(this);
   if(!prefs.login(e,p)){Toast.makeText(this,"Account not found or password incorrect. Register first.",Toast.LENGTH_LONG).show();return;}
   prefs.setLoggedIn(true); startActivity(new Intent(this,DashboardActivity.class)); finish();
  });
  findViewById(R.id.register).setOnClickListener(v->startActivity(new Intent(this,RegisterActivity.class)));
  findViewById(R.id.forgot).setOnClickListener(v->startActivity(new Intent(this,ForgotPasswordActivity.class)));
 }
}
