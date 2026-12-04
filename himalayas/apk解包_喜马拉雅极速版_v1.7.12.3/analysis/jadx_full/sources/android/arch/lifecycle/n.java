package android.arch.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public class n {
    private final a cj;
    private final o mViewModelStore;

    public interface a {
        <T extends m> T j(Class<T> cls);
    }

    public n(o oVar, a aVar) {
        this.cj = aVar;
        this.mViewModelStore = oVar;
    }

    public <T extends m> T i(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) a("android.arch.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <T extends m> T a(String str, Class<T> cls) {
        T t = (T) this.mViewModelStore.P(str);
        if (cls.isInstance(t)) {
            return t;
        }
        T t2 = (T) this.cj.j(cls);
        this.mViewModelStore.a(str, t2);
        return t2;
    }
}
