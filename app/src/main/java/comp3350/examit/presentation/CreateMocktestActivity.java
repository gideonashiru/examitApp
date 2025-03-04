package comp3350.examit.presentation;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;

import java.util.List;

import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.persistence.FlashCardPersistence;

public class CreateMocktestActivity extends Activity {



    private Button btnTestfromSet, btnOpenFlashcardSet;
    private List<FlashCardSet> flashCardSets;
    private FlashCardPersistence flashcards;
    private ArrayAdapter<FlashCardSet> cardSetArrayAdapter;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


}
