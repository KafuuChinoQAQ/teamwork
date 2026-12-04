package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.framework.view.dialog.l {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private Activity aYD;
    private GridView bHc;
    private k chQ;
    private i.b chR;
    private ShareDialogAdapter chS;
    private ShareDialogAdapter chT;
    private List<com.ximalaya.ting.android.shareservice.a> chU;
    private LinearLayout chV;
    private TextView chW;
    private View chX;
    private boolean chY;
    private int chZ;
    private Advertis mAdvertis;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ShareDialog.java", d.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.UNZIP_IO_ERROR);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED);
    }

    public d(Activity activity, k kVar, boolean z, i.b bVar) {
        super(activity, com.ximalaya.ting.android.host.a.i.host_share_dialog);
        this.chU = new ArrayList();
        this.chY = true;
        this.chZ = 4;
        this.aYD = activity;
        this.chQ = kVar;
        this.chR = bVar;
        this.chY = z;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    private void Yc() {
        long dataId;
        String str = "";
        int i = this.chQ.ciK;
        if (i != 19) {
            switch (i) {
                case 11:
                    str = "playPage";
                    dataId = this.chQ.ciz.getDataId();
                    break;
                case 12:
                    str = "albumPage";
                    dataId = this.chQ.Yi().getId();
                    break;
                default:
                    dataId = 0;
                    break;
            }
        } else {
            str = "navMe";
            dataId = 0;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.xmtrace.g.j jVarBj = new com.ximalaya.ting.android.xmtrace.g.j().nl(6028).mO("dialogView").bj("currPage", str);
        if (dataId > 0) {
            jVarBj.bj("currPageId", dataId + "");
        }
        jVarBj.bj("dialogTitle", "分享").ath();
    }

    public void kC(int i) {
        this.chZ = i;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(Yd());
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (com.ximalaya.ting.android.host.util.a.c.N(this.aYD) && !r.cy(this.aYD)) {
                attributes.height = -1;
                window.setGravity(5);
                window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_popup_window_from_right_animation);
            } else {
                attributes.width = -1;
                window.setGravity(80);
                window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_popup_window_from_bottom_animation);
            }
            window.setAttributes(attributes);
        }
    }

    private View Yd() {
        QE();
        initListener();
        return this.chV;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        try {
            Yc();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void QE() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = com.ximalaya.ting.android.host.a.f.host_view_share_grid;
        this.chV = (LinearLayout) ((View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
        this.chW = (TextView) this.chV.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_share_title);
        this.bHc = (GridView) this.chV.findViewById(com.ximalaya.ting.android.host.a.e.host_share_grid);
        this.chU = Ye();
        List<com.ximalaya.ting.android.shareservice.a> list = this.chU;
        int size = list == null ? 0 : list.size();
        if (size > 0) {
            int iCm = com.ximalaya.ting.android.framework.g.b.cm(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iCm, com.ximalaya.ting.android.framework.g.b.d(getContext(), 120.0f));
            layoutParams.gravity = 16;
            this.bHc.setLayoutParams(layoutParams);
            this.bHc.setColumnWidth(iCm / size);
        }
        this.bHc.setNumColumns(size);
        this.chS = new ShareDialogAdapter(this.aYD, this.chU, this.chQ.ciK == 46);
        this.chS.en(false);
        this.bHc.setAdapter((ListAdapter) this.chS);
        String str = "";
        k kVar = this.chQ;
        if (kVar != null) {
            int i2 = kVar.ciK;
            if (i2 != 19) {
                switch (i2) {
                    case 11:
                        str = "分享声音";
                        break;
                    case 12:
                        str = "分享节目";
                        break;
                }
            } else {
                str = "分享给好友";
            }
        }
        if (TextUtils.isEmpty(str)) {
            this.chW.setVisibility(8);
        } else {
            this.chW.setVisibility(0);
            this.chW.setText(str);
        }
    }

    static final View a(d dVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private List<com.ximalaya.ting.android.shareservice.a> Ye() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(i.jn(IShareDstType.SHARE_TYPE_WX_CIRCLE));
        arrayList.add(i.jn(IShareDstType.SHARE_TYPE_WX_FRIEND));
        arrayList.add(i.jn(IShareDstType.SHARE_TYPE_SINA_WB));
        arrayList.add(i.jn(IShareDstType.SHARE_TYPE_QQ));
        return arrayList;
    }

    private void initListener() {
        this.chS.a(new ShareDialogAdapter.a() { // from class: com.ximalaya.ting.android.host.manager.share.d.1
            @Override // com.ximalaya.ting.android.host.manager.share.ShareDialogAdapter.a
            public void b(View view, com.ximalaya.ting.android.shareservice.a aVar, int i, List<com.ximalaya.ting.android.shareservice.a> list) {
                d.this.a(view, aVar, i, list);
            }
        });
        ShareDialogAdapter shareDialogAdapter = this.chT;
        if (shareDialogAdapter != null) {
            shareDialogAdapter.a(new ShareDialogAdapter.a() { // from class: com.ximalaya.ting.android.host.manager.share.d.2
                @Override // com.ximalaya.ting.android.host.manager.share.ShareDialogAdapter.a
                public void b(View view, com.ximalaya.ting.android.shareservice.a aVar, int i, List<com.ximalaya.ting.android.shareservice.a> list) {
                    d.this.a(view, aVar, i, list);
                }
            });
        }
        Button button = (Button) this.chV.findViewById(com.ximalaya.ting.android.host.a.e.host_cancle_share_and_dismiss);
        button.setOnClickListener(new AnonymousClass3());
        k kVar = this.chQ;
        if (kVar != null && kVar.ciK == 46) {
            button.setBackgroundColor(android.support.v4.content.a.m(getContext(), com.ximalaya.ting.android.host.a.b.host_color_333333));
            button.setTextColor(android.support.v4.content.a.m(getContext(), com.ximalaya.ting.android.host.a.b.host_white));
        }
        AutoTraceHelper.d(button, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.share.d$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ShareDialog.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.share.ShareDialog$3", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.THROWABLE_QBSDK_INIT);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            d.this.dismiss();
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcModule("selectSharePlatform").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("cancel").statIting("lite-event", "pageClick");
            if (d.this.aYD != null) {
                android.support.v4.content.c.N(d.this.aYD).f(new Intent("com.ximalaya.android.ting.ACTION_CANCEL_SHARE_DIALOG"));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, com.ximalaya.ting.android.shareservice.a aVar, int i, List<com.ximalaya.ting.android.shareservice.a> list) {
        com.ximalaya.ting.android.shareservice.a aVar2;
        Activity activity = this.aYD;
        if (activity != null && com.ximalaya.ting.android.host.util.a.c.N(activity) && !r.cy(this.aYD)) {
            this.aYD.setRequestedOrientation(1);
        }
        dismiss();
        if (i < 0 || list == null || i >= list.size() || (aVar2 = list.get(i)) == null) {
            com.ximalaya.ting.android.framework.g.g.fz("无效的选择，请重新尝试！");
            return;
        }
        this.chQ.ciL = aVar2.getEnName();
        try {
            a(aVar2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.aYD != null) {
            Intent intent = new Intent("com.ximalaya.android.ting.ACTION_SELECT_SHARE_DEST_TYPE");
            intent.putExtra("key_share_dest_type", this.chQ.ciL);
            android.support.v4.content.c.N(this.aYD).f(intent);
        }
        i.b bVar = this.chR;
        if (bVar != null) {
            bVar.c(aVar2);
        }
    }

    private void a(com.ximalaya.ting.android.shareservice.a aVar) {
        long dataId;
        String str = "";
        int i = this.chQ.ciK;
        if (i != 19) {
            switch (i) {
                case 11:
                    str = "playPage";
                    dataId = this.chQ.ciz.getDataId();
                    break;
                case 12:
                    str = "albumPage";
                    dataId = this.chQ.Yi().getId();
                    break;
                default:
                    dataId = 0;
                    break;
            }
        } else {
            str = "navMe";
            dataId = 0;
        }
        com.ximalaya.ting.android.xmtrace.g.j jVarBj = new com.ximalaya.ting.android.xmtrace.g.j().nl(6029).mO("dialogClick").bj("currPage", str);
        if (dataId > 0) {
            jVarBj.bj("currPageId", dataId + "");
        }
        jVarBj.bj("dialogTitle", "share").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, aVar.getEnName()).ath();
    }

    @Override // com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ShareDialogAdapter shareDialogAdapter = this.chS;
        if (shareDialogAdapter != null) {
            shareDialogAdapter.Yf();
        }
        ShareDialogAdapter shareDialogAdapter2 = this.chT;
        if (shareDialogAdapter2 != null) {
            shareDialogAdapter2.Yf();
        }
    }

    public void a(Advertis advertis, int i, String str) {
        this.mAdvertis = advertis;
        if (advertis != null) {
            View view = this.chX;
            if (view == null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                int i2 = com.ximalaya.ting.android.host.a.f.host_share_or_more_ad_layout;
                LinearLayout linearLayout = this.chV;
                this.chX = (View) com.ximalaya.a.c.Hm().a(new h(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), linearLayout, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), linearLayout, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                LinearLayout linearLayout2 = this.chV;
                if (linearLayout2 != null) {
                    linearLayout2.addView(this.chX, 0);
                }
            } else {
                view.setVisibility(0);
            }
            ImageView imageView = (ImageView) this.chX.findViewById(com.ximalaya.ting.android.host.a.e.host_share_ad_cover);
            ImageView imageView2 = (ImageView) this.chX.findViewById(com.ximalaya.ting.android.host.a.e.host_share_ad_sub_cover);
            ImageView imageView3 = (ImageView) this.chX.findViewById(com.ximalaya.ting.android.host.a.e.host_share_ad_mark);
            com.ximalaya.ting.android.framework.c.h.bZ(getContext()).a(imageView, advertis.getImageUrl(), -1);
            com.ximalaya.ting.android.framework.c.h.bZ(getContext()).a(imageView2, advertis.getSubCover(), -1);
            com.ximalaya.ting.android.framework.c.h.bZ(getContext()).a(imageView3, advertis.getAdMark(), com.ximalaya.ting.android.host.a.d.host_ad_tag_no_bg, 0, com.ximalaya.ting.android.framework.g.b.d(getContext(), 12.0f));
            if (com.ximalaya.ting.android.host.manager.c.a.c(advertis)) {
                this.chX.setOnClickListener(new AnonymousClass4(advertis, i, str));
                AutoTraceHelper.d(this.chX, advertis);
            } else {
                this.chX.setOnClickListener(null);
                AutoTraceHelper.d(this.chX, "");
            }
            com.ximalaya.ting.android.host.manager.c.a.b(getContext(), advertis, new com.ximalaya.ting.android.host.model.ad.d.a("tingShow", "share_float").sourcePage(i).sourceId(str).build());
            return;
        }
        View view2 = this.chX;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    static final View a(d dVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.share.d$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ Advertis cib;
        final /* synthetic */ int cic;
        final /* synthetic */ String cie;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ShareDialog.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.share.ShareDialog$4", "android.view.View", "v", "", "void"), 432);
        }

        AnonymousClass4(Advertis advertis, int i, String str) {
            this.cib = advertis;
            this.cic = i;
            this.cie = str;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            d.this.dismiss();
            com.ximalaya.ting.android.host.manager.c.a.c(d.this.getContext(), anonymousClass4.cib, new com.ximalaya.ting.android.host.model.ad.d.a("tingClick", "share_float").sourcePage(anonymousClass4.cic).sourceId(anonymousClass4.cie).build());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void C(int i, String str) {
        if (this.mAdvertis != null) {
            com.ximalaya.ting.android.host.manager.c.a.b(getContext(), this.mAdvertis, new com.ximalaya.ting.android.host.model.ad.d.a("tingShow", "share_float").sourcePage(i).sourceId(str).build());
        }
    }
}
