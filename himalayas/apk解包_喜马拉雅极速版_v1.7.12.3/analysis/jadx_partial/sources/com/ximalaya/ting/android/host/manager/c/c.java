package com.ximalaya.ting.android.host.manager.c;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static Map<String, String> bXy = new HashMap();

    public static void init(Context context) {
        final com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(context);
        String string = mVarFr.getString("downloaded_already");
        if (!TextUtils.isEmpty(string)) {
            try {
                bXy = (Map) new Gson().fromJson(string, new com.google.gson.c.a<Map<String, String>>() { // from class: com.ximalaya.ting.android.host.manager.c.c.1
                }.getType());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Map<String, String> map = bXy;
        if (map == null) {
            bXy = new HashMap();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() != null && !new File(entry.getValue()).exists()) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bXy.remove(arrayList.get(i));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new com.ximalaya.ting.android.opensdk.util.a().a(bXy, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.c.c.7
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                mVarFr.av("downloaded_already", str);
            }
        });
    }

    public static void a(Context context, View view, TextView textView, Advertis advertis) {
        View.OnClickListener onClickListenerA;
        if (view == null || textView == null || context == null) {
            return;
        }
        if (advertis != null) {
            if (TextUtils.isEmpty(advertis.getApkUrl())) {
                a(view, textView, advertis);
                return;
            }
            String strM = m(context, advertis.getScheme(), advertis.getApkUrl());
            textView.setText(strM);
            if ("打开".equals(strM)) {
                onClickListenerA = new AnonymousClass8(context, advertis);
            } else if ("安装".equals(strM)) {
                onClickListenerA = new AnonymousClass9(context, advertis);
            } else {
                onClickListenerA = a(context, advertis, com.ximalaya.ting.android.host.manager.k.a.VM().fu(advertis.getApkUrl()));
            }
            if (onClickListenerA == null) {
                a(view, textView, advertis);
                return;
            }
            q(view, -2, -2);
            view.setOnClickListener(null);
            AutoTraceHelper.d(view, "");
            view.setVisibility(0);
            if (!TextUtils.isEmpty(advertis.getImageUrl())) {
                a(view, advertis);
            } else if (view instanceof TextView) {
                TextView textView2 = (TextView) view;
                textView2.setTextSize(13.0f);
                textView2.setText("广告");
                textView2.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_circle_btn_bgk_big);
            }
            q(textView, -2, -2);
            textView.setOnClickListener(onClickListenerA);
            AutoTraceHelper.d(textView, advertis);
            textView.setVisibility(0);
            textView.setClickable(true);
            textView.setTextSize(13.0f);
            textView.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_circle_btn_bgk_big);
            return;
        }
        a(view, textView, advertis);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass8 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bXA;
        final /* synthetic */ Context val$context;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass8.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$3", "android.view.View", "v", "", "void"), 131);
        }

        AnonymousClass8(Context context, Advertis advertis) {
            this.val$context = context;
            this.bXA = advertis;
        }

        static final void a(AnonymousClass8 anonymousClass8, View view, org.a.a.a aVar) {
            try {
                c.as(anonymousClass8.val$context, anonymousClass8.bXA.getScheme());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$9, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass9 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bXA;
        final /* synthetic */ Context val$context;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass9.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$4", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_2);
        }

        AnonymousClass9(Context context, Advertis advertis) {
            this.val$context = context;
            this.bXA = advertis;
        }

        static final void a(AnonymousClass9 anonymousClass9, View view, org.a.a.a aVar) {
            c.at(anonymousClass9.val$context, anonymousClass9.bXA.getApkUrl());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private static void a(final View view, Advertis advertis) {
        if (advertis == null) {
            return;
        }
        if (view instanceof TextView) {
            com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).a(advertis.getAdMark(), new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.manager.c.c.10
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str, Bitmap bitmap) {
                    if (bitmap != null) {
                        c.q(view, bitmap.getWidth(), bitmap.getHeight());
                        if (view.getVisibility() == 0) {
                            if (Build.VERSION.SDK_INT >= 16) {
                                view.setBackground(new BitmapDrawable(bitmap));
                            } else {
                                view.setBackgroundDrawable(new BitmapDrawable(bitmap));
                            }
                        }
                    }
                }
            }, false);
        } else if (view instanceof ImageView) {
            com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).a((ImageView) view, advertis.getAdMark(), com.ximalaya.ting.android.host.a.d.host_ad_tag_native);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(View view, int i, int i2) {
        if (view == null || view.getLayoutParams() == null) {
            return;
        }
        view.getLayoutParams().width = i;
        view.getLayoutParams().height = i2;
    }

    public static void a(View view, TextView textView, Advertis advertis) {
        if (view instanceof TextView) {
            view.setVisibility(8);
            if (advertis != null && !TextUtils.isEmpty(advertis.getAdMark())) {
                textView.setText((CharSequence) null);
                textView.setBackgroundResource(0);
                textView.setClickable(false);
                textView.setOnClickListener(null);
                AutoTraceHelper.d(textView, "");
                textView.setVisibility(0);
                a(textView, advertis);
                return;
            }
            textView.setText(com.ximalaya.ting.android.host.a.h.host_ad_str);
            textView.setClickable(false);
            textView.setOnClickListener(null);
            AutoTraceHelper.d(textView, "");
            textView.setVisibility(0);
            textView.setTextSize(6.0f);
            textView.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_circle_btn_bgk);
            return;
        }
        if (view instanceof ImageView) {
            if (advertis != null) {
                com.ximalaya.ting.android.framework.c.h.bZ(view.getContext()).a((ImageView) view, advertis.getAdMark(), com.ximalaya.ting.android.host.a.d.host_ad_tag_native, 0, 0);
            }
            view.setVisibility(0);
            textView.setVisibility(8);
        }
    }

    public static void a(Context context, View view, TextView textView, Advertis advertis, com.c.a.a.b.b bVar, String str) {
        View.OnClickListener anonymousClass13;
        if (view == null || textView == null || context == null || bVar == null) {
            return;
        }
        if (!bVar.isAPP()) {
            a(view, textView, advertis);
            return;
        }
        textView.setText(a(bVar));
        if (bVar.getAPPStatus() == 4) {
            anonymousClass13 = new AnonymousClass11();
        } else if (bVar.getAPPStatus() == 0) {
            anonymousClass13 = new AnonymousClass12(bVar, textView, context, advertis, str);
        } else {
            anonymousClass13 = new AnonymousClass13(textView, bVar, context, advertis, str);
        }
        q(view, -2, -2);
        view.setOnClickListener(null);
        AutoTraceHelper.d(view, "");
        view.setBackgroundResource(0);
        a(view, advertis);
        view.setVisibility(0);
        q(textView, -2, -2);
        textView.setOnClickListener(anonymousClass13);
        AutoTraceHelper.d(textView, advertis);
        textView.setVisibility(0);
        textView.setClickable(true);
        textView.setTextSize(13.0f);
        textView.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_circle_btn_bgk_big);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$11, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass11 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass11.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$6", "android.view.View", "v", "", "void"), 266);
        }

        AnonymousClass11() {
        }

        static final void a(AnonymousClass11 anonymousClass11, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.framework.g.g.jr(com.ximalaya.ting.android.host.a.h.host_please_pause_by_notification);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$12, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass12 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
        final /* synthetic */ Advertis bUr;
        final /* synthetic */ com.c.a.a.b.b bXE;
        final /* synthetic */ TextView bXF;
        final /* synthetic */ String bXp;
        final /* synthetic */ Context val$context;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass12.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 284);
            ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$7", "android.view.View", "v", "", "void"), com.umeng.commonsdk.stateless.d.f4141a);
        }

        AnonymousClass12(com.c.a.a.b.b bVar, TextView textView, Context context, Advertis advertis, String str) {
            this.bXE = bVar;
            this.bXF = textView;
            this.val$context = context;
            this.bUr = advertis;
            this.bXp = str;
        }

        static final void a(AnonymousClass12 anonymousClass12, View view, org.a.a.a aVar) {
            if (MainApplication.getTopActivity() != null) {
                try {
                    Dialog dialogA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(MainApplication.getTopActivity(), anonymousClass12.bXE.getTitle(), new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.manager.c.c.12.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            Object parent = AnonymousClass12.this.bXF.getParent();
                            if (parent instanceof View) {
                                AnonymousClass12.this.bXE.onClicked((View) parent);
                                a.a(AnonymousClass12.this.val$context, AnonymousClass12.this.bUr, AnonymousClass12.this.bXp);
                            }
                        }
                    });
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, anonymousClass12, dialogA);
                    try {
                        dialogA.show();
                    } finally {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$13, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass13 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bUr;
        final /* synthetic */ com.c.a.a.b.b bXE;
        final /* synthetic */ TextView bXF;
        final /* synthetic */ String bXp;
        final /* synthetic */ Context val$context;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass13.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$8", "android.view.View", "v", "", "void"), 295);
        }

        AnonymousClass13(TextView textView, com.c.a.a.b.b bVar, Context context, Advertis advertis, String str) {
            this.bXF = textView;
            this.bXE = bVar;
            this.val$context = context;
            this.bUr = advertis;
            this.bXp = str;
        }

        static final void a(AnonymousClass13 anonymousClass13, View view, org.a.a.a aVar) {
            Object parent = anonymousClass13.bXF.getParent();
            if (parent instanceof View) {
                anonymousClass13.bXE.onClicked((View) parent);
                a.a(anonymousClass13.val$context, anonymousClass13.bUr, anonymousClass13.bXp);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private static String a(com.c.a.a.b.b bVar) {
        if (bVar == null) {
            return "......";
        }
        int aPPStatus = bVar.getAPPStatus();
        if (aPPStatus == 4) {
            return "暂停下载";
        }
        if (aPPStatus == 8) {
            return "点击安装";
        }
        if (aPPStatus == 16) {
            return "下载失败,点击重试";
        }
        switch (aPPStatus) {
            case 0:
                return "点击下载";
            case 1:
                return "点击启动";
            case 2:
                return "点击更新";
            default:
                return "查看详情";
        }
    }

    private static View.OnClickListener a(Context context, Advertis advertis, int i) {
        com.ximalaya.ting.android.xmutil.d.d("DownloadService", "广告的类型是   " + i);
        if (advertis == null) {
            return null;
        }
        String apkUrl = advertis.getApkUrl();
        if (TextUtils.isEmpty(apkUrl)) {
            return null;
        }
        if (i == 1) {
            return new AnonymousClass14(apkUrl);
        }
        if (i == 2 || i == 8 || i == 9) {
            return new AnonymousClass2(apkUrl);
        }
        if (i == 3) {
            if (advertis.getLinkType() == 1 && TextUtils.isEmpty(apkUrl)) {
                return null;
            }
            if (advertis.getOpenlinkType() == 0) {
                return new AnonymousClass3(advertis, apkUrl);
            }
            if (advertis.getOpenlinkType() != 1 || context == null) {
                return null;
            }
            return new AnonymousClass4(advertis, context, apkUrl);
        }
        if (i == 0) {
            return new AnonymousClass5(context, advertis);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$14, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass14 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ String bXz;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass14.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$9", "android.view.View", "v", "", "void"), 369);
        }

        AnonymousClass14(String str) {
            this.bXz = str;
        }

        static final void a(AnonymousClass14 anonymousClass14, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.k.a.VM().fs(anonymousClass14.bXz);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ String bXz;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$10", "android.view.View", "v", "", "void"), 376);
        }

        AnonymousClass2(String str) {
            this.bXz = str;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            com.ximalaya.ting.android.host.manager.k.a.VM().ft(anonymousClass2.bXz);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
        final /* synthetic */ Advertis bXA;
        final /* synthetic */ String bXz;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 395);
            ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$11", "android.view.View", "v", "", "void"), 388);
        }

        AnonymousClass3(Advertis advertis, String str) {
            this.bXA = advertis;
            this.bXz = str;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (MainApplication.getTopActivity() != null) {
                try {
                    Dialog dialogA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(MainApplication.getTopActivity(), anonymousClass3.bXA.getName(), new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.manager.c.c.3.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            com.ximalaya.ting.android.host.manager.k.a.VM().hM(AnonymousClass3.this.bXz);
                        }
                    });
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, anonymousClass3, dialogA);
                    try {
                        dialogA.show();
                    } finally {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
        final /* synthetic */ Advertis bXA;
        final /* synthetic */ String bXz;
        final /* synthetic */ Context val$context;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR);
            ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$12", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE);
        }

        AnonymousClass4(Advertis advertis, Context context, String str) {
            this.bXA = advertis;
            this.val$context = context;
            this.bXz = str;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (MainApplication.getTopActivity() != null) {
                try {
                    Dialog dialogA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(MainApplication.getTopActivity(), anonymousClass4.bXA.getName(), new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.manager.c.c.4.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            c.al(AnonymousClass4.this.val$context, AnonymousClass4.this.bXz);
                        }
                    });
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, anonymousClass4, dialogA);
                    try {
                        dialogA.show();
                    } finally {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.c$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis bXA;
        final /* synthetic */ Context val$context;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AdStateManage.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.AdStateManage$13", "android.view.View", "v", "", "void"), 429);
        }

        AnonymousClass5(Context context, Advertis advertis) {
            this.val$context = context;
            this.bXA = advertis;
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            c.init(anonymousClass5.val$context);
            c.at(anonymousClass5.val$context, anonymousClass5.bXA.getApkUrl());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public static void al(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String m(Context context, String str, String str2) {
        if (ar(context, str)) {
            return "打开";
        }
        return bXy.containsKey(str2) ? "安装" : com.ximalaya.ting.android.host.manager.k.a.VM().hL(str2);
    }

    private static boolean ar(Context context, String str) {
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void as(Context context, String str) {
        PackageInfo packageInfo;
        ResolveInfo next;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(packageInfo.packageName);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() == 0 || (next = listQueryIntentActivities.iterator().next()) == null) {
            return;
        }
        String str2 = next.activityInfo.packageName;
        String str3 = next.activityInfo.name;
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.setFlags(268435456);
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setComponent(new ComponentName(str2, str3));
        context.startActivity(intent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void at(Context context, String str) {
        if (bXy == null) {
            bXy = new HashMap();
        }
        String str2 = bXy.get(str);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str2);
        if (file.exists()) {
            String upperCase = file.getName().toUpperCase();
            if (TextUtils.isEmpty(upperCase) || !upperCase.endsWith(".APK")) {
                return;
            }
            Uri uriFromFile = com.ximalaya.ting.android.framework.g.j.fromFile(file);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uriFromFile.toString()));
            if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriFromFile, mimeTypeFromExtension);
            intent.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            com.ximalaya.ting.android.host.util.a.l.j(context, intent);
            return;
        }
        com.ximalaya.ting.android.framework.g.g.g("下载的文件已经删除,请重新下载", 0L);
        bXy.remove(str);
        final com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(context);
        new com.ximalaya.ting.android.opensdk.util.a().a(bXy, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.c.c.6
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str3) {
                mVarFr.av("downloaded_already", str3);
            }
        });
    }
}
