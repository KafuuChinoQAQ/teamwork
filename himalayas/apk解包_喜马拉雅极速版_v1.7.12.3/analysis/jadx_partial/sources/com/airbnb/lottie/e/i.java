package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class i implements aj<Float> {
    public static final i aAw = new i();

    private i() {
    }

    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float b(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(p.c(jsonReader) * f);
    }
}
