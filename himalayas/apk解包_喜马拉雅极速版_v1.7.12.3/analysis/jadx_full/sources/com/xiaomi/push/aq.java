package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4505a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f148a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f149a = new HashMap();

    public String a() {
        return this.f148a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f4505a), this.f149a.toString(), this.f148a);
    }
}
