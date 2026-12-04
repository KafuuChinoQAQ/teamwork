package com.airbnb.lottie.e;

import android.util.JsonReader;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class g {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dc  */
    static com.airbnb.lottie.c.b.b m(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        com.airbnb.lottie.c.b.b bVarX;
        String strNextString;
        jsonReader.beginObject();
        byte b2 = 2;
        int iNextInt = 2;
        while (true) {
            bVarX = null;
            if (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "ty":
                        strNextString = jsonReader.nextString();
                        break;
                    case "d":
                        iNextInt = jsonReader.nextInt();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                strNextString = null;
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                if (!strNextString.equals("el")) {
                    b2 = -1;
                } else {
                    b2 = 7;
                }
                break;
            case 3270:
                if (!strNextString.equals("fl")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case 3295:
                if (!strNextString.equals("gf")) {
                    b2 = -1;
                } else {
                    b2 = 4;
                }
                break;
            case 3307:
                if (!strNextString.equals("gr")) {
                    b2 = -1;
                } else {
                    b2 = 0;
                }
                break;
            case 3308:
                if (!strNextString.equals("gs")) {
                    b2 = -1;
                }
                break;
            case 3488:
                if (!strNextString.equals("mm")) {
                    b2 = -1;
                } else {
                    b2 = 11;
                }
                break;
            case 3633:
                if (!strNextString.equals("rc")) {
                    b2 = -1;
                } else {
                    b2 = 8;
                }
                break;
            case 3646:
                if (!strNextString.equals("rp")) {
                    b2 = -1;
                } else {
                    b2 = 12;
                }
                break;
            case 3669:
                if (!strNextString.equals("sh")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case 3679:
                if (!strNextString.equals("sr")) {
                    b2 = -1;
                } else {
                    b2 = 10;
                }
                break;
            case 3681:
                if (!strNextString.equals("st")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case 3705:
                if (!strNextString.equals("tm")) {
                    b2 = -1;
                } else {
                    b2 = 9;
                }
                break;
            case 3710:
                if (!strNextString.equals("tr")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                bVarX = af.x(jsonReader, eVar);
                break;
            case 1:
                bVarX = ah.z(jsonReader, eVar);
                break;
            case 2:
                bVarX = n.p(jsonReader, eVar);
                break;
            case 3:
                bVarX = ae.w(jsonReader, eVar);
                break;
            case 4:
                bVarX = m.o(jsonReader, eVar);
                break;
            case 5:
                bVarX = c.e(jsonReader, eVar);
                break;
            case 6:
                bVarX = ag.y(jsonReader, eVar);
                break;
            case 7:
                bVarX = e.b(jsonReader, eVar, iNextInt);
                break;
            case 8:
                bVarX = aa.u(jsonReader, eVar);
                break;
            case 9:
                bVarX = ai.A(jsonReader, eVar);
                break;
            case 10:
                bVarX = z.t(jsonReader, eVar);
                break;
            case 11:
                bVarX = v.e(jsonReader);
                eVar.at("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 12:
                bVarX = ab.v(jsonReader, eVar);
                break;
            default:
                Log.w("LOTTIE", "Unknown shape type " + strNextString);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return bVarX;
    }
}
