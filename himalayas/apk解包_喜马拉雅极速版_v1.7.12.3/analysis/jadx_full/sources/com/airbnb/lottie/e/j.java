package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class j {
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    static com.airbnb.lottie.c.d n(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        double dNextDouble = 0.0d;
        double dNextDouble2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "ch":
                    cCharAt = jsonReader.nextString().charAt(0);
                    break;
                case "size":
                    dNextDouble = jsonReader.nextDouble();
                    break;
                case "w":
                    dNextDouble2 = jsonReader.nextDouble();
                    break;
                case "style":
                    strNextString = jsonReader.nextString();
                    break;
                case "fFamily":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "data":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if ("shapes".equals(jsonReader.nextName())) {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                arrayList.add((com.airbnb.lottie.c.b.n) g.m(jsonReader, eVar));
                            }
                            jsonReader.endArray();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.airbnb.lottie.c.d(arrayList, cCharAt, dNextDouble, dNextDouble2, strNextString, strNextString2);
    }
}
