package com.example.idclab;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.os.Handler; import android.os.Looper;
import com.example.idclab.R;
public class SplashActivity extends Activity {
 @Override protected void onCreate(Bundle b) { super.onCreate(b); setContentView(R.layout.activity_splash);
  new Handler(Looper.getMainLooper()).postDelayed(() -> {
   Intent i = new Intent(this, new Prefs(this).isLoggedIn() ? DashboardActivity.class : LoginActivity.class);
   startActivity(i); finish();
  }, 1400);
 }
}
