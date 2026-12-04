package com.airbnb.lottie.a.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends f<Integer> {
    public b(List<com.airbnb.lottie.g.a<Integer>> list) {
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
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(com.airbnb.lottie.g.a<Integer> aVar, float f) {
        Integer num;
        if (aVar.aAS == null || aVar.aAT == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iIntValue = aVar.aAS.intValue();
        int iIntValue2 = aVar.aAT.intValue();
        return (this.awB == null || (num = (Integer) this.awB.b(aVar.atZ, aVar.aAV.floatValue(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), f, sc(), getProgress())) == null) ? Integer.valueOf(com.airbnb.lottie.f.b.b(f, iIntValue, iIntValue2)) : num;
    }
}
