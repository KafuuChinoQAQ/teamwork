package com.airbnb.lottie.e;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class x implements aj<PointF> {
    public static final x aAB = new x();

    private x() {
    }

    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public PointF b(JsonReader jsonReader, float f) throws IOException {
        return p.g(jsonReader, f);
    }
}
