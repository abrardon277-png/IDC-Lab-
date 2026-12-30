package com.example.idclab;
import android.app.Activity; import android.os.Bundle; import android.widget.*;
import com.example.idclab.R;
public class ResetPasswordActivity extends Activity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_reset);
  EditText p=findViewById(R.id.newPassword),c=findViewById(R.id.confirmPassword);
  findViewById(R.id.reset).setOnClickListener(v->{String a=p.getText().toString(),z=c.getText().toString();
   if(a.length()<6){p.setError("At least 6 characters");return;}
   if(!a.equals(z)){c.setError("Passwords do not match");return;}
   new Prefs(this).updatePassword(a); Toast.makeText(this,"Password updated locally",Toast.LENGTH_LONG).show(); finish();
  });
 }
}
