package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.a.b.i;
import com.bytedance.sdk.a.b.j;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.ss.android.a.a.a.k;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.ss.android.a.a.a.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f2001a;

    public c(Context context) {
        this.f2001a = new WeakReference<>(context);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.a.a.a.e
    public void a(String str, String str2, final Map<String, Object> map, k kVar) {
        int i;
        p pVar;
        String strValueOf;
        boolean z = false;
        switch (str) {
            case "GET":
                i = 0;
                break;
            case "POST":
                i = 1;
                break;
            default:
                i = 0;
                break;
        }
        i iVarUU = i.uU();
        new j(i, str2, iVarUU) { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.c.1
            @Override // com.bytedance.sdk.a.d.c
            protected Map<String, String> c() throws com.bytedance.sdk.a.f.b {
                HashMap map2 = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    map2.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
                return map2;
            }
        }.build(com.bytedance.sdk.openadsdk.g.e.a(n.a()).d());
        try {
            pVar = iVarUU.get();
        } catch (Throwable unused) {
            pVar = null;
        }
        if (pVar != null && pVar.a()) {
            if (kVar != null) {
                kVar.a((String) pVar.f1294a);
                return;
            }
            return;
        }
        if (pVar != null && pVar.aFR != null) {
            z = true;
        }
        boolean z2 = !TextUtils.isEmpty(z ? pVar.aFR.getMessage() : null);
        if (kVar != null) {
            if (z2) {
                strValueOf = pVar.aFR.getMessage();
            } else {
                strValueOf = pVar != null ? String.valueOf(pVar.h) : "";
            }
            kVar.a(new Exception(strValueOf));
        }
    }
}
