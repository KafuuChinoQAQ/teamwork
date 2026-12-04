package com.chuanglan.shanyan_sdk.e;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity;
import com.cmic.sso.sdk.AuthRegisterViewConfig;
import com.cmic.sso.sdk.activity.LoginAuthActivity;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.utils.rglistener.CustomInterface;
import com.cmic.sso.sdk.widget.LoadingImageView;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.sdk.mobile.manager.login.cucc.OauthActivity;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static volatile c aIR;
    private static WeakReference<Activity> aIV;
    private a aIT;
    private RelativeLayout aIU;
    private LinearLayout aIW;
    private ViewGroup aIZ;
    private ViewGroup aJa;
    private ViewGroup aJb;
    private CheckBox aJc;
    private CheckBox aJd;
    private CheckBox aJe;
    private LoadingImageView aJf;
    private RelativeLayout aJg;
    private Button aJh;
    private ImageView aJi;
    private ImageView aJj;
    private CheckBox aJk;
    private RelativeLayout aJl;
    private Button aJm;
    private RelativeLayout aJn;
    private com.chuanglan.shanyan_sdk.view.a aJo;
    private RelativeLayout aJq;
    private RelativeLayout aJr;
    private ArrayList<com.chuanglan.shanyan_sdk.view.g> d;
    private RelativeLayout e;
    private Context g;
    private ViewGroup o;
    private Application.ActivityLifecycleCallbacks aIS = null;
    private Boolean aIX = true;
    private Boolean aIY = false;
    private com.chuanglan.shanyan_sdk.view.a aJp = null;

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.c$1, reason: invalid class name */
    class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        private static final org.a.a.a.InterfaceC0333a aJs = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

        /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.c$1$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            AnonymousClass2() {
            }

            static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
                c.this.aJk.performClick();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass2.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.tool.b$1$2", "android.view.View", "arg0", "", "void"), 0);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.c$1$3, reason: invalid class name */
        class AnonymousClass3 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            AnonymousClass3() {
            }

            static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
                c.this.aJh.performClick();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass3.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.tool.b$1$3", "android.view.View", "arg0", "", "void"), 0);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.c$1$6, reason: invalid class name */
        class AnonymousClass6 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            AnonymousClass6() {
            }

            static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
                c.this.aJd.performClick();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass6.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.tool.b$1$6", "android.view.View", "arg0", "", "void"), 0);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.c$1$a */
        class a implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            private View.OnClickListener aJu;

            static {
                ajc$preClinit();
            }

            a(View.OnClickListener onClickListener) {
                this.aJu = onClickListener;
            }

            static final void a(a aVar, View view, org.a.a.a aVar2) {
                LoadingImageView loadingImageView;
                try {
                    com.chuanglan.shanyan_sdk.b.z = System.currentTimeMillis();
                    com.chuanglan.shanyan_sdk.b.aHM = SystemClock.uptimeMillis();
                    if (aVar.aJu != null) {
                        aVar.aJu.onClick(view);
                    }
                    if (view.getId() != 17476) {
                        if (c.this.aJd.isChecked()) {
                            com.chuanglan.shanyan_sdk.c.q.a(c.this.g, "timeend", 0L);
                            c.this.aIZ.setVisibility(0);
                            c.this.aIZ.setOnClickListener(null);
                            if (c.this.aJf == null) {
                                return;
                            } else {
                                loadingImageView = c.this.aJf;
                            }
                        } else {
                            c.this.aIZ.setVisibility(8);
                            if (c.this.aJf == null) {
                                return;
                            } else {
                                loadingImageView = c.this.aJf;
                            }
                        }
                    } else if (c.this.aJc.isChecked()) {
                        c.this.aJa.setVisibility(0);
                        c.this.aJa.setOnClickListener(null);
                        c.this.aJa.bringToFront();
                        if (c.this.aJf == null) {
                            return;
                        } else {
                            loadingImageView = c.this.aJf;
                        }
                    } else {
                        c.this.aJa.setVisibility(8);
                        if (c.this.aJf == null) {
                            return;
                        } else {
                            loadingImageView = c.this.aJf;
                        }
                    }
                    loadingImageView.setVisibility(8);
                } catch (Exception e) {
                    e.printStackTrace();
                    com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "onClick()Exception == " + e.toString());
                }
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", a.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.tool.b$1$a", "android.view.View", "arg0", "", "void"), 0);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        static {
            ajc$preClinit();
        }

        AnonymousClass1() {
        }

        static final View a(AnonymousClass1 anonymousClass1, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
            return layoutInflater.inflate(i, viewGroup);
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 0);
            ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 0);
            aJs = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 0);
        }

        static final View b(AnonymousClass1 anonymousClass1, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
            return layoutInflater.inflate(i, viewGroup);
        }

        static final View c(AnonymousClass1 anonymousClass1, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
            return layoutInflater.inflate(i, viewGroup);
        }

        void a(View view) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("getListenerInfo", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(view, new Object[0]);
                Field declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                declaredField.setAccessible(true);
                declaredField.set(objInvoke, new a((View.OnClickListener) declaredField.get(objInvoke)));
            } catch (Exception e) {
                e.printStackTrace();
                com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "OnClickListener()Exception == " + e.toString());
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            try {
                com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityCreated--->" + activity.getLocalClassName());
                if ((activity instanceof LoginAuthActivity) || (activity instanceof OauthActivity)) {
                    if (bundle != null) {
                        activity.finish();
                    } else {
                        com.chuanglan.shanyan_sdk.b.J = true;
                        com.chuanglan.shanyan_sdk.b.aHN = System.currentTimeMillis();
                        com.chuanglan.shanyan_sdk.b.C = SystemClock.uptimeMillis();
                        c.this.aIY = Boolean.valueOf(c.this.aIT.wf());
                        c.this.aIX = Boolean.valueOf(c.this.aIT.isPrivacyState());
                        long jUptimeMillis = SystemClock.uptimeMillis() - com.chuanglan.shanyan_sdk.b.y;
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - com.chuanglan.shanyan_sdk.b.D;
                        com.chuanglan.shanyan_sdk.a.vB().b(1000, 3, Event.VALUE_TYPE_SOURCE_MODULE, "1", "授权页拉起成功", com.chuanglan.shanyan_sdk.b.x + "", jUptimeMillis2, jUptimeMillis, "1000", "授权页拉起成功", false, false);
                        com.chuanglan.shanyan_sdk.c.j.b("ProcessLogger", "授权页拉起成功===code=1000");
                    }
                    if (activity instanceof OauthActivity) {
                        WeakReference unused = c.aIV = new WeakReference(activity);
                        c.this.a(activity);
                        if (c.this.aIT.isFullScreen()) {
                            w.a(activity);
                        }
                    }
                    if (activity instanceof LoginAuthActivity) {
                        if (c.this.aIT.wI() != null) {
                            c.this.aJa = (ViewGroup) c.this.aIT.wI();
                        } else {
                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(c.this.g);
                            c cVar = c.this;
                            int iC = com.chuanglan.shanyan_sdk.c.k.az(c.this.g).c("oauth_loading_dialog");
                            cVar.aJa = (ViewGroup) ((View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(iC), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(iC), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
                            c.this.aJa.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                        }
                        c.this.aJa.setVisibility(8);
                        w.a(c.this.g, "view_dialog", c.this.aJa, 0);
                        ImageView imageView = new ImageView(c.this.g);
                        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                        if (c.this.aIT.wg() != null) {
                            imageView.setImageDrawable(c.this.aIT.wg());
                        } else {
                            imageView.setImageResource(c.this.g.getResources().getIdentifier("umcsdk_mobile_logo", "drawable", c.this.g.getPackageName()));
                        }
                        imageView.setEnabled(false);
                        if (c.this.aIT.isLogoHidden()) {
                            imageView.setVisibility(8);
                        } else {
                            imageView.setVisibility(0);
                            w.a(c.this.g, "logoImageView", imageView, 0);
                            w.b(c.this.g, imageView, c.this.aIT.vV(), c.this.aIT.getLogoOffsetY(), c.this.aIT.vU(), c.this.aIT.getLogoWidth(), c.this.aIT.getLogoHeight());
                        }
                        c cVar2 = c.this;
                        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(c.this.g);
                        int iC2 = com.chuanglan.shanyan_sdk.c.k.az(c.this.g).c("cmcc_navigationbar_back_layout");
                        cVar2.aJb = (ViewGroup) ((View) com.ximalaya.a.c.Hm().a(new h(new Object[]{this, layoutInflaterFrom2, org.a.b.a.b.pc(iC2), null, org.a.b.b.b.a(ajc$tjp_1, this, layoutInflaterFrom2, org.a.b.a.b.pc(iC2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
                        c.this.aJb.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
                        ImageView imageView2 = (ImageView) c.this.aJb.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_navigationbar_back"));
                        if (c.this.aIT.vI() != null) {
                            imageView2.setImageDrawable(c.this.aIT.vI());
                        }
                        if (c.this.aIT.vW()) {
                            c.this.aJb.setVisibility(8);
                        } else {
                            c.this.aJb.setVisibility(0);
                            AuthnHelper.getInstance(c.this.g).addAuthRegistViewConfig("cmcc_navigationbar_back", new AuthRegisterViewConfig.Builder().setView(c.this.aJb).setRootViewId(1).setCustomInterface(new CustomInterface() { // from class: com.chuanglan.shanyan_sdk.e.c.1.1
                                @Override // com.cmic.sso.sdk.utils.rglistener.CustomInterface
                                public void onClick(Context context) {
                                    c.this.aJj.performClick();
                                }
                            }).build());
                            w.a(c.this.g, c.this.aJb, c.this.aIT.vO(), c.this.aIT.vP(), c.this.aIT.vQ(), c.this.aIT.vN(), c.this.aIT.vR(), imageView2);
                        }
                        c cVar3 = c.this;
                        LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(c.this.g);
                        int iC3 = com.chuanglan.shanyan_sdk.c.k.az(c.this.g).c("shanyan_privacy_layout");
                        cVar3.o = (ViewGroup) ((View) com.ximalaya.a.c.Hm().a(new i(new Object[]{this, layoutInflaterFrom3, org.a.b.a.b.pc(iC3), null, org.a.b.b.b.a(aJs, this, layoutInflaterFrom3, org.a.b.a.b.pc(iC3), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
                        c.this.o.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
                        c.this.aJn = (RelativeLayout) c.this.o.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_privacy_checkbox_rootlayout"));
                        c.this.aJk = (CheckBox) c.this.o.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_privacy_checkbox"));
                        TextView textView = (TextView) c.this.o.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_privacy_text"));
                        textView.setTextSize(c.this.aIT.getPrivacyTextSize());
                        w.a(c.this.g, "shanyan_privacy_layout", c.this.o, 0);
                        c.this.aJn.setOnClickListener(new AnonymousClass2());
                        w.a(c.this.g, c.this.aJn, c.this.aIT.wr(), c.this.aIT.wu(), c.this.aIT.ws(), c.this.aIT.wt());
                        w.a(c.this.g, c.this.aJk, c.this.aIT.wp(), c.this.aIT.wq());
                        l.a(c.this.g, textView, "中国移动认证服务条款", c.this.aIT.getClauseName(), c.this.aIT.getClauseNameTwo(), c.this.aIT.wB(), "http://wap.cmpassport.com/resources/html/contract.html", c.this.aIT.getClauseUrl(), c.this.aIT.getClauseUrlTwo(), c.this.aIT.wC(), c.this.aIT.getClauseColor(), c.this.aIT.getClauseBaseColor(), c.this.o, c.this.aIT.getPrivacyOffsetY(), c.this.aIT.wn(), c.this.aIT.wo(), "CMCC");
                    }
                }
            } catch (Exception e) {
                com.chuanglan.shanyan_sdk.b.aHP.set(true);
                r.wN().a(1014, "onActivityResumed()" + e.toString(), 3, "", e.toString(), com.chuanglan.shanyan_sdk.b.D, com.chuanglan.shanyan_sdk.b.y, com.chuanglan.shanyan_sdk.b.aHN);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityDestroyed--->" + activity.getLocalClassName());
            try {
                if ((activity instanceof OauthActivity) || (activity instanceof LoginAuthActivity) || (activity instanceof ShanYanOneKeyActivity)) {
                    ((Application) c.this.g).unregisterActivityLifecycleCallbacks(c.this.aIS);
                    if (c.this.aJn != null) {
                        c.this.aJn.setOnClickListener(null);
                        c.this.aJn.removeAllViews();
                        c.this.aJn = null;
                    }
                    if (c.this.aJc != null) {
                        c.this.aJc.setOnCheckedChangeListener(null);
                        c.this.aJc.setOnClickListener(null);
                        c.this.aJc = null;
                    }
                    if (c.this.aJk != null) {
                        c.this.aJk.setOnClickListener(null);
                        c.this.aJk.setOnCheckedChangeListener(null);
                        c.this.aJk = null;
                    }
                    if (c.this.aJq != null) {
                        c.this.aJq.setOnClickListener(null);
                        c.this.aJq.removeAllViews();
                        c.this.aJq = null;
                    }
                    if (c.this.aJr != null) {
                        c.this.aJr.setOnClickListener(null);
                        c.this.aJr.removeAllViews();
                        c.this.aJr = null;
                    }
                    if (c.this.aJp != null) {
                        c.this.aJp.setOnCompletionListener(null);
                        c.this.aJp.setOnPreparedListener(null);
                        c.this.aJp.setOnErrorListener(null);
                        c.this.aJp = null;
                    }
                    if (c.this.aJo != null) {
                        c.this.aJo.setOnCompletionListener(null);
                        c.this.aJo.setOnPreparedListener(null);
                        c.this.aJo.setOnErrorListener(null);
                        c.this.aJo = null;
                    }
                    if (AuthnHelper.getInstance(activity.getApplicationContext()) != null && AuthnHelper.getInstance(activity.getApplicationContext()).getAuthRegistViewConfigList() != null) {
                        AuthnHelper.getInstance(activity.getApplicationContext()).getAuthRegistViewConfigList().clear();
                    }
                    if (c.this.aIT.wH() != null) {
                        c.this.aIT.wH().clear();
                    }
                    com.chuanglan.shanyan_sdk.c.i.vG().b();
                    if (c.this.d != null) {
                        c.this.d.clear();
                        c.this.d = null;
                    }
                    if (c.this.aIU != null) {
                        c.this.aIU.setOnClickListener(null);
                        c.this.aIU.removeAllViews();
                        c.this.aIU = null;
                    }
                    if (c.this.e != null) {
                        c.this.e.setOnClickListener(null);
                        c.this.e.removeAllViews();
                        c.this.e = null;
                    }
                    if (c.this.aJg != null) {
                        c.this.aJg.setOnClickListener(null);
                        c.this.aJg.removeAllViews();
                        c.this.aJg = null;
                    }
                    if (c.this.aJd != null) {
                        c.this.aJd.setOnCheckedChangeListener(null);
                        c.this.aJd.setOnClickListener(null);
                        c.this.aJd = null;
                    }
                    if (c.this.aJe != null) {
                        c.this.aJe.setOnCheckedChangeListener(null);
                        c.this.aJe.setOnClickListener(null);
                        c.this.aJe = null;
                    }
                    if (c.this.aIW != null) {
                        c.this.aIW.setOnClickListener(null);
                        c.this.aIW.removeAllViews();
                        c.this.aIW = null;
                    }
                    if (c.this.aJl != null) {
                        c.this.aJl.setOnClickListener(null);
                        c.this.aJl.removeAllViews();
                        c.this.aJl = null;
                    }
                    if (c.this.o != null) {
                        c.this.aJb.setOnClickListener(null);
                        c.this.o.removeAllViews();
                        c.this.o = null;
                    }
                    if (c.this.aJa != null) {
                        c.this.aJa.setOnClickListener(null);
                        c.this.aJa.removeAllViews();
                        c.this.aJa = null;
                    }
                    if (c.this.aIZ != null) {
                        c.this.aIZ.setOnClickListener(null);
                        c.this.aIZ.removeAllViews();
                        c.this.aIZ = null;
                    }
                    if (c.this.aJb != null) {
                        c.this.aJb.setOnClickListener(null);
                        c.this.aJb.removeAllViews();
                        c.this.aJb = null;
                    }
                    c.this.aJh = null;
                    c.this.aJm = null;
                    c.this.aJf = null;
                    c.this.aJj = null;
                    c.this.aJi = null;
                    com.chuanglan.shanyan_sdk.b.aHP.set(true);
                    activity.finish();
                }
            } catch (Exception e) {
                com.chuanglan.shanyan_sdk.b.aHP.set(true);
                ((Application) c.this.g).unregisterActivityLifecycleCallbacks(c.this.aIS);
                e.printStackTrace();
                com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "onActivityDestroyed()Exception == " + e.toString());
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityPaused--->" + activity.getLocalClassName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @SuppressLint({"ResourceType"})
        public void onActivityResumed(Activity activity) {
            Button button;
            Drawable drawableWc;
            CheckBox checkBox;
            int identifier;
            CheckBox checkBox2;
            Drawable drawableWd;
            com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityResumed--->" + activity.getLocalClassName());
            boolean z = activity instanceof OauthActivity;
            if ((z || (activity instanceof LoginAuthActivity)) && c.this.aIT.vX()) {
                w.a(activity, c.this.aIT.ww(), c.this.aIT.wA(), c.this.aIT.wy(), c.this.aIT.wx(), c.this.aIT.wz());
            }
            if (z) {
                try {
                    View decorView = activity.getWindow().getDecorView();
                    c.this.aJr = (RelativeLayout) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("sysdk_cucc_login_layout"));
                    c.this.aIU = (RelativeLayout) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_navigationbar_include"));
                    TextView textView = (TextView) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_navigationbar_title"));
                    c.this.aJh = (Button) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d(ConstantCucc.OAUTH_BACK));
                    c.this.aJi = (ImageView) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_navigationbar_back"));
                    c.this.aJl = (RelativeLayout) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_navigationbar_back_root"));
                    ImageView imageView = (ImageView) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d(ConstantCucc.OAUTH_LOGO));
                    EditText editText = (EditText) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d(ConstantCucc.OAUTH_MOBILE_ET));
                    TextView textView2 = (TextView) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("brand"));
                    c.this.aJm = (Button) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d(ConstantCucc.OAUTH_LOGIN));
                    c.this.aIW = (LinearLayout) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d(ConstantCucc.PROTOCOL));
                    c.this.aJe = (CheckBox) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d(ConstantCucc.IS_AGREE));
                    c.this.aJd = (CheckBox) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_privacy_checkbox"));
                    TextView textView3 = (TextView) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_privacy_text"));
                    c.this.e = (RelativeLayout) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("sy_cucc_boby"));
                    c.this.aJg = (RelativeLayout) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_privacy_checkbox_rootlayout"));
                    if (c.this.aIT.vM() != null) {
                        if (c.this.aJo != null) {
                            w.a(c.this.aJo, c.this.g, c.this.aIT.vM());
                        } else {
                            c.this.aJo = new com.chuanglan.shanyan_sdk.view.a(c.this.g);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                            w.a(c.this.aJo, c.this.g, c.this.aIT.vM());
                            c.this.aJr.addView(c.this.aJo, 0, layoutParams);
                        }
                    }
                    if (c.this.aIT.vK() != null) {
                        c.this.aJr.setBackground(c.this.aIT.vK());
                    } else if (c.this.aIT.vL() != null) {
                        com.chuanglan.shanyan_sdk.c.i.vG().g(c.this.g.getResources().openRawResource(c.this.g.getResources().getIdentifier(c.this.aIT.vL(), "drawable", c.this.g.getPackageName()))).a(c.this.aJr);
                    } else {
                        c.this.aJr.setBackgroundResource(c.this.g.getResources().getIdentifier("authbackground_image", "drawable", c.this.g.getPackageName()));
                    }
                    c.this.aIU.setBackgroundColor(c.this.aIT.getNavColor());
                    if (c.this.aIT.isAuthNavTransparent()) {
                        c.this.aIU.getBackground().setAlpha(0);
                    }
                    if (c.this.aIT.vJ()) {
                        c.this.aIU.setVisibility(8);
                    } else {
                        c.this.aIU.setVisibility(0);
                    }
                    textView.setText(c.this.aIT.getNavText());
                    textView.setTextColor(c.this.aIT.getNavTextColor());
                    textView.setTextSize(c.this.aIT.getNavTextSize());
                    if (c.this.aIT.vI() != null) {
                        c.this.aJi.setImageDrawable(c.this.aIT.vI());
                    }
                    w.a(c.this.g, c.this.aJl, c.this.aIT.vO(), c.this.aIT.vP(), c.this.aIT.vQ(), c.this.aIT.vN(), c.this.aIT.vR(), c.this.aJi);
                    if (c.this.aIT.vW()) {
                        c.this.aJl.setVisibility(8);
                    } else {
                        c.this.aJl.setVisibility(0);
                        c.this.aJl.setOnClickListener(new AnonymousClass3());
                    }
                    if (c.this.aIT.wg() != null) {
                        imageView.setImageDrawable(c.this.aIT.wg());
                    }
                    w.b(c.this.g, imageView, c.this.aIT.vV(), c.this.aIT.getLogoOffsetY(), c.this.aIT.vU(), c.this.aIT.getLogoWidth(), c.this.aIT.getLogoHeight());
                    if (c.this.aIT.isLogoHidden()) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                    }
                    editText.setTextColor(c.this.aIT.getNumberColor());
                    editText.setTextSize(c.this.aIT.getNumberSize());
                    w.b(c.this.g, editText, c.this.aIT.vZ(), c.this.aIT.getNumFieldOffsetY(), c.this.aIT.vY(), c.this.aIT.vT(), c.this.aIT.vS());
                    if (c.this.aIT.wc() != null) {
                        c.this.aJm.setBackground(c.this.aIT.wc());
                    }
                    c.this.aJm.setText(c.this.aIT.getLogBtnText());
                    c.this.aJm.setTextColor(c.this.aIT.getLogBtnTextColor());
                    c.this.aJm.setTextSize(c.this.aIT.getLogBtnTextSize());
                    w.a(c.this.g, c.this.aJm, c.this.aIT.wb(), c.this.aIT.getLogBtnOffsetY(), c.this.aIT.wa(), c.this.aIT.getLogBtnWidth(), c.this.aIT.getLogBtnHeight());
                    a(c.this.aJm);
                    textView2.setTextColor(c.this.aIT.getSloganTextColor());
                    textView2.setTextSize(c.this.aIT.getSloganTextSize());
                    w.a(c.this.g, textView2, c.this.aIT.wE(), c.this.aIT.getSloganOffsetY(), c.this.aIT.wD());
                    if (c.this.aIT.wF()) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setVisibility(0);
                    }
                    c.this.aJe.setVisibility(8);
                    c.this.aJe.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chuanglan.shanyan_sdk.e.c.1.4
                        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                        static {
                            ajc$preClinit();
                        }

                        private static void ajc$preClinit() {
                            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass4.class);
                            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.chuanglan.shanyan_sdk.tool.b$1$4", "android.widget.CompoundButton:boolean", "arg0:arg1", "", "void"), 0);
                        }

                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                            PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z2)));
                            if (c.this.aIT.wc() != null) {
                                c.this.aJm.setBackground(c.this.aIT.wc());
                            }
                        }
                    });
                    w.a(c.this.g, c.this.aJd, c.this.aIT.wp(), c.this.aIT.wq());
                    if (c.this.aIY.booleanValue()) {
                        c.this.aJd.setVisibility(8);
                        c.this.aJd.setChecked(true);
                        c.this.aJe.setChecked(true);
                    } else {
                        c.this.aJd.setVisibility(0);
                    }
                    if (c.this.aIX.booleanValue()) {
                        c.this.aJd.setChecked(true);
                        c.this.aJe.setChecked(true);
                        if (c.this.aIT.we() != null) {
                            c.this.aJd.setBackground(c.this.aIT.we());
                        } else {
                            c.this.aJd.setBackgroundResource(c.this.g.getResources().getIdentifier("umcsdk_check_image", "drawable", c.this.g.getPackageName()));
                        }
                        if (c.this.aIT.wc() != null) {
                            button = c.this.aJm;
                            drawableWc = c.this.aIT.wc();
                            button.setBackground(drawableWc);
                        }
                    } else {
                        c.this.aJd.setChecked(false);
                        c.this.aJe.setChecked(false);
                        if (c.this.aIT.wd() != null) {
                            c.this.aJd.setBackground(c.this.aIT.wd());
                        } else {
                            c.this.aJd.setBackgroundResource(c.this.g.getResources().getIdentifier("umcsdk_uncheck_image", "drawable", c.this.g.getPackageName()));
                        }
                        if (c.this.aIT.wc() != null) {
                            button = c.this.aJm;
                            drawableWc = c.this.aIT.wc();
                            button.setBackground(drawableWc);
                        }
                    }
                    c.this.aJd.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chuanglan.shanyan_sdk.e.c.1.5
                        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                        static {
                            ajc$preClinit();
                        }

                        private static void ajc$preClinit() {
                            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass5.class);
                            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.chuanglan.shanyan_sdk.tool.b$1$5", "android.widget.CompoundButton:boolean", "arg0:arg1", "", "void"), 0);
                        }

                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                            CheckBox checkBox3;
                            Resources resources;
                            String str;
                            CheckBox checkBox4;
                            Drawable drawableWd2;
                            PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z2)));
                            if (z2) {
                                c.this.aIX = true;
                                if (c.this.aIT.we() != null) {
                                    checkBox4 = c.this.aJd;
                                    drawableWd2 = c.this.aIT.we();
                                    checkBox4.setBackground(drawableWd2);
                                } else {
                                    checkBox3 = c.this.aJd;
                                    resources = c.this.g.getResources();
                                    str = "umcsdk_check_image";
                                    checkBox3.setBackgroundResource(resources.getIdentifier(str, "drawable", c.this.g.getPackageName()));
                                }
                            } else {
                                c.this.aIX = false;
                                if (c.this.aIT.wd() != null) {
                                    checkBox4 = c.this.aJd;
                                    drawableWd2 = c.this.aIT.wd();
                                    checkBox4.setBackground(drawableWd2);
                                } else {
                                    checkBox3 = c.this.aJd;
                                    resources = c.this.g.getResources();
                                    str = "umcsdk_uncheck_image";
                                    checkBox3.setBackgroundResource(resources.getIdentifier(str, "drawable", c.this.g.getPackageName()));
                                }
                            }
                            c.this.aJe.performClick();
                        }
                    });
                    textView3.setTextSize(c.this.aIT.getPrivacyTextSize());
                    l.a(c.this.g, textView3, "中国联通认证服务协议", c.this.aIT.getClauseName(), c.this.aIT.getClauseNameTwo(), c.this.aIT.wB(), "https://ms.zzx9.cn/html/oauth/protocol.html", c.this.aIT.getClauseUrl(), c.this.aIT.getClauseUrlTwo(), c.this.aIT.wC(), c.this.aIT.getClauseColor(), c.this.aIT.getClauseBaseColor(), c.this.aIW, c.this.aIT.getPrivacyOffsetY(), c.this.aIT.wn(), c.this.aIT.wo(), "CUCC");
                    w.a(c.this.g, c.this.aJg, c.this.aIT.wr(), c.this.aIT.wu(), c.this.aIT.ws(), c.this.aIT.wt());
                    if (c.this.aIY.booleanValue()) {
                        c.this.aJg.setVisibility(8);
                    } else {
                        c.this.aJg.setVisibility(0);
                    }
                    c.this.aJg.setOnClickListener(new AnonymousClass6());
                    if (c.this.aIT.wI() == null) {
                        c.this.aIZ = (ViewGroup) decorView.findViewById(com.chuanglan.shanyan_sdk.c.k.az(c.this.g).d("shanyan_onkeylogin_loading"));
                        c.this.aIZ.setOnClickListener(null);
                    }
                    c.this.c();
                } catch (Exception e) {
                    e.printStackTrace();
                    com.chuanglan.shanyan_sdk.b.aHP.set(true);
                    r.wN().a(1014, "onActivityResumed()" + e.toString(), 3, "", e.toString(), com.chuanglan.shanyan_sdk.b.D, com.chuanglan.shanyan_sdk.b.y, com.chuanglan.shanyan_sdk.b.aHN);
                    activity.finish();
                }
            }
            boolean z2 = activity instanceof LoginAuthActivity;
            if (z2) {
                try {
                    int i = 0;
                    for (View view : c.cQ(activity.getWindow().getDecorView())) {
                        if (view instanceof RelativeLayout) {
                            if (i == 0) {
                                c.this.aJq = (RelativeLayout) view;
                                if (c.this.aIT.vK() != null) {
                                    view.setBackground(c.this.aIT.vK());
                                } else if (c.this.aIT.vL() != null) {
                                    com.chuanglan.shanyan_sdk.c.i.vG().g(c.this.g.getResources().openRawResource(c.this.g.getResources().getIdentifier(c.this.aIT.vL(), "drawable", c.this.g.getPackageName()))).a(view);
                                } else {
                                    view.setBackgroundResource(c.this.g.getResources().getIdentifier("authbackground_image", "drawable", c.this.g.getPackageName()));
                                }
                                if (c.this.aIT.vM() != null) {
                                    if (c.this.aJp != null) {
                                        w.a(c.this.aJp, c.this.g, c.this.aIT.vM());
                                    } else {
                                        c.this.aJp = new com.chuanglan.shanyan_sdk.view.a(c.this.g);
                                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                                        w.a(c.this.aJp, c.this.g, c.this.aIT.vM());
                                        c.this.aJq.addView(c.this.aJp, 0, layoutParams2);
                                    }
                                }
                            }
                            i++;
                        }
                        if (view instanceof TextView) {
                            TextView textView4 = (TextView) view;
                            if ("中国移动提供认证服务".contentEquals(textView4.getText())) {
                                RelativeLayout relativeLayout = (RelativeLayout) textView4.getParent();
                                textView4.setTextSize(c.this.aIT.getSloganTextSize());
                                w.a(c.this.g, relativeLayout, c.this.aIT.wE(), c.this.aIT.getSloganOffsetY(), c.this.aIT.wD());
                                if (c.this.aIT.wF()) {
                                    relativeLayout.setVisibility(8);
                                } else {
                                    relativeLayout.setVisibility(0);
                                }
                            }
                        }
                        if (view.getId() == 26214) {
                            c.this.aJj = (ImageView) view;
                            c.this.aJj.setVisibility(8);
                            for (View view2 : c.cQ((View) view.getParent())) {
                                if (view2 instanceof TextView) {
                                    TextView textView5 = (TextView) view2;
                                    if (c.this.aIT.getNavText() != null && c.this.aIT.getNavText().contentEquals(textView5.getText())) {
                                        textView5.setTextSize(c.this.aIT.getNavTextSize());
                                    }
                                }
                            }
                        }
                        if (view.getId() == 4369) {
                            if (c.this.aIT.vJ()) {
                                view.setVisibility(8);
                            } else {
                                view.setVisibility(0);
                            }
                        }
                        if (view instanceof LoadingImageView) {
                            c.this.aJf = (LoadingImageView) view;
                            view.setVisibility(8);
                        }
                        if (view.getId() == 13107) {
                            w.b(c.this.g, view, c.this.aIT.vZ(), c.this.aIT.getNumFieldOffsetY(), c.this.aIT.vY(), c.this.aIT.vT(), c.this.aIT.vS());
                        }
                        if (view instanceof CheckBox) {
                            View view3 = (View) view.getParent().getParent();
                            if (view3.getId() == -1) {
                                view3.setVisibility(8);
                            }
                            c.this.aJc = (CheckBox) view;
                            if (c.this.aIY.booleanValue()) {
                                c.this.aJn.setVisibility(8);
                            } else {
                                c.this.aJn.setVisibility(0);
                                if (c.this.aIX.booleanValue()) {
                                    c.this.aJc.setChecked(true);
                                    c.this.aJk.setChecked(true);
                                    if (c.this.aIT.we() != null) {
                                        checkBox2 = c.this.aJk;
                                        drawableWd = c.this.aIT.we();
                                        checkBox2.setBackground(drawableWd);
                                    } else {
                                        checkBox = c.this.aJk;
                                        identifier = c.this.g.getResources().getIdentifier("umcsdk_check_image", "drawable", c.this.g.getPackageName());
                                        checkBox.setBackgroundResource(identifier);
                                    }
                                } else {
                                    c.this.aJc.setChecked(false);
                                    c.this.aJk.setChecked(false);
                                    if (c.this.aIT.wd() != null) {
                                        checkBox2 = c.this.aJk;
                                        drawableWd = c.this.aIT.wd();
                                        checkBox2.setBackground(drawableWd);
                                    } else {
                                        checkBox = c.this.aJk;
                                        identifier = c.this.g.getResources().getIdentifier("umcsdk_uncheck_image", "drawable", c.this.g.getPackageName());
                                        checkBox.setBackgroundResource(identifier);
                                    }
                                }
                                c.this.aJk.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chuanglan.shanyan_sdk.e.c.1.7
                                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                                    static {
                                        ajc$preClinit();
                                    }

                                    private static void ajc$preClinit() {
                                        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass7.class);
                                        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.chuanglan.shanyan_sdk.tool.b$1$7", "android.widget.CompoundButton:boolean", "arg0:arg1", "", "void"), 0);
                                    }

                                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                    public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                                        CheckBox checkBox3;
                                        Resources resources;
                                        String str;
                                        CheckBox checkBox4;
                                        Drawable drawableWd2;
                                        PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z3)));
                                        c.this.aJc.performClick();
                                        if (z3) {
                                            c.this.aIX = true;
                                            if (c.this.aIT.we() != null) {
                                                checkBox4 = c.this.aJk;
                                                drawableWd2 = c.this.aIT.we();
                                                checkBox4.setBackground(drawableWd2);
                                            } else {
                                                checkBox3 = c.this.aJk;
                                                resources = c.this.g.getResources();
                                                str = "umcsdk_check_image";
                                                checkBox3.setBackgroundResource(resources.getIdentifier(str, "drawable", c.this.g.getPackageName()));
                                            }
                                        }
                                        c.this.aIX = false;
                                        if (c.this.aIT.wd() != null) {
                                            checkBox4 = c.this.aJk;
                                            drawableWd2 = c.this.aIT.wd();
                                            checkBox4.setBackground(drawableWd2);
                                        } else {
                                            checkBox3 = c.this.aJk;
                                            resources = c.this.g.getResources();
                                            str = "umcsdk_uncheck_image";
                                            checkBox3.setBackgroundResource(resources.getIdentifier(str, "drawable", c.this.g.getPackageName()));
                                        }
                                    }
                                });
                            }
                        }
                        if (view.getId() == 17476) {
                            if (c.this.aIT.wc() != null) {
                                view.setBackground(c.this.aIT.wc());
                            }
                            a(view);
                            w.a(c.this.g, view, c.this.aIT.wb(), c.this.aIT.getLogBtnOffsetY(), c.this.aIT.wa(), c.this.aIT.getLogBtnWidth(), c.this.aIT.getLogBtnHeight());
                            for (View view4 : c.cQ(view)) {
                                if (view4 instanceof TextView) {
                                    ((TextView) view4).setTextSize(c.this.aIT.getLogBtnTextSize());
                                }
                            }
                        }
                        if (view.getId() == 8738) {
                            ((ImageView) view).setVisibility(8);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    r.wN().a(1014, "onActivityResumed()" + e2.toString(), 3, "", e2.toString(), com.chuanglan.shanyan_sdk.b.C, com.chuanglan.shanyan_sdk.b.C, com.chuanglan.shanyan_sdk.b.aHN);
                    activity.finish();
                    com.chuanglan.shanyan_sdk.b.aHP.set(true);
                }
            }
            if (z || z2) {
                com.chuanglan.shanyan_sdk.c.q.a(c.this.g, "authPageFlag", 0L);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivitySaveInstanceState--->" + activity.getLocalClassName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            try {
                if (activity instanceof OauthActivity) {
                    com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityStarted--->" + c.this.aJo);
                    if (c.this.aJo != null && c.this.aIT.vM() != null) {
                        com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityStarted--->" + c.this.aJo);
                        w.a(c.this.aJo, c.this.g, c.this.aIT.vM());
                    }
                }
                if (activity instanceof LoginAuthActivity) {
                    c.this.a(activity);
                    if (c.this.aIT.isFullScreen()) {
                        w.b(activity);
                    }
                    if (c.this.aJp != null && c.this.aIT.vM() != null) {
                        w.a(c.this.aJp, c.this.g, c.this.aIT.vM());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "onActivityStarted()Exception == " + e.toString());
            }
            com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityStarted--->" + activity.getLocalClassName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            com.chuanglan.shanyan_sdk.c.j.b("ActivityLifecycleLogger", activity + "onActivityStopped--->" + activity.getLocalClassName());
            try {
                if ((activity instanceof OauthActivity) || (activity instanceof LoginAuthActivity)) {
                    if (c.this.aJo != null) {
                        c.this.aJo.stopPlayback();
                    }
                    if (c.this.aJp != null) {
                        c.this.aJp.stopPlayback();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                com.chuanglan.shanyan_sdk.c.j.b("ExceptionTask", "onActivityStoppedException == " + e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.c$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2450a;

        static {
            ajc$preClinit();
        }

        AnonymousClass2(int i) {
            this.f2450a = i;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (((com.chuanglan.shanyan_sdk.view.g) c.this.d.get(anonymousClass2.f2450a)).f2493a) {
                c.this.b();
            }
            if (((com.chuanglan.shanyan_sdk.view.g) c.this.d.get(anonymousClass2.f2450a)).aKr != null) {
                ((com.chuanglan.shanyan_sdk.view.g) c.this.d.get(anonymousClass2.f2450a)).aKr.c(c.this.g, view);
            }
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.tool.b$2", "android.view.View", "arg0", "", "void"), 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private c(Context context) {
        this.g = null;
        if (context != null) {
            this.g = context.getApplicationContext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        Window window = activity.getWindow();
        if (Build.VERSION.SDK_INT < 21) {
            if (Build.VERSION.SDK_INT >= 19) {
                window.addFlags(67108864);
            }
        } else {
            window.clearFlags(201326592);
            window.getDecorView().setSystemUiVisibility(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (Build.VERSION.SDK_INT >= 23) {
                window.getDecorView().setSystemUiVisibility(9216);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public static c aA(Context context) {
        if (aIR == null) {
            synchronized (c.class) {
                if (aIR == null) {
                    aIR = new c(context);
                }
            }
        }
        return aIR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        RelativeLayout relativeLayout;
        this.aIT = v.aB(this.g).wR();
        if (this.d == null) {
            this.d = new ArrayList<>();
        }
        if (this.aIT.wH() != null) {
            this.d.clear();
            this.d.addAll(this.aIT.wH());
            for (int i = 0; i < this.d.size(); i++) {
                if (this.d.get(i).f2494b) {
                    if (this.d.get(i).aKq.getParent() != null) {
                        this.aIU.removeView(this.d.get(i).aKq);
                    }
                    relativeLayout = this.aIU;
                } else {
                    if (this.d.get(i).aKq.getParent() != null) {
                        this.e.removeView(this.d.get(i).aKq);
                    }
                    relativeLayout = this.e;
                }
                relativeLayout.addView(this.d.get(i).aKq);
                this.d.get(i).aKq.setOnClickListener(new AnonymousClass2(i));
            }
        }
        if (this.aIT.wI() != null) {
            this.aIZ = (ViewGroup) this.aIT.wI();
            this.aIZ.setVisibility(8);
            if (this.aIZ.getParent() != null) {
                this.e.removeView(this.aIZ);
            }
            this.e.addView(this.aIZ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<View> cQ(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                arrayList.add(childAt);
                arrayList.addAll(cQ(childAt));
            }
        }
        return arrayList;
    }

    public void a() {
        this.aIT = v.aB(this.g).wR();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.aIS;
        if (activityLifecycleCallbacks == null) {
            this.aIS = new AnonymousClass1();
        } else {
            ((Application) this.g).unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
        ((Application) this.g).registerActivityLifecycleCallbacks(this.aIS);
    }

    public void b() {
        WeakReference<Activity> weakReference = aIV;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        aIV.get().finish();
    }
}
