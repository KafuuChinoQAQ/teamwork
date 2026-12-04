package com.airbnb.lottie.e;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class r {
    static <T> List<com.airbnb.lottie.g.a<T>> a(JsonReader jsonReader, com.airbnb.lottie.e eVar, float f, aj<T> ajVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            eVar.at("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            byte b2 = -1;
            if (strNextName.hashCode() == 107 && strNextName.equals("k")) {
                b2 = 0;
            }
            if (b2 == 0) {
                if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                    jsonReader.beginArray();
                    if (jsonReader.peek() == JsonToken.NUMBER) {
                        arrayList.add(q.a(jsonReader, eVar, f, ajVar, false));
                    } else {
                        while (jsonReader.hasNext()) {
                            arrayList.add(q.a(jsonReader, eVar, f, ajVar, true));
                        }
                    }
                    jsonReader.endArray();
                } else {
                    arrayList.add(q.a(jsonReader, eVar, f, ajVar, false));
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        r(arrayList);
        return arrayList;
    }

    public static void r(List<? extends com.airbnb.lottie.g.a<?>> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.airbnb.lottie.g.a<?> aVar = list.get(i2);
            i2++;
            aVar.aAV = Float.valueOf(list.get(i2).atZ);
        }
        com.airbnb.lottie.g.a<?> aVar2 = list.get(i);
        if (aVar2.aAS == 0) {
            list.remove(aVar2);
        }
    }
}
