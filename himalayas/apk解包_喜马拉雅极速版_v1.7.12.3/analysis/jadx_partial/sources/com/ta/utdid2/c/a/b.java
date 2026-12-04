package com.ta.utdid2.c.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public interface a {
        a a(String str);

        a a(String str, float f);

        a a(String str, int i);

        a a(String str, long j);

        a a(String str, String str2);

        a a(String str, boolean z);

        a b();

        boolean commit();
    }

    /* JADX INFO: renamed from: com.ta.utdid2.c.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0155b {
        void a(b bVar, String str);
    }

    a a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    boolean mo9a();

    Map<String, ?> getAll();

    long getLong(String str, long j);

    String getString(String str, String str2);
}
