package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class e {
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    static com.airbnb.lottie.c.b.a b(JsonReader jsonReader, com.airbnb.lottie.e eVar, int i) throws IOException {
        String strNextString = null;
        boolean z = i == 3;
        com.airbnb.lottie.c.a.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.c.a.f fVarH = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "p":
                    mVarB = a.b(jsonReader, eVar);
                    break;
                case "s":
                    fVarH = d.h(jsonReader, eVar);
                    break;
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.a(strNextString, mVarB, fVarH, z);
    }
}
