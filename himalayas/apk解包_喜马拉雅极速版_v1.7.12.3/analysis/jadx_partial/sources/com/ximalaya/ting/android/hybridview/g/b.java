package com.ximalaya.ting.android.hybridview.g;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private InterfaceC0271b cIS;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.g.b$b, reason: collision with other inner class name */
    public interface InterfaceC0271b {
        void e(String str, Map<String, Object> map);
    }

    private static class a {
        private static final b cIT = new b();
    }

    public static b akv() {
        return a.cIT;
    }

    private b() {
    }

    public void a(InterfaceC0271b interfaceC0271b) {
        this.cIS = interfaceC0271b;
    }

    public void l(String str, Map<String, Object> map) {
        InterfaceC0271b interfaceC0271b = this.cIS;
        if (interfaceC0271b != null) {
            interfaceC0271b.e(str, map);
        }
    }
}
