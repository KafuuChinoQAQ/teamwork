package com.ximalaya.ting.android.host.hybrid.providerSdk.p.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.opensdk.util.d;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    public interface a {
        String hh(String str);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0223b {
        void a(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Map<String, String>> cVar);
    }

    public static InterfaceC0223b hg(String str) {
        if ("md5".equalsIgnoreCase(str)) {
            return new c(new a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.1
                @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.a
                public String hh(String str2) {
                    return !TextUtils.isEmpty(str2) ? d.lG(str2) : "";
                }
            });
        }
        if ("sha1".equalsIgnoreCase(str)) {
            return new c(new a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.2
                @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.a
                public String hh(String str2) {
                    return !TextUtils.isEmpty(str2) ? d.lI(str2) : "";
                }
            });
        }
        if ("rsa".equalsIgnoreCase(str)) {
            return new c(new a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.3
                @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.p.a.b.a
                public String hh(String str2) {
                    return !TextUtils.isEmpty(str2) ? EncryptUtil.bH(MainApplication.getMyApplicationContext()).encryptByPublicKeyNative(str2) : "";
                }
            });
        }
        return null;
    }
}
