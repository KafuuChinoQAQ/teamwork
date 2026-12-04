package a.b.b;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public String a(d dVar) {
        return a((b) dVar);
    }

    public String a(b bVar) {
        String string = bVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
