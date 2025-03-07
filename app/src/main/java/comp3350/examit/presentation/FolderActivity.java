package comp3350.examit.presentation;

import static comp3350.examit.R.id.viewFlipper;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewFlipper;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import comp3350.examit.R;
//logic
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.business.FolderMaterialDisplay;
import comp3350.examit.business.MakeFolderByTags;
import comp3350.examit.business.UserLogin;
import comp3350.examit.business.UserStudyMaterialTotalTags;
//object
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.FlashCard;
//db
import comp3350.examit.objects.User;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.hsqldb.StudyMaterialPersistenceHSQLDB;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;
//or get userStub ,getUserPersistence()
import comp3350.examit.application.Services;
import comp3350.examit.persistence.stubs.StudyMaterialPersistenceStub;
import comp3350.examit.persistence.stubs.UserPersistenceStub;

public class FolderActivity extends Activity {
    private Folder Folders;
    private ArrayList<String> FoldersNameList ;
    private List<StudyMaterial> ownerSMlist;
    private StudyMaterialPersistenceStub SM;
    private User CurrUser;
    private Button openFolder;
    private ViewFlipper flipHomeandViewFc;
    private ArrayAdapter<String> folderArrayAdapter;
    private LinearLayout homeLayout, viewFolderLayout;
    //on create
    protected void onCreate(Bundle savedInstanceState) {
        //data setting
        //the db
        SM =  new StudyMaterialPersistenceStub();
        // from the db get the user data and stuff it into use .get sm
        //will change it
        CurrUser = new Student("Planck","Planck@gmail.com","password112233");
        List<StudyMaterial> DBSM = SM.getList();
        for(int i=0;i< DBSM.size();i++){
            // if the sm owner is the same as current owner
            if(DBSM.get(i).getOwner().equals(CurrUser.getUsername())){
                CurrUser.addStudyMaterial(DBSM.get(i));
            }
        }
        //folder Sting the fast way
        UserStudyMaterialTotalTags A = new UserStudyMaterialTotalTags(CurrUser);
        FoldersNameList = A.TagsInDB();
        //make file for current user , and set up the folder
        MakeFolderByTags UserFolder = new MakeFolderByTags(CurrUser);
        UserFolder.MakeFolders();
        UserFolder.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show = new FolderMaterialDisplay(UserFolder.returnFolderList());
        Folders = Show.returnFolders();

        //xml valuable set
        super.onCreate(savedInstanceState);
        setContentView(R.layout.material_folder); // Reference to XML layout

        openFolder = findViewById(R.id.OpenFolder);
        homeLayout = findViewById(R.id.homeLayout);
        viewFolderLayout = findViewById(R.id.viewFolderLayout);
        flipHomeandViewFc = findViewById(viewFlipper);

        homeLayout.setVisibility(View.VISIBLE);
        viewFolderLayout.setVisibility(View.GONE);


        try {
            folderArrayAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, FoldersNameList) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    //fc = flashcard
                    TextView fcSetName = (TextView) view.findViewById(android.R.id.text1);
                    fcSetName.setText(FoldersNameList.get(position));

                    return view;
                }

            };

            final ListView listView = (ListView) findViewById(R.id.listOfFolders);
            listView.setAdapter(folderArrayAdapter);
            listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<String> Thefolder = new AtomicReference<>();

            //User chooses a folder they want to either add to or look at it's contents
            listView.setOnItemClickListener((parent, view, position, id) -> {

                Thefolder.set(FoldersNameList.get(position));
                Toast.makeText(this, "Selected: " + Thefolder.get(), Toast.LENGTH_SHORT).show();

            });
            //button
            openFolder.setOnClickListener(view -> viewStudyMaterial(Thefolder.get(),Folders.returnfolderStudyMaterials(Thefolder.get())));

        } catch (final Exception e) {
            Toast.makeText(this, "Error regarding 'Folder", Toast.LENGTH_SHORT).show();
        }
    }
    //viewStudyMaterial(list of studymaterial) , check fleshcard activity for more detail
    public void viewStudyMaterial(String FolderName,List<StudyMaterial> listOfSM){
        homeLayout.setVisibility(View.GONE);
        viewFolderLayout.setVisibility(View.VISIBLE);



        ArrayAdapter<StudyMaterial> FolderAdapter;
        List<StudyMaterial> listOfStudyMaterial = listOfSM;

        //displays the name of the folder
        TextView CurrentFolderName = findViewById(R.id.FolderName);
        CurrentFolderName.setText(FolderName);

        //displays the folder contents , mock test , fleshcard set
        FolderAdapter = new ArrayAdapter<StudyMaterial>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, listOfStudyMaterial) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);

                TextView SMtitle = view.findViewById(android.R.id.text1);
                TextView subText = view.findViewById(android.R.id.text2);
                // 1-flashcardset 2-studyguide 3-mockTestz
                if(listOfStudyMaterial.get(position).getType() == 1){
                    SMtitle.setText(listOfStudyMaterial.get(position).toString());
                    subText.setText(listOfStudyMaterial.get(position).toString());
                }
                //studyguide
                else if(listOfStudyMaterial.get(position).getType() ==2 ){
                    SMtitle.setText(listOfStudyMaterial.get(position).toString());
                    //getContent()
                    subText.setText(((StudyGuide)listOfStudyMaterial.get(position)).getContent());
                }
                //mockTest
                else if(listOfStudyMaterial.get(position).getType() ==3 ){
                    SMtitle.setText(listOfStudyMaterial.get(position).toString());
                    //subText.
                }


                return view;
            }
        };



    }
    public void onBackPressed() {

        if (viewFolderLayout.getVisibility() == View.VISIBLE) {
            homeLayout.setVisibility(View.VISIBLE);
            viewFolderLayout.setVisibility(View.GONE);
        } else {
            super.onBackPressed();
        }
    }
    //onBackPressed()?
}
