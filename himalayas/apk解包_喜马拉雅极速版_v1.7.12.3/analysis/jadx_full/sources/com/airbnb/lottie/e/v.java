package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class v {
    static com.airbnb.lottie.c.b.h e(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.b.h.a aVarFa = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "mm":
                    aVarFa = com.airbnb.lottie.c.b.h.a.fa(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.h(strNextString, aVarFa);
    }
}
