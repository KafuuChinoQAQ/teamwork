package a.b.b;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final g dGD;
    private static final a.c.a[] dGE;

    static {
        g gVar = null;
        try {
            gVar = (g) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException unused) {
        } catch (ClassNotFoundException unused2) {
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
        if (gVar == null) {
            gVar = new g();
        }
        dGD = gVar;
        dGE = new a.c.a[0];
    }

    public static String a(d dVar) {
        return dGD.a(dVar);
    }
}
