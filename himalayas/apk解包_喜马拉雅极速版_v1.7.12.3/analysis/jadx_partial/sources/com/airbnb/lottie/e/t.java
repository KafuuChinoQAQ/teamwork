package com.airbnb.lottie.e;

import android.graphics.Rect;
import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class t {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    public static com.airbnb.lottie.e d(JsonReader jsonReader) throws IOException {
        float fTZ = com.airbnb.lottie.f.f.tZ();
        android.support.v4.f.f<com.airbnb.lottie.c.c.d> fVar = new android.support.v4.f.f<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        android.support.v4.f.n<com.airbnb.lottie.c.d> nVar = new android.support.v4.f.n<>();
        com.airbnb.lottie.e eVar = new com.airbnb.lottie.e();
        jsonReader.beginObject();
        int iNextInt = 0;
        int iNextInt2 = 0;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "w":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "h":
                    iNextInt2 = jsonReader.nextInt();
                    break;
                case "ip":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "op":
                    fNextDouble2 = ((float) jsonReader.nextDouble()) - 0.01f;
                    break;
                case "fr":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case "v":
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (!com.airbnb.lottie.f.f.a(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        eVar.at("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    } else {
                        break;
                    }
                    break;
                case "layers":
                    a(jsonReader, eVar, arrayList, fVar);
                    break;
                case "assets":
                    a(jsonReader, eVar, map, map2);
                    break;
                case "fonts":
                    a(jsonReader, map3);
                    break;
                case "chars":
                    a(jsonReader, eVar, nVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            map3 = map3;
            nVar = nVar;
        }
        jsonReader.endObject();
        eVar.a(new Rect(0, 0, (int) (iNextInt * fTZ), (int) (iNextInt2 * fTZ)), fNextDouble, fNextDouble2, fNextDouble3, arrayList, fVar, map, map2, nVar, map3);
        return eVar;
    }

    private static void a(JsonReader jsonReader, com.airbnb.lottie.e eVar, List<com.airbnb.lottie.c.c.d> list, android.support.v4.f.f<com.airbnb.lottie.c.c.d> fVar) throws IOException {
        jsonReader.beginArray();
        int i = 0;
        while (jsonReader.hasNext()) {
            com.airbnb.lottie.c.c.d dVarQ = s.q(jsonReader, eVar);
            if (dVarQ.tz() == com.airbnb.lottie.c.c.d.a.Image) {
                i++;
            }
            list.add(dVarQ);
            fVar.put(dVarQ.getId(), dVarQ);
            if (i > 4) {
                com.airbnb.lottie.d.ar("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    private static void a(JsonReader jsonReader, com.airbnb.lottie.e eVar, Map<String, List<com.airbnb.lottie.c.c.d>> map, Map<String, com.airbnb.lottie.h> map2) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            android.support.v4.f.f fVar = new android.support.v4.f.f();
            jsonReader.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            int iNextInt = 0;
            int iNextInt2 = 0;
            while (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "id":
                        strNextString = jsonReader.nextString();
                        break;
                    case "layers":
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.airbnb.lottie.c.c.d dVarQ = s.q(jsonReader, eVar);
                            fVar.put(dVarQ.getId(), dVarQ);
                            arrayList.add(dVarQ);
                        }
                        jsonReader.endArray();
                        break;
                    case "w":
                        iNextInt = jsonReader.nextInt();
                        break;
                    case "h":
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case "p":
                        strNextString2 = jsonReader.nextString();
                        break;
                    case "u":
                        strNextString3 = jsonReader.nextString();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            if (strNextString2 != null) {
                com.airbnb.lottie.h hVar = new com.airbnb.lottie.h(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3);
                map2.put(hVar.getId(), hVar);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        jsonReader.endArray();
    }

    private static void a(JsonReader jsonReader, Map<String, com.airbnb.lottie.c.c> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            if (strNextName.hashCode() == 3322014 && strNextName.equals("list")) {
                b2 = 0;
            }
            if (b2 == 0) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.airbnb.lottie.c.c cVarA = k.a(jsonReader);
                    map.put(cVarA.getName(), cVarA);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    private static void a(JsonReader jsonReader, com.airbnb.lottie.e eVar, android.support.v4.f.n<com.airbnb.lottie.c.d> nVar) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.airbnb.lottie.c.d dVarN = j.n(jsonReader, eVar);
            nVar.put(dVarN.hashCode(), dVarN);
        }
        jsonReader.endArray();
    }
}
