package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class z {
    static com.airbnb.lottie.c.b.i t(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.b.i.a aVarFb = null;
        com.airbnb.lottie.c.a.b bVarA = null;
        com.airbnb.lottie.c.a.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.c.a.b bVarA2 = null;
        com.airbnb.lottie.c.a.b bVarF = null;
        com.airbnb.lottie.c.a.b bVarF2 = null;
        com.airbnb.lottie.c.a.b bVarA3 = null;
        com.airbnb.lottie.c.a.b bVarA4 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "sy":
                    aVarFb = com.airbnb.lottie.c.b.i.a.fb(jsonReader.nextInt());
                    break;
                case "pt":
                    bVarA = d.a(jsonReader, eVar, false);
                    break;
                case "p":
                    mVarB = a.b(jsonReader, eVar);
                    break;
                case "r":
                    bVarA2 = d.a(jsonReader, eVar, false);
                    break;
                case "or":
                    bVarF2 = d.f(jsonReader, eVar);
                    break;
                case "os":
                    bVarA4 = d.a(jsonReader, eVar, false);
                    break;
                case "ir":
                    bVarF = d.f(jsonReader, eVar);
                    break;
                case "is":
                    bVarA3 = d.a(jsonReader, eVar, false);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.i(strNextString, aVarFb, bVarA, mVarB, bVarA2, bVarF, bVarF2, bVarA3, bVarA4);
    }
}
