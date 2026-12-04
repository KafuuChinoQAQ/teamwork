package com.bytedance.sdk.openadsdk.g;

import android.content.Context;
import android.location.Address;
import com.bytedance.sdk.openadsdk.core.i;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.bytedance.sdk.a.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f2098a = "sp_multi_ttadnet_config";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2099b;

    @Override // com.bytedance.sdk.a.c.b
    public Address a(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.a.c.b
    public String b() {
        return "openadsdk";
    }

    @Override // com.bytedance.sdk.a.c.b
    public String c() {
        return "android";
    }

    @Override // com.bytedance.sdk.a.c.b
    public int d() {
        return 2802;
    }

    public d(Context context) {
        this.f2099b = context;
    }

    @Override // com.bytedance.sdk.a.c.b
    public int a() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.a.c.b
    public String e() {
        return i.a(this.f2099b);
    }

    @Override // com.bytedance.sdk.a.c.b
    public String a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.d.a.b(this.f2098a, str, str2);
    }

    @Override // com.bytedance.sdk.a.c.b
    public void a(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(this.f2098a, entry.getKey(), (Integer) value);
                    } else if (value instanceof Long) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(this.f2098a, entry.getKey(), (Long) value);
                    } else if (value instanceof Float) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(this.f2098a, entry.getKey(), (Float) value);
                    } else if (value instanceof Boolean) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(this.f2098a, entry.getKey(), (Boolean) value);
                    } else if (value instanceof String) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a(this.f2098a, entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.a.c.b
    public String[] f() {
        return new String[]{"dm.toutiao.com", "dm.bytedance.com", "dm.pstatp.com"};
    }
}
