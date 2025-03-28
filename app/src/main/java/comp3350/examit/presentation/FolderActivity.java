package comp3350.examit.presentation;

import android.app.Activity;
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
import comp3350.examit.business.UserStudyMaterialTotalTags;
//object
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.Tag;

//db
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.MocktestPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.persistence.TagPersistence;
//or get userStub ,getUserPersistence()
import comp3350.examit.application.Services;

public class FolderActivity extends Activity {
    private Folder Folders;
    private ArrayList<String> FoldersNameList;
    private List<StudyMaterial> ownerSMlist;
    private StudyMaterialPersistence SM;
    private TagPersistence TagDB;
    private FlashCardPersistence FlashCardDB;
    private StudyGuidePersistence SGDB;
    private MocktestPersistence  MockTestDB;
    //private StudyMaterialPersistenceStub SM;
    private User CurrUser;

    private Button openFolder ,OpenMaterial;
    private ViewFlipper flipHomeandViewFc;
    private ArrayAdapter<String> folderArrayAdapter;
    private LinearLayout homeLayout, viewFolderLayout ,viewMaterialLayout;

    private boolean isFirstLoad = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.material_folder);

        // Database setup
        //currently empty
        SM = Services.getScPersistence();
        TagDB = Services.getTagPersistence();
        FlashCardDB = Services.getFlashCardDBPersistence();
        SGDB = Services.getStudyGuidePersistence();
        MockTestDB  = Services.getMocktestDBPersistence();
        //get current user
        //study  material of the owner will be implement  in the user persistence , so  this current loop may not need it
        CurrUser = Services.getCurrentUser();
        // may not need it , since everytime it was created other will call addStudymaterial
        if( isFirstLoad ) {
            List<StudyMaterial> DBSM = SM.getList();
            for (int i=0 ; i< DBSM.size();i++) {
                StudyMaterial sm = DBSM.get(i);
                String smID  = sm.getID();
                if (sm.getOwner().equals(CurrUser.getUsername())) {
                    //get tags form the tags table first
                    //then put tags back into the study material
                    List<Tag> currSMTags= TagDB.getTagsByMaterialId(smID);
                    //if the study material is fleshcard  set add freshcard in it m if it is StudyMaterial add study material
                    // 1-flashcardset, 2-study guide, 3-mockTest
                    int smtype = sm.getType();
                    if(smtype==1){
                        FlashCardSet trueSM = FlashCardDB.getFlashCardFromMatId(smID);
                        trueSM.addTags(currSMTags);
                        CurrUser.addStudyMaterial(trueSM);
                    }
                    else if(smtype==2){
                        StudyGuide trueSM = SGDB.getStudyGuideById(smID);
                        trueSM.addTags(currSMTags);
                        CurrUser.addStudyMaterial(trueSM);
                    }
                    else if(smtype==3){
                        Mocktest trueSM = MockTestDB.getMocktestById(smID);
                        trueSM.addTags(currSMTags);
                        CurrUser.addStudyMaterial(trueSM);
                    }
                }
            }
            isFirstLoad =false;
        }









        // Folder setup
        UserStudyMaterialTotalTags A = new UserStudyMaterialTotalTags(CurrUser);
        FoldersNameList = new ArrayList<>();
        // Call the correct method (with a lowercase 't')
        ArrayList<Tag> tagObjects = A.tagsInDB();
        // Convert Tag objects to String names
            for (Tag t : tagObjects) {
                FoldersNameList.add(t.getTag());
            }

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
                //display foldername(tag)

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
                StudyMaterial StudyMaterialItem = listOfSM.get(position);


                if(StudyMaterialItem.getType()==1 && StudyMaterialItem instanceof FlashCardSet) {
                    String Q = "type : flashcardset , name : " + ((FlashCardSet)StudyMaterialItem).getDeckName();
                    //String Q ="A";
                    SMtitle.setText(Q);
                }
                else if(StudyMaterialItem.getType()==2 && StudyMaterialItem instanceof StudyGuide){
                    String Q = "type : studyguide , name : " + ((StudyGuide)StudyMaterialItem).getTitle();
                    //String Q ="A";
                    SMtitle.setText( Q);
                }
                else if(StudyMaterialItem.getType()==3 && StudyMaterialItem instanceof Mocktest){
                    String Q = "type : mocktest , name : " + ((Mocktest)StudyMaterialItem).getTestName();
                    //String Q ="A";
                    SMtitle.setText(Q);
                }
                else{
                    SMtitle.setText("error");
                    String Q = "error showing data";
                    SMtitle.setText(Q);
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

            String B = "Title: " + ((FlashCardSet)material).getDeckName();
            materialTitle.setText(B);
            String showMessage = "";
            List<FlashCard> flashCardDeck =((FlashCardSet)material).getflashCards();
            for(int i=0;i< flashCardDeck.size();i++){
                String question = flashCardDeck.get(i).getQuestion();
                String ans = flashCardDeck.get(i).getAnswer();
                int x = i+1;
                showMessage =showMessage+ "question"+ x +" : " + question + "\n" +"answer : "+ ans + "\n\n";
            }
            if(!showMessage.isEmpty()){
                //String Q ="A";
                materialContent.setText(showMessage);
            }
            else{
                materialContent.setText("error showing message" );
            }

        }
        if(material.getType() ==2){

            materialTitle.setText("Title: " + ((StudyGuide)material).getTitle());
            materialContent.setText("Content: \n" + ((StudyGuide)material).getContent());
        }
        else if(material.getType() ==3){


            materialTitle.setText("Title: " + ((Mocktest)material).getTestName());
            String showMessage = "";
            List<MockQuestion> QuestionSet =((Mocktest)material).getMocktestQuestions();
            for(int i=0;i< QuestionSet.size();i++){
                String question = QuestionSet.get(i).getQuestion();
                String ans = QuestionSet.get(i).getAnswer();
                int x = i+1;
                showMessage = showMessage + "question"+ x +" : " + question + "\n" +"answer : "+ ans + "\n\n";
            }

            if(showMessage!=null){
                materialContent.setText(showMessage );
            }
            else{
                materialContent.setText("error showing message" );
            }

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
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (FoldersNameList != null) {
            FoldersNameList.clear();
        }
    }
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("firstLoad", isFirstLoad);
    }

}

