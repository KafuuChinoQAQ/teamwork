package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class k {
    static com.airbnb.lottie.c.c a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        String strNextString3 = null;
        float fNextDouble = 0.0f;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "fFamily":
                    strNextString = jsonReader.nextString();
                    break;
                case "fName":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "fStyle":
                    strNextString3 = jsonReader.nextString();
                    break;
                case "ascent":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.airbnb.lottie.c.c(strNextString, strNextString2, strNextString3, fNextDouble);
    }
}
