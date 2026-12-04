package com.airbnb.lottie.a.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends f<Float> {
    public c(List<com.airbnb.lottie.g.a<Float>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float a(com.airbnb.lottie.g.a<Float> aVar, float f) {
        Float f2;
        if (aVar.aAS == null || aVar.aAT == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        return (this.awB == null || (f2 = (Float) this.awB.b(aVar.atZ, aVar.aAV.floatValue(), aVar.aAS, aVar.aAT, f, sc(), getProgress())) == null) ? Float.valueOf(com.airbnb.lottie.f.e.a(aVar.aAS.floatValue(), aVar.aAT.floatValue(), f)) : f2;
    }
}
