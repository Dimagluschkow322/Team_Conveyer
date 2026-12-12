package com.example.conveyer_.core.ValidatorModule;

public class RangeValidator implements IValidable
{
    @Override
    public boolean validate(String[] data)
    {
        for(int i=0;i<data.length;i++)
        {
            Integer data_i = Integer.parseInt(data[i]);
            if ((data_i<0)||(data_i>=10))
            {
                return false;
            }

        }
        return true;
    }
}
