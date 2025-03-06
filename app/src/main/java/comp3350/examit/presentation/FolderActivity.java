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

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import comp3350.examit.R;
//logic
import comp3350.examit.business.FolderMaterialDisplay;
import comp3350.examit.business.MakeFolderByTags;
import comp3350.examit.business.UserStudyMaterialTotalTags;
//object
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.FlashCard;
//db
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;
//or get userStub ,getUserPersistence()
import comp3350.examit.application.Services;

public class FolderActivity extends Activity {
    //on create
    //viewStudyMaterial , check fleshcard activity for more detail
    //onBackPressed()?
}
