package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class o implements aj<Integer> {
    public static final o aAy = new o();

    private o() {
    }

    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer b(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(p.c(jsonReader) * f));
    }
}
