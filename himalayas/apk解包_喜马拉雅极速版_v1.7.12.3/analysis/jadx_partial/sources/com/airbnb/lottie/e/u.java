package com.airbnb.lottie.e;

import android.util.JsonReader;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class u {
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    static com.airbnb.lottie.c.b.g r(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.beginObject();
        com.airbnb.lottie.c.b.g.a aVar = null;
        com.airbnb.lottie.c.a.h hVarJ = null;
        com.airbnb.lottie.c.a.d dVarG = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            switch (strNextName) {
                case "mode":
                    switch (jsonReader.nextString()) {
                        case "a":
                            aVar = com.airbnb.lottie.c.b.g.a.MaskModeAdd;
                            break;
                        case "s":
                            aVar = com.airbnb.lottie.c.b.g.a.MaskModeSubtract;
                            break;
                        case "i":
                            eVar.at("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = com.airbnb.lottie.c.b.g.a.MaskModeIntersect;
                            break;
                        default:
                            Log.w("LOTTIE", "Unknown mask mode " + strNextName + ". Defaulting to Add.");
                            aVar = com.airbnb.lottie.c.b.g.a.MaskModeAdd;
                            break;
                    }
                    break;
                case "pt":
                    hVarJ = d.j(jsonReader, eVar);
                    break;
                case "o":
                    dVarG = d.g(jsonReader, eVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.airbnb.lottie.c.b.g(aVar, hVarJ, dVarG);
    }
}
