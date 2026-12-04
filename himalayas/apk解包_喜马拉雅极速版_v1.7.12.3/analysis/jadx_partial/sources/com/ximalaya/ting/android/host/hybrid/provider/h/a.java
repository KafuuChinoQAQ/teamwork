package com.ximalaya.ting.android.host.hybrid.provider.h;

import android.content.Context;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends com.ximalaya.ting.android.hybridview.e.c {
    protected static final String TAG = "a";
    protected static Context mContext = MainApplication.getMyApplicationContext();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.h.a$a, reason: collision with other inner class name */
    public static class C0214a {
        public d.a bNX = null;
        public Set<String> bNY = new HashSet();

        protected C0214a() {
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
    }

    @Deprecated
    public void gp(String str) {
        g.eQ(str);
    }

    @Deprecated
    public void gy(String str) {
        g.eQ(str);
    }
}
