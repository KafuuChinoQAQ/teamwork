package com.chuanglan.shanyan_sdk.c;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static volatile k aIg;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Resources aIh;
    private LayoutInflater aIi;
    private Context e;
    private int h = 0;

    static {
        ajc$preClinit();
        aIg = null;
    }

    private k(Context context) {
        this.e = null;
        if (context != null) {
            this.e = context.getApplicationContext();
        }
        this.aIh = this.e.getResources();
        this.aIi = LayoutInflater.from(this.e);
    }

    static final View a(k kVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", k.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 0);
    }

    public static k az(Context context) {
        if (aIg == null) {
            try {
                aIg = new k(context);
            } catch (Exception e) {
                e.printStackTrace();
                j.b("ExceptionTask", "LCMResource()Exception == " + e.toString());
            }
        }
        return aIg;
    }

    public Drawable a(String str) {
        int identifier;
        Resources resources = this.aIh;
        if (resources == null || (identifier = resources.getIdentifier(str, "drawable", this.e.getPackageName())) == 0) {
            return null;
        }
        return this.aIh.getDrawable(identifier);
    }

    public View bb(String str) {
        Resources resources = this.aIh;
        if (resources != null) {
            int identifier = resources.getIdentifier(str, "layout", this.e.getPackageName());
            LayoutInflater layoutInflater = this.aIi;
            if (layoutInflater != null && identifier != 0) {
                return (View) com.ximalaya.a.c.Hm().a(new l(new Object[]{this, layoutInflater, org.a.b.a.b.pc(identifier), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(identifier), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            }
        }
        return null;
    }

    public int c(String str) {
        Resources resources = this.aIh;
        return resources != null ? resources.getIdentifier(str, "layout", this.e.getPackageName()) : this.h;
    }

    public int d(String str) {
        Resources resources = this.aIh;
        return resources != null ? resources.getIdentifier(str, "id", this.e.getPackageName()) : this.h;
    }
}
