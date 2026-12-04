package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class aa {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static com.airbnb.lottie.c.b.j u(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strNextString = null;
        com.airbnb.lottie.c.a.m<PointF, PointF> mVarB = null;
        com.airbnb.lottie.c.a.f fVarH = null;
        com.airbnb.lottie.c.a.b bVarF = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != 112) {
                if (iHashCode != 3519) {
                    switch (iHashCode) {
                        case 114:
                            if (strNextName.equals("r")) {
                                b2 = 3;
                            }
                            break;
                        case 115:
                            if (strNextName.equals(com.umeng.commonsdk.proguard.e.ap)) {
                                b2 = 2;
                            }
                            break;
                    }
                } else if (strNextName.equals("nm")) {
                    b2 = 0;
                }
            } else if (strNextName.equals(com.umeng.commonsdk.proguard.e.ao)) {
                b2 = 1;
            }
            switch (b2) {
                case 0:
                    strNextString = jsonReader.nextString();
                    break;
                case 1:
                    mVarB = a.b(jsonReader, eVar);
                    break;
                case 2:
                    fVarH = d.h(jsonReader, eVar);
                    break;
                case 3:
                    bVarF = d.f(jsonReader, eVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.j(strNextString, mVarB, fVarH, bVarF);
    }
}
