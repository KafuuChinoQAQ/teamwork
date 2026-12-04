package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ad implements aj<com.airbnb.lottie.c.b.l> {
    public static final ad aAE = new ad();

    private ad() {
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.c.b.l b(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "v":
                    listF = p.f(jsonReader, f);
                    break;
                case "i":
                    listF2 = p.f(jsonReader, f);
                    break;
                case "o":
                    listF3 = p.f(jsonReader, f);
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new com.airbnb.lottie.c.b.l(new PointF(), false, Collections.emptyList());
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listF.get(i);
            int i2 = i - 1;
            arrayList.add(new com.airbnb.lottie.c.a(com.airbnb.lottie.f.e.a(listF.get(i2), listF3.get(i2)), com.airbnb.lottie.f.e.a(pointF2, listF2.get(i)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listF.get(0);
            int i3 = size - 1;
            arrayList.add(new com.airbnb.lottie.c.a(com.airbnb.lottie.f.e.a(listF.get(i3), listF3.get(i3)), com.airbnb.lottie.f.e.a(pointF3, listF2.get(0)), pointF3));
        }
        return new com.airbnb.lottie.c.b.l(pointF, zNextBoolean, arrayList);
    }
}
