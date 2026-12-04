package com.airbnb.lottie.e;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l implements aj<com.airbnb.lottie.c.b.c> {
    private int aAx;

    public l(int i) {
        this.aAx = i;
    }

    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.c.b.c b(JsonReader jsonReader, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (z) {
            jsonReader.endArray();
        }
        if (this.aAx == -1) {
            this.aAx = arrayList.size() / 4;
        }
        int i = this.aAx;
        float[] fArr = new float[i];
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.aAx * 4; i4++) {
            int i5 = i4 / 4;
            double dFloatValue = arrayList.get(i4).floatValue();
            switch (i4 % 4) {
                case 0:
                    fArr[i5] = (float) dFloatValue;
                    break;
                case 1:
                    Double.isNaN(dFloatValue);
                    i2 = (int) (dFloatValue * 255.0d);
                    break;
                case 2:
                    Double.isNaN(dFloatValue);
                    i3 = (int) (dFloatValue * 255.0d);
                    break;
                case 3:
                    Double.isNaN(dFloatValue);
                    iArr[i5] = Color.argb(255, i2, i3, (int) (dFloatValue * 255.0d));
                    break;
            }
        }
        com.airbnb.lottie.c.b.c cVar = new com.airbnb.lottie.c.b.c(fArr, iArr);
        a(cVar, arrayList);
        return cVar;
    }

    private void a(com.airbnb.lottie.c.b.c cVar, List<Float> list) {
        int i = this.aAx * 4;
        if (list.size() <= i) {
            return;
        }
        int size = (list.size() - i) / 2;
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int i2 = 0;
        while (i < list.size()) {
            if (i % 2 == 0) {
                dArr[i2] = list.get(i).floatValue();
            } else {
                dArr2[i2] = list.get(i).floatValue();
                i2++;
            }
            i++;
        }
        for (int i3 = 0; i3 < cVar.getSize(); i3++) {
            int i4 = cVar.getColors()[i3];
            cVar.getColors()[i3] = Color.argb(a(cVar.sI()[i3], dArr, dArr2), Color.red(i4), Color.green(i4), Color.blue(i4));
        }
    }

    private int a(double d, double[] dArr, double[] dArr2) {
        for (int i = 1; i < dArr.length; i++) {
            int i2 = i - 1;
            double d2 = dArr[i2];
            double d3 = dArr[i];
            if (dArr[i] >= d) {
                return (int) (com.airbnb.lottie.f.e.a(dArr2[i2], dArr2[i], (d - d2) / (d3 - d2)) * 255.0d);
            }
        }
        return (int) (dArr2[dArr2.length - 1] * 255.0d);
    }
}
