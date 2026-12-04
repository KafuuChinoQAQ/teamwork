package com.airbnb.lottie.a.b;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class m extends a<PointF, PointF> {
    private final PointF awH;
    private final a<Float, Float> awN;
    private final a<Float, Float> awO;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.awH = new PointF();
        this.awN = aVar;
        this.awO = aVar2;
        setProgress(getProgress());
    }

    @Override // com.airbnb.lottie.a.b.a
    public void setProgress(float f) {
        this.awN.setProgress(f);
        this.awO.setProgress(f);
        this.awH.set(this.awN.getValue().floatValue(), this.awO.getValue().floatValue());
        for (int i = 0; i < this.awu.size(); i++) {
            this.awu.get(i).rN();
        }
    }

    @Override // com.airbnb.lottie.a.b.a
    /* JADX INFO: renamed from: sj, reason: merged with bridge method [inline-methods] */
    public PointF getValue() {
        return a(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.a.b.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public PointF a(com.airbnb.lottie.g.a<PointF> aVar, float f) {
        return this.awH;
    }
}
