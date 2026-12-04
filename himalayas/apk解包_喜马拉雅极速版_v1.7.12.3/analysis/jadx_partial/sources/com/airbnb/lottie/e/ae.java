package com.airbnb.lottie.e;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ae {
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    static com.airbnb.lottie.c.b.m w(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.a.a aVarL = null;
        com.airbnb.lottie.c.a.d dVarG = null;
        int iNextInt = 1;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "c":
                    aVarL = d.l(jsonReader, eVar);
                    break;
                case "o":
                    dVarG = d.g(jsonReader, eVar);
                    break;
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.m(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarL, dVarG);
    }
}
