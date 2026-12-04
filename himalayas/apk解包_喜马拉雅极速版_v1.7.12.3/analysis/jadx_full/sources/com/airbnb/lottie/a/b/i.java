package com.airbnb.lottie.a.b;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i extends f<PointF> {
    private final PointF awH;
    private final float[] awI;
    private h awJ;
    private PathMeasure awK;

    public i(List<? extends com.airbnb.lottie.g.a<PointF>> list) {
        super(list);
        this.awH = new PointF();
        this.awI = new float[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.airbnb.lottie.a.b.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public PointF a(com.airbnb.lottie.g.a<PointF> aVar, float f) {
        PointF pointF;
        h hVar = (h) aVar;
        Path path = hVar.getPath();
        if (path == null) {
            return aVar.aAS;
        }
        if (this.awB != null && (pointF = (PointF) this.awB.b(hVar.atZ, hVar.aAV.floatValue(), hVar.aAS, hVar.aAT, sc(), f, getProgress())) != null) {
            return pointF;
        }
        if (this.awJ != hVar) {
            this.awK = new PathMeasure(path, false);
            this.awJ = hVar;
        }
        PathMeasure pathMeasure = this.awK;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.awI, null);
        PointF pointF2 = this.awH;
        float[] fArr = this.awI;
        pointF2.set(fArr[0], fArr[1]);
        return this.awH;
    }
}
