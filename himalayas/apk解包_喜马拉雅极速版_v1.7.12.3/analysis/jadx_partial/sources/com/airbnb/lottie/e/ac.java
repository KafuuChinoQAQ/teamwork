package com.airbnb.lottie.e;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ac implements aj<com.airbnb.lottie.g.d> {
    public static final ac aAD = new ac();

    private ac() {
    }

    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.g.d b(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new com.airbnb.lottie.g.d((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
