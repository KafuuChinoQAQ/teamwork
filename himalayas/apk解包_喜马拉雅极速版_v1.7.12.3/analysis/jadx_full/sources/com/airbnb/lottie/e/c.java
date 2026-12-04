package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    public static com.airbnb.lottie.c.a.l e(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        com.airbnb.lottie.c.a.e eVar2;
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        com.airbnb.lottie.c.a.e eVarA = null;
        com.airbnb.lottie.c.a.g gVarI = null;
        com.airbnb.lottie.c.a.d dVarG = null;
        com.airbnb.lottie.c.a.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.c.a.b bVarA = null;
        com.airbnb.lottie.c.a.b bVarA2 = null;
        com.airbnb.lottie.c.a.b bVarA3 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("k")) {
                            eVarA = a.a(jsonReader, eVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "p":
                    mVarB = a.b(jsonReader, eVar);
                    continue;
                    break;
                case "s":
                    gVarI = d.i(jsonReader, eVar);
                    continue;
                    break;
                case "rz":
                    eVar.at("Lottie doesn't support 3D layers.");
                    break;
                case "r":
                    break;
                case "o":
                    dVarG = d.g(jsonReader, eVar);
                    continue;
                    break;
                case "so":
                    bVarA2 = d.a(jsonReader, eVar, false);
                    continue;
                    break;
                case "eo":
                    bVarA3 = d.a(jsonReader, eVar, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            bVarA = d.a(jsonReader, eVar, false);
        }
        if (z) {
            jsonReader.endObject();
        }
        if (eVarA == null) {
            Log.w("LOTTIE", "Layer has no transform property. You may be using an unsupported layer type such as a camera.");
            eVar2 = new com.airbnb.lottie.c.a.e();
        } else {
            eVar2 = eVarA;
        }
        return new com.airbnb.lottie.c.a.l(eVar2, mVarB, gVarI == null ? new com.airbnb.lottie.c.a.g(new com.airbnb.lottie.g.d(1.0f, 1.0f)) : gVarI, bVarA, dVarG == null ? new com.airbnb.lottie.c.a.d() : dVarG, bVarA2, bVarA3);
    }
}
