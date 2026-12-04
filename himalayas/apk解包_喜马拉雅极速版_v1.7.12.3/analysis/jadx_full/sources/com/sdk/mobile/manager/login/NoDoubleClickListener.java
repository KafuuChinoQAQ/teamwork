package com.sdk.mobile.manager.login;

import android.view.View;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.a.a.a;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class NoDoubleClickListener implements View.OnClickListener {
    public static final int MIN_CLICK_TIME = 1000;
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    private long lastClickTime = 0;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            NoDoubleClickListener.onClick_aroundBody0((NoDoubleClickListener) objArr2[0], (View) objArr2[1], (a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("<Unknown>", NoDoubleClickListener.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.sdk.mobile.manager.login.NoDoubleClickListener", "android.view.View", "arg0", "", "void"), 0);
    }

    static final void onClick_aroundBody0(NoDoubleClickListener noDoubleClickListener, View view, a aVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - noDoubleClickListener.lastClickTime) > 1000) {
            noDoubleClickListener.lastClickTime = jCurrentTimeMillis;
            noDoubleClickListener.onNoDoubleClick(view);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        a aVarA = b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public abstract void onNoDoubleClick(View view);
}
