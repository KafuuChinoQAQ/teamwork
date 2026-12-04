package com.ximalaya.ting.android.hybridview;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    private volatile boolean cEe;
    private Class<? extends com.ximalaya.ting.android.hybridview.e.f> cFB;
    private m cFC;
    private n cFD;
    private boolean isDebug;
    private Context mContext;

    private static class a {
        private static t cFE = new t();
    }

    private t() {
        this.cEe = false;
        this.isDebug = false;
        this.cFD = new com.ximalaya.ting.android.hybridview.a();
    }

    public static t ajh() {
        return a.cFE;
    }

    public void a(Context context, Class<? extends com.ximalaya.ting.android.hybridview.e.f> cls, m mVar) {
        this.mContext = context;
        this.cFB = cls;
        this.cFC = mVar;
        com.ximalaya.ting.android.hybridview.e.g.init();
    }

    public void aiQ() {
        Class<? extends com.ximalaya.ting.android.hybridview.e.f> cls;
        if (this.cEe || (cls = this.cFB) == null) {
            return;
        }
        try {
            cls.getConstructor(Application.class).newInstance(this.mContext);
            this.cEe = true;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public m aji() {
        return this.cFC;
    }

    public Context getContext() {
        return this.mContext;
    }

    public n ajj() {
        return this.cFD;
    }

    public void a(n nVar) {
        this.cFD = nVar;
    }
}
