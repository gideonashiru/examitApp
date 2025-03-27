package comp3350.examit.presentation;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.TextView;
import java.util.List;

import comp3350.examit.R;
import comp3350.examit.persistence.TagPersistence;
import comp3350.examit.utilities.MaterialListAdapter;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.application.Services;
import comp3350.examit.utilities.SMAccess;

import com.google.android.material.floatingactionbutton.FloatingActionButton;


public class MaterialListActivity extends Activity {
    private List<StudyMaterial> materialList;
    private ArrayAdapter<StudyMaterial> itemArrayAdapter;
    private int selectedItemPosition = -1;

    private StudyMaterialPersistence studyMaterialDB;
    private TagPersistence tagDB;//For now, I want this part of job to be done in studymaterialDB


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.material_list);


        //StudyMaterial testItem1 = new StudyMaterial("Quantum", "Planck", 1);
        //StudyMaterial testItem2 = new StudyMaterial("Relativity", "Einstein", 2);
        //StudyMaterial testItem3 = new StudyMaterial("Set Theory", "Contor", 3);
        try
        {
            studyMaterialDB = Services.getScPersistence();
            tagDB = Services.getTagPersistence();
            materialList = studyMaterialDB.getList();
            //For now, I want this part to be done in getList() instead
            for (StudyMaterial sm: materialList) {
                SMAccess.getTags(sm, tagDB);
            }
            //materialList.add(testItem1);
            //materialList.add(testItem2);
            //materialList.add(testItem3);
            itemArrayAdapter = new MaterialListAdapter(this, R.layout.material_item, R.id.textView1, materialList)
            {
                @Override
                public View getView(int position, View convertView, ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView text1 = (TextView) view.findViewById(R.id.textView1);
                    TextView text2 = (TextView) view.findViewById(R.id.textView2);
                    TextView text3 = (TextView) view.findViewById(R.id.textView3);
                    RatingBar ratingBar = view.findViewById(R.id.ratingBar);

                    text1.setText(materialList.get(position).getTitle());
                    text2.setText(materialList.get(position).getOwner());
                    text3.setText(SMAccess.tagInOne(materialList.get(position)));
                    double rating = SMAccess.getAvgRatingBySMID(materialList.get(position));
                    ratingBar.setRating((float) rating);
                    return view;
                }
            };

            final ListView listView = (ListView)findViewById(R.id.listStudyMaterial);
            final EditText search = findViewById(R.id.listsearch);
            listView.setAdapter(itemArrayAdapter);
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                    if (position == selectedItemPosition) {
                        Intent intent = new Intent(MaterialListActivity.this, ViewContentActivity.class);
                        intent.putExtra("studyMaterial", materialList.get(selectedItemPosition).getID());
                        intent.putExtra("title", materialList.get(selectedItemPosition).getTitle());
                        intent.putExtra("type", materialList.get(selectedItemPosition).getType());
                        MaterialListActivity.this.startActivity(intent);

                        //Test...
//                        TextView itemView = view.findViewById(R.id.textView1);
//                        String title = itemView.getText().toString();
//                        AlertDialog alertDialog = new AlertDialog.Builder(MaterialListActivity.this).create();
//                        alertDialog.setTitle("Test!");
//                        alertDialog.setMessage(title);
//                        alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "Good Good",
//                                new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        dialog.dismiss();
//                                    }
//                                });
//                        alertDialog.show();
                    } else {
                        listView.setItemChecked(position, true);
                        selectedItemPosition = position;
                        selectItemAtPosition(position);
                    }

                }
            });

            search.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    MaterialListActivity.this.itemArrayAdapter.getFilter().filter(s);
                }

                @Override
                public void afterTextChanged(Editable s) {

                }
            });

            FloatingActionButton fabCreateContent = findViewById(R.id.fabCreateContent);
            fabCreateContent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MaterialListActivity.this, CreateContentActivity.class);
                    startActivity(intent);
                }
            });

        }
        catch (final Exception e)
        {
            Messages.fatalError(this, e.getMessage());
        }
    }

    public void selectItemAtPosition(int position) {
        StudyMaterial selected = itemArrayAdapter.getItem(position);

    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_courses, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        return super.onOptionsItemSelected(item);
    }






}



