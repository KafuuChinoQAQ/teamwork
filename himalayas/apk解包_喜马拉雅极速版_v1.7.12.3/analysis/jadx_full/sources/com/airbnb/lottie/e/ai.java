package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ai {
    static com.airbnb.lottie.c.b.q A(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.b.q.a aVarFc = null;
        com.airbnb.lottie.c.a.b bVarA = null;
        com.airbnb.lottie.c.a.b bVarA2 = null;
        com.airbnb.lottie.c.a.b bVarA3 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "s":
                    bVarA = d.a(jsonReader, eVar, false);
                    break;
                case "e":
                    bVarA2 = d.a(jsonReader, eVar, false);
                    break;
                case "o":
                    bVarA3 = d.a(jsonReader, eVar, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "m":
                    aVarFc = com.airbnb.lottie.c.b.q.a.fc(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.q(strNextString, aVarFc, bVarA, bVarA2, bVarA3);
    }
}
