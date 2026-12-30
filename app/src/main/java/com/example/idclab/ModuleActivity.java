package com.example.idclab;
import android.app.Activity; import android.os.Bundle; import android.view.*; import android.widget.*; import android.app.AlertDialog;
import com.example.idclab.R;
import java.util.ArrayList;
public class ModuleActivity extends Activity {
 DatabaseHelper db; ArrayList<String> data; ArrayAdapter<String> adapter; String category;
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_module);
  category=getIntent().getStringExtra("category");if(category==null)category="Equipment";
  ((TextView)findViewById(R.id.title)).setText(category);
  db=new DatabaseHelper(this);ListView list=findViewById(R.id.list);
  refresh();registerForContextMenu(list);
  list.setOnItemClickListener((parent,view,pos,id)->new AlertDialog.Builder(this).setTitle("Record details").setMessage(data.get(pos)).setPositiveButton("OK",null).show());
  list.setOnItemLongClickListener((p,v,pos,id)->{PopupMenu popup=new PopupMenu(this,v);popup.getMenu().add("View");popup.getMenu().add("Delete");popup.setOnMenuItemClickListener(item->{if(item.getTitle().equals("Delete")){try{long row=Long.parseLong(data.get(pos).split(" \\|")[0]);db.deleteRecord(row);refresh();}catch(Exception ex){Toast.makeText(this,"Could not delete record",Toast.LENGTH_SHORT).show();}}else Toast.makeText(this,data.get(pos),Toast.LENGTH_SHORT).show();return true;});popup.show();return true;});
  findViewById(R.id.addItem).setOnClickListener(v->addSample());
 }
 void refresh(){data=db.getRecords(category);adapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,data);((ListView)findViewById(R.id.list)).setAdapter(adapter);}
 void addSample(){EditText input=new EditText(this);input.setHint("Enter record name");new AlertDialog.Builder(this).setTitle("Add "+category).setView(input).setPositiveButton("Save",(d,w)->{String s=input.getText().toString().trim();if(s.isEmpty())return;db.addRecord(category,s,"Added locally");refresh();}).setNegativeButton("Cancel",null).show();}
 @Override public boolean onCreateOptionsMenu(Menu menu){menu.add("Refresh");menu.add("Add sample");return true;}
 @Override public boolean onOptionsItemSelected(MenuItem item){if(item.getTitle().equals("Refresh"))refresh();else addSample();return true;}
 @Override public void onCreateContextMenu(ContextMenu menu,View v,ContextMenu.ContextMenuInfo info){super.onCreateContextMenu(menu,v,info);menu.setHeaderTitle("Record actions");menu.add("View");menu.add("Delete");}
}
