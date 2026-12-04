package com.ximalaya.ting.android.host.fragment.other.web.js;

import android.content.Context;
import android.view.View;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.host.fragment.web.a.c;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    private NativeHybridFragment bIA;

    public a(Context context, com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        super(context, interfaceC0208a);
        this.bIA = (NativeHybridFragment) this.bIS.Oy();
    }

    public void onShare(final String str) {
        if (this.bIS == null || this.bIS.getActivity() == null) {
            return;
        }
        this.bIS.getActivity().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.bIA != null) {
                    a.this.bIA.Pl().jS(2);
                }
                a.this.go(str);
            }
        });
    }

    public void onShare() {
        if (this.bIS == null || this.bIS.getActivity() == null) {
            return;
        }
        this.bIS.getActivity().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.bIA != null) {
                    a.this.bIA.Pl().jS(2);
                }
                a.this.NV();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NV() {
        if (this.bIS.IX()) {
            this.bIS.NV();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void go(String str) {
        if (this.bIS.IX()) {
            this.bIS.a(new AnonymousClass3(str));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.web.js.a$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ String bIP;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("JSConfigModule.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.web.js.JSConfigModule$3", "android.view.View", "v", "", "void"), 74);
        }

        AnonymousClass3(String str) {
            this.bIP = str;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            a.this.X("", anonymousClass3.bIP);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void config(String str, String str2) {
        f(-1, "NotSupport", str);
    }

    private void f(int i, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", i);
            jSONObject.put("msg", str);
            X(jSONObject.toString(), str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
