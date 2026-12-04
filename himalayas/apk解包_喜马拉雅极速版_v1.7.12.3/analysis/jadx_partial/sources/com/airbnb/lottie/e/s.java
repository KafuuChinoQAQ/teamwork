package com.airbnb.lottie.e;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.umeng.commonsdk.proguard.ap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class s {
    public static com.airbnb.lottie.c.c.d d(com.airbnb.lottie.e eVar) {
        Rect bounds = eVar.getBounds();
        return new com.airbnb.lottie.c.c.d(Collections.emptyList(), eVar, "__container", -1L, com.airbnb.lottie.c.c.d.a.PreComp, -1L, null, Collections.emptyList(), new com.airbnb.lottie.c.a.l(), 0, 0, 0, 0.0f, 0.0f, bounds.width(), bounds.height(), null, null, Collections.emptyList(), com.airbnb.lottie.c.c.d.b.None, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x023d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0149  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.airbnb.lottie.c.c.d q(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList;
        float f;
        byte b2;
        com.airbnb.lottie.c.c.d.b bVar = com.airbnb.lottie.c.c.d.b.None;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        boolean z = false;
        com.airbnb.lottie.c.c.d.b bVar2 = bVar;
        com.airbnb.lottie.c.c.d.a aVar = null;
        String strNextString = null;
        com.airbnb.lottie.c.a.l lVarE = null;
        com.airbnb.lottie.c.a.j jVarK = null;
        com.airbnb.lottie.c.a.k kVarC = null;
        com.airbnb.lottie.c.a.b bVarA = null;
        long jNextInt = 0;
        long jNextInt2 = -1;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 1.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        int iNextInt3 = 0;
        int iNextInt4 = 0;
        float fNextDouble3 = 0.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        float fNextDouble4 = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (!strNextName.equals("parent")) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case -903568142:
                    if (!strNextName.equals("shapes")) {
                        b2 = -1;
                    } else {
                        b2 = 11;
                    }
                    break;
                case 104:
                    if (!strNextName.equals("h")) {
                        b2 = -1;
                    } else {
                        b2 = 17;
                    }
                    break;
                case 116:
                    if (!strNextName.equals(com.umeng.commonsdk.proguard.e.ar)) {
                        b2 = -1;
                    } else {
                        b2 = 12;
                    }
                    break;
                case 119:
                    if (!strNextName.equals("w")) {
                        b2 = -1;
                    } else {
                        b2 = ap.n;
                    }
                    break;
                case 3177:
                    if (!strNextName.equals("cl")) {
                        b2 = -1;
                    } else {
                        b2 = 21;
                    }
                    break;
                case 3233:
                    if (!strNextName.equals("ef")) {
                        b2 = -1;
                    } else {
                        b2 = ap.k;
                    }
                    break;
                case 3367:
                    if (!strNextName.equals("ip")) {
                        b2 = -1;
                    } else {
                        b2 = 18;
                    }
                    break;
                case 3432:
                    if (!strNextName.equals("ks")) {
                        b2 = -1;
                    } else {
                        b2 = 8;
                    }
                    break;
                case 3519:
                    if (!strNextName.equals("nm")) {
                        b2 = -1;
                    } else {
                        b2 = 0;
                    }
                    break;
                case 3553:
                    if (!strNextName.equals("op")) {
                        b2 = -1;
                    } else {
                        b2 = 19;
                    }
                    break;
                case 3664:
                    if (!strNextName.equals("sc")) {
                        b2 = -1;
                    } else {
                        b2 = 7;
                    }
                    break;
                case 3669:
                    if (!strNextName.equals("sh")) {
                        b2 = -1;
                    } else {
                        b2 = 6;
                    }
                    break;
                case 3679:
                    if (!strNextName.equals("sr")) {
                        b2 = -1;
                    } else {
                        b2 = ap.l;
                    }
                    break;
                case 3681:
                    if (!strNextName.equals("st")) {
                        b2 = -1;
                    } else {
                        b2 = ap.m;
                    }
                    break;
                case 3684:
                    if (!strNextName.equals("sw")) {
                        b2 = -1;
                    } else {
                        b2 = 5;
                    }
                    break;
                case 3705:
                    if (!strNextName.equals("tm")) {
                        b2 = -1;
                    } else {
                        b2 = 20;
                    }
                    break;
                case 3712:
                    if (!strNextName.equals("tt")) {
                        b2 = -1;
                    } else {
                        b2 = 9;
                    }
                    break;
                case 3717:
                    if (!strNextName.equals("ty")) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case 104415:
                    if (!strNextName.equals("ind")) {
                        b2 = -1;
                    } else {
                        b2 = 1;
                    }
                    break;
                case 108390670:
                    if (!strNextName.equals("refId")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case 1441620890:
                    if (!strNextName.equals("masksProperties")) {
                        b2 = -1;
                    } else {
                        b2 = 10;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 1:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 2:
                    strNextString = jsonReader.nextString();
                    break;
                case 3:
                    int iNextInt5 = jsonReader.nextInt();
                    if (iNextInt5 < com.airbnb.lottie.c.c.d.a.Unknown.ordinal()) {
                        aVar = com.airbnb.lottie.c.c.d.a.values()[iNextInt5];
                    } else {
                        aVar = com.airbnb.lottie.c.c.d.a.Unknown;
                    }
                    break;
                case 4:
                    jNextInt2 = jsonReader.nextInt();
                    break;
                case 5:
                    iNextInt = (int) (jsonReader.nextInt() * com.airbnb.lottie.f.f.tZ());
                    break;
                case 6:
                    iNextInt2 = (int) (jsonReader.nextInt() * com.airbnb.lottie.f.f.tZ());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case 8:
                    lVarE = c.e(jsonReader, eVar);
                    break;
                case 9:
                    bVar2 = com.airbnb.lottie.c.c.d.b.values()[jsonReader.nextInt()];
                    break;
                case 10:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(u.r(jsonReader, eVar));
                    }
                    jsonReader.endArray();
                    break;
                case 11:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.airbnb.lottie.c.b.b bVarM = g.m(jsonReader, eVar);
                        if (bVarM != null) {
                            arrayList3.add(bVarM);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 12:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        switch (jsonReader.nextName()) {
                            case "d":
                                jVarK = d.k(jsonReader, eVar);
                                break;
                            case "a":
                                jsonReader.beginArray();
                                if (jsonReader.hasNext()) {
                                    kVarC = b.c(jsonReader, eVar);
                                }
                                while (jsonReader.hasNext()) {
                                    jsonReader.skipValue();
                                }
                                jsonReader.endArray();
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 13:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            if (((strNextName2.hashCode() == 3519 && strNextName2.equals("nm")) ? (byte) 0 : (byte) -1) == 0) {
                                arrayList4.add(jsonReader.nextString());
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    eVar.at("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    break;
                case 14:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case 15:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case 16:
                    iNextInt3 = (int) (jsonReader.nextInt() * com.airbnb.lottie.f.f.tZ());
                    break;
                case 17:
                    iNextInt4 = (int) (jsonReader.nextInt() * com.airbnb.lottie.f.f.tZ());
                    break;
                case 18:
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case 19:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 20:
                    bVarA = d.a(jsonReader, eVar, z);
                    break;
                case 21:
                    strNextString3 = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            z = false;
        }
        jsonReader.endObject();
        float f2 = fNextDouble4 / fNextDouble2;
        float fRt = fNextDouble / fNextDouble2;
        ArrayList arrayList5 = new ArrayList();
        if (f2 > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new com.airbnb.lottie.g.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(f2)));
            f = 0.0f;
        } else {
            arrayList = arrayList5;
            f = 0.0f;
        }
        if (fRt <= f) {
            fRt = eVar.rt();
        }
        arrayList.add(new com.airbnb.lottie.g.a(eVar, Float.valueOf(1.0f), Float.valueOf(1.0f), null, f2, Float.valueOf(fRt)));
        arrayList.add(new com.airbnb.lottie.g.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, fRt, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            eVar.at("Convert your Illustrator layers to shape layers.");
        }
        return new com.airbnb.lottie.c.c.d(arrayList3, eVar, strNextString2, jNextInt, aVar, jNextInt2, strNextString, arrayList2, lVarE, iNextInt, iNextInt2, color, fNextDouble2, fNextDouble3, iNextInt3, iNextInt4, jVarK, kVarC, arrayList, bVar2, bVarA);
    }
}
