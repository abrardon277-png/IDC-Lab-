package com.example.idclab;
import android.app.Activity; import android.os.Bundle; import android.webkit.*; import android.widget.*; import android.view.KeyEvent;
import com.example.idclab.R;
public class BrowserActivity extends Activity {
 WebView web; @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_browser);
  EditText url=findViewById(R.id.url);web=findViewById(R.id.web);web.setWebViewClient(new WebViewClient());
  findViewById(R.id.go).setOnClickListener(v->load(url.getText().toString()));
  url.setText("https://developer.android.com");load(url.getText().toString());
 }
 void load(String value){String u=value.trim();if(!u.startsWith("https://")&&!u.startsWith("http://"))u="https://"+u;web.loadUrl(u);}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
