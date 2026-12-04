package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
class d extends Handler {
    NativeHybridFragment bLg;
    private a bLm = new a();

    d(NativeHybridFragment nativeHybridFragment) {
        this.bLg = null;
        this.bLg = nativeHybridFragment;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment == null || !nativeHybridFragment.IX()) {
            com.ximalaya.ting.android.xmutil.d.e("MyNativeHybridHandler", "skip handleMessage fragment is not out");
            return;
        }
        boolean z = false;
        if ((message.what & 4) == 4) {
            this.bLg.getTitleView().a(new com.ximalaya.ting.android.hybridview.view.c("feedback", "帮助与反馈", "", -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.d.1
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() {
                    try {
                        d.this.bLg.F(com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().Uc());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }));
            z = true;
        }
        if ((message.what & 32) == 32) {
            this.bLg.getTitleView().Ql().setVisibility(4);
            z = true;
        }
        if ((message.what & 64) == 64) {
            this.bLg.getTitleView().a(new com.ximalaya.ting.android.hybridview.view.c("contact", "意见反馈", "", -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.d.2
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() {
                    if (d.this.bLg.eY() != null) {
                        try {
                            d.this.bLg.F(com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().Uc());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }));
            z = true;
        }
        if ((message.what & 16) == 16) {
            this.bLg.getTitleView().a(new com.ximalaya.ting.android.hybridview.view.c("share", "分享", "host_image_share", -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.d.3
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() throws Throwable {
                    if (d.this.bLm != null) {
                        d.this.bLm.onClick(null);
                    }
                }
            }));
            z = true;
        }
        if ((message.what & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024 && this.bLg.getTitleView() != null && this.bLg.getTitleView().gT("share") != null) {
            this.bLg.getTitleView().gU("share");
            z = true;
        }
        if ((message.what & WXMediaMessage.TITLE_LENGTH_LIMIT) == 512 && this.bLg.getTitleView() != null) {
            if (this.bLg.getTitleView().gT("share") != null) {
                this.bLg.getTitleView().gU("share");
            }
            final View.OnClickListener onClickListener = (View.OnClickListener) message.obj;
            this.bLg.getTitleView().a(new com.ximalaya.ting.android.hybridview.view.c("share", "分享", "host_image_share", -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.d.4
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() {
                    onClickListener.onClick(null);
                }
            }));
            z = true;
        }
        if ((message.what & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) == 128) {
            final com.ximalaya.ting.android.host.util.e.f.a aVar = (com.ximalaya.ting.android.host.util.e.f.a) message.obj;
            this.bLg.getTitleView().a(new com.ximalaya.ting.android.hybridview.view.c(aVar.tag, aVar.content > 0 ? this.bLg.getResources().getString(aVar.content) : "", "", -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.d.5
                @Override // com.ximalaya.ting.android.hybridview.view.c.a
                public void NT() {
                    if (aVar.cqj != null) {
                        aVar.cqj.onClick(null);
                    }
                }
            }));
            z = true;
        }
        if (z) {
            this.bLg.getTitleView().Qk();
        }
    }

    class a implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("MyNativeHybridHandler.java", a.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.web.nativeweb.MyNativeHybridHandler$ShareClickListener", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_1);
        }

        a() {
        }

        static final void a(a aVar, View view, org.a.a.a aVar2) {
            d.this.OT();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OT() {
        int iIntValue;
        new com.ximalaya.ting.android.host.xdcs.a.b().setSrcModule("分享").statIting(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, com.ximalaya.ting.android.host.xdcs.a.b.SHARE_SERVICE_ID);
        com.ximalaya.ting.android.host.model.share.c cVar = new com.ximalaya.ting.android.host.model.share.c();
        if (TextUtils.isEmpty(this.bLg.bLC.bMd)) {
            String title = this.bLg.getWebView().getTitle();
            if (title == null) {
                com.ximalaya.ting.android.framework.g.g.eQ("网页正在加载中...");
                return;
            }
            cVar.setTitle(title);
        } else {
            cVar.setTitle(this.bLg.bLC.bMd);
        }
        if (this.bLg.bLC.bMc == null) {
            this.bLg.bLC.bMc = "";
        }
        cVar.setPicUrl(this.bLg.bLC.bMc);
        if (TextUtils.isEmpty(this.bLg.bLC.bMe)) {
            cVar.setUrl(this.bLg.getWebView().getUrl());
        } else {
            cVar.setUrl(this.bLg.bLC.bMe);
        }
        if (this.bLg.bLC.aYI == null) {
            this.bLg.bLC.aYI = "";
        }
        cVar.setContent(this.bLg.bLC.aYI);
        if (!TextUtils.isEmpty(cVar.getUrl()) && cVar.getUrl().contains(com.ximalaya.ting.android.host.util.b.e.aad().aap())) {
            try {
                iIntValue = Integer.valueOf(x.fI(cVar.getUrl())).intValue();
            } catch (Exception unused) {
                iIntValue = -1;
            }
            if (iIntValue < 0) {
                com.ximalaya.ting.android.framework.g.g.fz("活动不存在！");
                return;
            } else {
                r.b(this.bLg.eY(), iIntValue, 14);
                return;
            }
        }
        if (this.bLg.eY() != null) {
            if (TextUtils.equals(cVar.getTitle(), "新功能介绍")) {
                cVar.setTitle("喜马拉雅又有新花样啦");
                cVar.setContent("老司机带你5秒钟玩转喜马拉雅 ");
            }
            if (TextUtils.equals(cVar.getTitle(), "特色功能介绍")) {
                cVar.setTitle("喜马特色功能等你发现");
                cVar.setContent("听友都说，这里有小惊喜，一定要告诉大家～");
            }
            NativeHybridFragment nativeHybridFragment = this.bLg;
            nativeHybridFragment.bLz = r.a(nativeHybridFragment.eY(), cVar, 19);
            if (this.bLg.bLz != null) {
                this.bLg.bLz.a(this.bLg.Os().NW().getAdvertis(), 4, this.bLg.Os().NW().getSourceId());
                this.bLg.bLz.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.d.6
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        d.this.bLg.bLz = null;
                    }
                });
            }
        }
    }
}
