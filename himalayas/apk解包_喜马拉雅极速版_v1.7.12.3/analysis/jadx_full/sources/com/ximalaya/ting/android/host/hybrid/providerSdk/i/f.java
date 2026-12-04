package com.ximalaya.ting.android.host.hybrid.providerSdk.i;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.view.h;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        TextView textViewI = i(pVar);
        if (textViewI == null) {
            aVar.b(z.g(-1L, "titleView is null"));
            return;
        }
        String strOptString = jSONObject.optString(Message.TITLE);
        boolean zOptBoolean = jSONObject.optBoolean("clickable", false);
        if (!TextUtils.isEmpty(strOptString)) {
            textViewI.setText(strOptString);
            textViewI.setVisibility(0);
        }
        if (zOptBoolean) {
            textViewI.setOnClickListener(new AnonymousClass1(aVar));
            com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
        } else {
            aVar.b(z.ajq());
            textViewI.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.i.f$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.hybridview.e.d.a bNi;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SetTitleAction.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.providerSdk.nav.SetTitleAction$1", "android.view.View", "v", "", "void"), 51);
        }

        AnonymousClass1(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
            this.bNi = aVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            anonymousClass1.bNi.b(z.ajq());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        TextView textViewI = i(pVar);
        if (textViewI != null) {
            textViewI.setOnClickListener(null);
        }
    }

    private TextView i(p pVar) {
        View contentView;
        if (pVar == null) {
            return null;
        }
        h titleView = pVar.getTitleView();
        boolean z = titleView instanceof com.ximalaya.ting.android.hybridview.view.g;
        if (titleView == null || (contentView = titleView.getContentView()) == null) {
            return null;
        }
        if (!z) {
            return (TextView) contentView.findViewById(com.ximalaya.ting.android.host.a.e.comp_actionbar_title);
        }
        return (TextView) contentView.findViewById(com.ximalaya.ting.android.host.a.e.comp_actionbar_fade_title);
    }
}
