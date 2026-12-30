package com.example.idclab;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.view.*; import android.widget.*;
import com.example.idclab.R;
public class DashboardActivity extends Activity {
 LinearLayout drawer; @Override public boolean onCreateOptionsMenu(Menu menu){menu.add("Profile");menu.add("Open browser");menu.add("Logout");return true;}
 @Override public boolean onOptionsItemSelected(MenuItem item){String t=item.getTitle().toString(); if(t.equals("Profile"))open(ProfileActivity.class);else if(t.equals("Open browser"))open(BrowserActivity.class);else logout();return true;}
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_dashboard);
  drawer=findViewById(R.id.drawerPanel);
  TextView greet=findViewById(R.id.greeting);greet.setText("Welcome, "+new Prefs(this).name()+"!");
  findViewById(R.id.drawerButton).setOnClickListener(v->drawer.setVisibility(drawer.getVisibility()==View.VISIBLE?View.GONE:View.VISIBLE));
  findViewById(R.id.profileButton).setOnClickListener(v->open(ProfileActivity.class));
  findViewById(R.id.equipment).setOnClickListener(v->module("Equipment"));
  findViewById(R.id.bookings).setOnClickListener(v->module("Booking"));
  findViewById(R.id.attendance).setOnClickListener(v->module("Attendance"));
  findViewById(R.id.announcements).setOnClickListener(v->module("Notices"));
  // Simple tab-style navigation between the three core lab sections.
  findViewById(R.id.tabEquipment).setOnClickListener(v->module("Equipment"));
  findViewById(R.id.tabBookings).setOnClickListener(v->module("Booking"));
  findViewById(R.id.tabAttendance).setOnClickListener(v->module("Attendance"));
  findViewById(R.id.navHome).setOnClickListener(v->drawer.setVisibility(View.GONE));
  findViewById(R.id.navEquipment).setOnClickListener(v->module("Equipment"));
  findViewById(R.id.navBooking).setOnClickListener(v->module("Booking"));
  findViewById(R.id.navAttendance).setOnClickListener(v->module("Attendance"));
  findViewById(R.id.navBrowser).setOnClickListener(v->open(BrowserActivity.class));
  findViewById(R.id.navLogout).setOnClickListener(v->logout());
 }
 void module(String category){Intent i=new Intent(this,ModuleActivity.class);i.putExtra("category",category);startActivity(i);}
 void open(Class<?> c){startActivity(new Intent(this,c));}
 void logout(){new Prefs(this).logout();Intent i=new Intent(this,LoginActivity.class);i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK);startActivity(i);}
}
