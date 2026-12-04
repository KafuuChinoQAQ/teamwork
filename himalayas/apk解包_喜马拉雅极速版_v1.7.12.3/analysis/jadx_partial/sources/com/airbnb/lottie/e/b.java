package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static com.airbnb.lottie.c.a.k c(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.beginObject();
        com.airbnb.lottie.c.a.k kVarD = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            if (strNextName.hashCode() == 97 && strNextName.equals(com.umeng.commonsdk.proguard.e.al)) {
                b2 = 0;
            }
            if (b2 == 0) {
                kVarD = d(jsonReader, eVar);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return kVarD == null ? new com.airbnb.lottie.c.a.k(null, null, null, null) : kVarD;
    }

    private static com.airbnb.lottie.c.a.k d(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.beginObject();
        com.airbnb.lottie.c.a.a aVarL = null;
        com.airbnb.lottie.c.a.a aVarL2 = null;
        com.airbnb.lottie.c.a.b bVarF = null;
        com.airbnb.lottie.c.a.b bVarF2 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "fc":
                    aVarL = d.l(jsonReader, eVar);
                    break;
                case "sc":
                    aVarL2 = d.l(jsonReader, eVar);
                    break;
                case "sw":
                    bVarF = d.f(jsonReader, eVar);
                    break;
                case "t":
                    bVarF2 = d.f(jsonReader, eVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.airbnb.lottie.c.a.k(aVarL, aVarL2, bVarF, bVarF2);
    }
}
