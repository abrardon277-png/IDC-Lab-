package com.example.idclab;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.widget.*;
import com.example.idclab.R;
public class ProfileActivity extends Activity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_profile);Prefs p=new Prefs(this);
  ((TextView)findViewById(R.id.profileName)).setText("Name: "+p.name());
  ((TextView)findViewById(R.id.profileEmail)).setText("Email: "+p.email());
  findViewById(R.id.logout).setOnClickListener(v->{p.logout();Intent i=new Intent(this,LoginActivity.class);i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK);startActivity(i);});
 }
}
