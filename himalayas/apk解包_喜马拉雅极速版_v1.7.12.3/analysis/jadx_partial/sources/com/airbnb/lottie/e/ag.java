package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ag {
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    static com.airbnb.lottie.c.b.o y(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.a.h hVarJ = null;
        int iNextInt = 0;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "ks":
                    hVarJ = d.j(jsonReader, eVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.o(strNextString, iNextInt, hVarJ);
    }
}
