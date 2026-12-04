package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ab {
    static com.airbnb.lottie.c.b.k v(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.a.b bVarA = null;
        com.airbnb.lottie.c.a.b bVarA2 = null;
        com.airbnb.lottie.c.a.l lVarE = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "c":
                    bVarA = d.a(jsonReader, eVar, false);
                    break;
                case "o":
                    bVarA2 = d.a(jsonReader, eVar, false);
                    break;
                case "tr":
                    lVarE = c.e(jsonReader, eVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.k(strNextString, bVarA, bVarA2, lVarE);
    }
}
