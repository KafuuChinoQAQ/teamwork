package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class n {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    static com.airbnb.lottie.c.b.e p(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        com.airbnb.lottie.c.b.f fVar = null;
        com.airbnb.lottie.c.a.c cVarA = null;
        com.airbnb.lottie.c.a.d dVarG = null;
        com.airbnb.lottie.c.a.f fVarH = null;
        com.airbnb.lottie.c.a.f fVarH2 = null;
        com.airbnb.lottie.c.a.b bVarF = null;
        com.airbnb.lottie.c.b.p.a aVar = null;
        com.airbnb.lottie.c.b.p.b bVar = null;
        float fNextDouble = 0.0f;
        com.airbnb.lottie.c.a.b bVar2 = null;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        switch (jsonReader.nextName()) {
                            case "p":
                                iNextInt = jsonReader.nextInt();
                                break;
                            case "k":
                                cVarA = d.a(jsonReader, eVar, iNextInt);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    dVarG = d.g(jsonReader, eVar);
                    break;
                case "t":
                    fVar = jsonReader.nextInt() == 1 ? com.airbnb.lottie.c.b.f.Linear : com.airbnb.lottie.c.b.f.Radial;
                    break;
                case "s":
                    fVarH = d.h(jsonReader, eVar);
                    break;
                case "e":
                    fVarH2 = d.h(jsonReader, eVar);
                    break;
                case "w":
                    bVarF = d.f(jsonReader, eVar);
                    break;
                case "lc":
                    aVar = com.airbnb.lottie.c.b.p.a.values()[jsonReader.nextInt() - 1];
                    break;
                case "lj":
                    bVar = com.airbnb.lottie.c.b.p.b.values()[jsonReader.nextInt() - 1];
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String strNextString2 = null;
                        com.airbnb.lottie.c.a.b bVarF2 = null;
                        while (jsonReader.hasNext()) {
                            com.airbnb.lottie.c.a.b bVar3 = bVar2;
                            switch (jsonReader.nextName()) {
                                case "n":
                                    strNextString2 = jsonReader.nextString();
                                    break;
                                case "v":
                                    bVarF2 = d.f(jsonReader, eVar);
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                            bVar2 = bVar3;
                        }
                        com.airbnb.lottie.c.a.b bVar4 = bVar2;
                        jsonReader.endObject();
                        if (strNextString2.equals("o")) {
                            bVar2 = bVarF2;
                        } else {
                            if (strNextString2.equals(com.umeng.commonsdk.proguard.e.am) || strNextString2.equals("g")) {
                                arrayList.add(bVarF2);
                            }
                            bVar2 = bVar4;
                        }
                    }
                    com.airbnb.lottie.c.a.b bVar5 = bVar2;
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    bVar2 = bVar5;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.airbnb.lottie.c.b.e(strNextString, fVar, cVarA, dVarG, fVarH, fVarH2, bVarF, aVar, bVar, fNextDouble, arrayList, bVar2);
    }
}
