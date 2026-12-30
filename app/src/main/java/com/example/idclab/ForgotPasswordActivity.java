package com.example.idclab;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.util.Patterns; import android.widget.*;
import com.example.idclab.R;
public class ForgotPasswordActivity extends Activity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_forgot);
  EditText e=findViewById(R.id.email);
  findViewById(R.id.send).setOnClickListener(v->{
   String email=e.getText().toString().trim(); Prefs p=new Prefs(this);
   if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){e.setError("Enter a valid email");return;}
   if(!email.equalsIgnoreCase(p.email())){e.setError("Email not registered on this device");return;}
   startActivity(new Intent(this,ResetPasswordActivity.class)); finish();
  });
 }
}
