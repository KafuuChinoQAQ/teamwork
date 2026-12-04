package com.airbnb.lottie.e;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class w {
    static com.airbnb.lottie.a.b.h s(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.a.b.h(eVar, q.a(jsonReader, eVar, com.airbnb.lottie.f.f.tZ(), x.aAB, jsonReader.peek() == JsonToken.BEGIN_OBJECT));
    }
}
