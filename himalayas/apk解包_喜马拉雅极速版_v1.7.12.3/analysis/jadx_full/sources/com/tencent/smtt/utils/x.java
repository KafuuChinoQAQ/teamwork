package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f3881a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f3882b = null;

    class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3884b;
        private long c;
        private long d;

        a(String str, long j, long j2) {
            this.f3884b = str;
            this.c = j;
            this.d = j2;
        }

        long a() {
            return this.c;
        }

        long b() {
            return this.d;
        }
    }

    class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, a> f3886b = new HashMap();

        b(File file) {
            this.f3886b.clear();
            a(file);
        }

        private void a(File file) {
            if (!file.isDirectory()) {
                if (file.isFile()) {
                    a(file.getName(), file.length(), file.lastModified());
                    return;
                }
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null || Build.VERSION.SDK_INT < 26) {
                for (File file2 : fileArrListFiles) {
                    a(file2);
                }
            }
        }

        private void a(String str, long j, long j2) {
            if (str == null || str.length() <= 0 || j <= 0 || j2 <= 0) {
                return;
            }
            a aVar = x.this.new a(str, j, j2);
            if (this.f3886b.containsKey(str)) {
                return;
            }
            this.f3886b.put(str, aVar);
        }

        Map<String, a> a() {
            return this.f3886b;
        }
    }

    private boolean a(b bVar, b bVar2) {
        if (bVar == null || bVar.a() == null || bVar2 == null || bVar2.a() == null) {
            return false;
        }
        Map<String, a> mapA = bVar.a();
        Map<String, a> mapA2 = bVar2.a();
        for (Map.Entry<String, a> entry : mapA.entrySet()) {
            String key = entry.getKey();
            a value = entry.getValue();
            if (mapA2.containsKey(key)) {
                a aVar = mapA2.get(key);
                if (value.a() != aVar.a() || value.b() != aVar.b()) {
                }
            }
            return false;
        }
        return true;
    }

    public void a(File file) {
        this.f3881a = new b(file);
    }

    public boolean a() {
        b bVar = this.f3882b;
        return bVar != null && this.f3881a != null && bVar.a().size() == this.f3881a.a().size() && a(this.f3881a, this.f3882b);
    }

    public void b(File file) {
        this.f3882b = new b(file);
    }
}
