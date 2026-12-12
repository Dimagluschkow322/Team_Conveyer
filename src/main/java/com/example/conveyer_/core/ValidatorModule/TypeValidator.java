package com.example.conveyer_.core.ValidatorModule;

public class TypeValidator implements IValidable
{

    @Override
    public boolean validate(String[] data)
    {
        if (data.length == 0)
            return false;
        for(int i=0;i<data.length;i++)
        {
            if (!isInt(data[i]))
            {
                return false;
            }
        }
        return true;
    }
    public boolean isInt(String s)
    {
        if (s == null) return false;
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }

    }
}
