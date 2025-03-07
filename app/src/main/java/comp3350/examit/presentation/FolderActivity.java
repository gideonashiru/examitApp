package comp3350.examit.presentation;

import static comp3350.examit.R.id.viewFlipper;

import android.annotation.SuppressLint;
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
    private ArrayList<String> FoldersNameList;
    private List<StudyMaterial> ownerSMlist;
    private StudyMaterialPersistenceStub SM;
    private User CurrUser;
    private Button openFolder ,OpenMaterial;
    private ViewFlipper flipHomeandViewFc;
    private ArrayAdapter<String> folderArrayAdapter;
    private LinearLayout homeLayout, viewFolderLayout ,viewMaterialLayout;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.material_folder);

        // Database setup
        //may change with the data source
        SM = new StudyMaterialPersistenceStub();
        CurrUser = new Student("Planck", "Planck@gmail.com", "password112233");
        List<StudyMaterial> DBSM = SM.getList();
        for (StudyMaterial sm : DBSM) {
            if (sm.getOwner().equals(CurrUser.getUsername())) {
                CurrUser.addStudyMaterial(sm);
            }
        }

        // Folder setup
        UserStudyMaterialTotalTags A = new UserStudyMaterialTotalTags(CurrUser);
        FoldersNameList = A.TagsInDB();
        MakeFolderByTags UserFolder = new MakeFolderByTags(CurrUser);
        UserFolder.MakeFolders();
        UserFolder.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show = new FolderMaterialDisplay(UserFolder.returnFolderList());
        Folders = Show.returnFolders();

        // UI valuable setup
        openFolder = findViewById(R.id.OpenFolder);
        OpenMaterial = findViewById(R.id.OpenMaterial);
        homeLayout = findViewById(R.id.homeLayout);
        viewFolderLayout = findViewById(R.id.viewFolderLayout);
        viewMaterialLayout = findViewById(R.id.viewMaterialLayout);
        flipHomeandViewFc = findViewById(R.id.viewFlipper);

        homeLayout.setVisibility(View.VISIBLE);
        viewFolderLayout.setVisibility(View.GONE);

        try {
            folderArrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, FoldersNameList);
            ListView listView = findViewById(R.id.listOfFolders);
            listView.setAdapter(folderArrayAdapter);
            listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<String> Thefolder = new AtomicReference<>();

            listView.setOnItemClickListener((parent, view, position, id) -> {
                Thefolder.set(FoldersNameList.get(position));
                Toast.makeText(this, "Selected: " + Thefolder.get(), Toast.LENGTH_SHORT).show();
            });

            //button for choosing folder
            openFolder.setOnClickListener(view -> {
                if (Thefolder.get() != null && Folders.returnfolderStudyMaterials(Thefolder.get()) !=null) {
                    viewStudyMaterial(Thefolder.get(), Folders.returnfolderStudyMaterials(Thefolder.get()));
                } else {
                    Toast.makeText(this, "Please select a folder first!", Toast.LENGTH_SHORT).show();
                }
            });

        } catch (Exception e) {
            Toast.makeText(this, "Error regarding 'Folder'", Toast.LENGTH_SHORT).show();
        }
    }
    public void viewStudyMaterial(String FolderName, List<StudyMaterial> listOfSM) {
        homeLayout.setVisibility(View.GONE);
        viewFolderLayout.setVisibility(View.VISIBLE);

        TextView CurrentFolderName = findViewById(R.id.FolderName);
        CurrentFolderName.setText(FolderName);

        ListView studyMaterialListView = findViewById(R.id.viewFolderStudyMaterial);
        Button openMaterialButton = findViewById(R.id.OpenMaterial);

        AtomicReference<StudyMaterial> selectedStudyMaterial = new AtomicReference<>();
        //study material name display
        ArrayAdapter<StudyMaterial> FolderAdapter = new ArrayAdapter<StudyMaterial>(this, android.R.layout.simple_list_item_1, listOfSM) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView SMtitle = view.findViewById(android.R.id.text1);
                // 1-flashcardset 2-studyguide 3-mockTestz
                StudyMaterial item = listOfSM.get(position);
                if(item.getType()==1){
                    SMtitle.setText("type : flashcardset ," + item.toString() );
                }
                else if(item.getType()==2){
                    SMtitle.setText("type : studyguide ," + item.toString() );
                }
                else if(item.getType()==3){
                    SMtitle.setText("type : mocktest ," + item.toString() );
                }


                return view;
            }
        };

        studyMaterialListView.setAdapter(FolderAdapter);
        studyMaterialListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        //click the studymaterial on the list
        studyMaterialListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedStudyMaterial.set(listOfSM.get(position));
            Toast.makeText(this, "Selected: " + selectedStudyMaterial.get(), Toast.LENGTH_SHORT).show();
        });
        //button to next step , which is show data detail
        openMaterialButton.setOnClickListener(view -> {
            if (selectedStudyMaterial.get() != null) {
                showStudyMaterialDetails(selectedStudyMaterial.get());
            } else {
                Toast.makeText(this, "Please select a study material first!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void showStudyMaterialDetails(StudyMaterial material) {
        viewFolderLayout.setVisibility(View.GONE);
        LinearLayout viewMaterialLayout = findViewById(R.id.viewMaterialLayout);
        viewMaterialLayout.setVisibility(View.VISIBLE);

        TextView materialTitle = findViewById(R.id.materialTitle);
        TextView materialContent = findViewById(R.id.materialContent);
        // 1-flashcardset 2-studyguide 3-mockTestz
        if(material.getType() ==1){
            //materialTitle.setText("Title: " + ((flashcardset)material).getTitle());
            //materialContent.setText("Content: " + material.toString());
            materialTitle.setText("Title: fleshcardset" );
            materialContent.setText("Content: ..." );
        }
        if(material.getType() ==2){
            materialTitle.setText("Title: " + ((StudyGuide)material).getTitle());
            materialContent.setText("Content: " + material.toString());
        }
        else if(material.getType() ==3){
            //materialTitle.setText("Title: " + ((mockTest)material).getTitle());
            //materialContent.setText("Content: " + material.toString());
            materialTitle.setText("Title: mockTest" );
            materialContent.setText("Content: ..." );

        }
    }

    @Override
    public void onBackPressed() {
        if (viewFolderLayout.getVisibility() == View.VISIBLE) {
            homeLayout.setVisibility(View.VISIBLE);
            viewFolderLayout.setVisibility(View.GONE);
            viewMaterialLayout.setVisibility(View.GONE);
        }
        else {
            super.onBackPressed();
        }
    }
}

