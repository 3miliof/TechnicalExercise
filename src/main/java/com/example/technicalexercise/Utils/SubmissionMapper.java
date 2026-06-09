package com.example.technicalexercise.Utils;

import com.example.technicalexercise.DataTypes.ApiBin;
import com.example.technicalexercise.DataTypes.Bin; // your fast internal bin
import com.example.technicalexercise.DataTypes.Submission;

public class SubmissionMapper {

    public Submission toSubmission(Bin[] internalBins, int binCount) {

        ApiBin[] apiBins = new ApiBin[binCount];

        for (int i = 0; i < binCount; i++) {
            Bin src = internalBins[i];

            int[] idsCopy = new int[src.count];
            int[] valuesCopy = new int[src.count];

            System.arraycopy(src.ids, 0, idsCopy, 0, src.count);
            System.arraycopy(src.values, 0, valuesCopy, 0, src.count);

            ApiBin dst = new ApiBin();
            dst.setIds(idsCopy);
            dst.setValues(valuesCopy);
            dst.setCount(src.count);
            dst.setTotal(src.total);

            apiBins[i] = dst;
        }

        return new Submission(apiBins, binCount);
    }
}
