package com.airbnb.lottie.a.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k extends f<com.airbnb.lottie.g.d> {
    public k(List<com.airbnb.lottie.g.a<com.airbnb.lottie.g.d>> list) {
        super(list);
    }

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
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.g.d a(com.airbnb.lottie.g.a<com.airbnb.lottie.g.d> aVar, float f) {
        com.airbnb.lottie.g.d dVar;
        if (aVar.aAS == null || aVar.aAT == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.airbnb.lottie.g.d dVar2 = aVar.aAS;
        com.airbnb.lottie.g.d dVar3 = aVar.aAT;
        return (this.awB == null || (dVar = (com.airbnb.lottie.g.d) this.awB.b(aVar.atZ, aVar.aAV.floatValue(), dVar2, dVar3, f, sc(), getProgress())) == null) ? new com.airbnb.lottie.g.d(com.airbnb.lottie.f.e.a(dVar2.getScaleX(), dVar3.getScaleX(), f), com.airbnb.lottie.f.e.a(dVar2.getScaleY(), dVar3.getScaleY(), f)) : dVar;
    }
}
