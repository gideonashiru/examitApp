package comp3350.srsys.Study_Material;

import java.util.ArrayList;
import java.util.Objects;

import javax.print.attribute.standard.Sides;
public class study_material
{
    private String SID;
    private String owner;
    private int Material_Type;
    private ArrayList<String> Tags = new ArrayList<String>();
    public study_material()
	{
		SID = null;
        owner = null;
        Material_Type = 0;
	}

    public study_material(String nSID , String creator , int type)
	{
		SID = nSID;
        owner = creator;
        Material_Type = type;
	}
    public void Add_Tag(String tagname)
    {
        Tags.add(tagname);
    }
    public ArrayList<String> Get_Tags(){
        return Tags;
    }
    public String Tag(int index){
        return Tags.get(index);
    }
    public String Get_ID(){
        return SID;
    }
    public String Get_owner(){
        return owner;
    }
    public int Get_Type(){
        return Material_Type;
    }


}
