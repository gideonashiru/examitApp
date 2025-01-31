package Study_Material;

import java.util.Objects;

import javax.print.attribute.standard.Sides;
public class study_material
{
    private String SID ;
    private String owner ;
    private int Material_Type;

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
}
