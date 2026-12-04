package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class an extends k {
    private static byte[] i = {0};
    private static Map<String, String> j = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f3456a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3457b = 0;
    public byte[] c = null;
    public String d = "";
    public long e = 0;
    private String h = "";
    public String f = "";
    public Map<String, String> g = null;

    @Override // com.tencent.bugly.proguard.k
    public final void a(j jVar) {
        jVar.a(this.f3456a, 0);
        jVar.a(this.f3457b, 1);
        byte[] bArr = this.c;
        if (bArr != null) {
            jVar.a(bArr, 2);
        }
        String str = this.d;
        if (str != null) {
            jVar.a(str, 3);
        }
        jVar.a(this.e, 4);
        String str2 = this.h;
        if (str2 != null) {
            jVar.a(str2, 5);
        }
        String str3 = this.f;
        if (str3 != null) {
            jVar.a(str3, 6);
        }
        Map<String, String> map = this.g;
        if (map != null) {
            jVar.a((Map) map, 7);
        }
    }

    static {
        j.put("", "");
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(i iVar) {
        this.f3456a = iVar.a(this.f3456a, 0, true);
        this.f3457b = iVar.a(this.f3457b, 1, true);
        byte[] bArr = i;
        this.c = iVar.c(2, false);
        this.d = iVar.b(3, false);
        this.e = iVar.a(this.e, 4, false);
        this.h = iVar.b(5, false);
        this.f = iVar.b(6, false);
        this.g = (Map) iVar.a(j, 7, false);
    }
}
