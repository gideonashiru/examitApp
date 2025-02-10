package comp3350.srsys.presentation;

import android.app.Activity;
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import java.util.List;
import java.util.ArrayList;

import comp3350.srsys.R;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;
import comp3350.srsys.objects.StudyMaterial;


public class MaterialListActivity extends Activity {
    private List<StudyMaterial> materialList;
    private ArrayAdapter<StudyMaterial> itemArrayAdapter;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.material_list);


        //StudyMaterial testItem1 = new StudyMaterial("Quantum", "Planck", 1);
        //StudyMaterial testItem2 = new StudyMaterial("Relativity", "Einstein", 2);
        //StudyMaterial testItem3 = new StudyMaterial("Set Theory", "Contor", 3);
        try
        {
            StudyMaterialStub stubList = new StudyMaterialStub();
            materialList = stubList.studyMaterials;
            //materialList.add(testItem1);
            //materialList.add(testItem2);
            //materialList.add(testItem3);
            itemArrayAdapter = new ArrayAdapter<StudyMaterial>(this, R.layout.material_item, R.id.textView1, materialList)
            {
                @Override
                public View getView(int position, View convertView, ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView text1 = (TextView) view.findViewById(R.id.textView1);
                    TextView text2 = (TextView) view.findViewById(R.id.textView2);
                    TextView text3 = (TextView) view.findViewById(R.id.textView3);

                    text1.setText(materialList.get(position).getID());
                    text2.setText(materialList.get(position).getOwner());
                    text3.setText(materialList.get(position).tagInOne());

                    return view;
                }
            };

            final ListView listView = (ListView)findViewById(R.id.listStudyMaterial);
            listView.setAdapter(itemArrayAdapter);



        }
        catch (final Exception e)
        {
            Messages.fatalError(this, e.getMessage());
        }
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

    public void selectCourseAtPosition(int position) {
        StudyMaterial selected = itemArrayAdapter.getItem(position);

    }


}



