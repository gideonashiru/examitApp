package comp3350.examit.utilities;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Filter;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.StudyMaterial;

public class MaterialListAdapter extends ArrayAdapter<StudyMaterial> {

    private List<StudyMaterial> original;
    private List<StudyMaterial> filtered;
    private Filter filter;

    public MaterialListAdapter(@NonNull Context context, int resource, int textViewResourceId, @NonNull List<StudyMaterial> objects) {
        super(context, resource, textViewResourceId, objects);
        this.original = new ArrayList<StudyMaterial>(objects);
        this.filtered = new ArrayList<StudyMaterial>(objects);
    }

    @Override
    public Filter getFilter()
    {
        if (filter == null)
            filter = new StudyMaterialFilter();

        return filter;
    }


    private class StudyMaterialFilter extends Filter{
        @Override
        protected FilterResults performFiltering(CharSequence prefix) {
            final FilterResults results = new FilterResults();
            final String prefixString = prefix.toString().toLowerCase();

            if (prefixString == null || prefix.length() == 0) {

                ArrayList<StudyMaterial> list = new ArrayList<StudyMaterial>(original);

                results.values = list;
                results.count = list.size();
            }
            else {
                final ArrayList<StudyMaterial> list = new ArrayList<StudyMaterial>(original);
                final ArrayList<StudyMaterial> filterList = new ArrayList<StudyMaterial>();

                final int count = list.size();
                for (int i = 0; i < count; i++) {
                    final StudyMaterial value = list.get(i);
                    final String valueText = value.toString().toLowerCase();
                    String[] tags = valueText.split(" ");
                    String[] search = prefixString.split(" ");
                    int successCount = 0;
                    for(String target : search){

                        for (String tag : tags) {
                            if (tag.contains(target)) {
                                successCount++;
                                break;
                            }
                        }

                    }

                    if(successCount == search.length){
                        filterList.add(value);
                    }

                }
                results.values = filterList;
                results.count = filterList.size();
            }
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            //noinspection unchecked
            filtered = (ArrayList<StudyMaterial>) results.values;
            clear();
            int count = filtered.size();
            for(int i = 0; i < count; i++){
                StudyMaterial item = filtered.get(i);
                add(item);
            }
        }
    }
}
