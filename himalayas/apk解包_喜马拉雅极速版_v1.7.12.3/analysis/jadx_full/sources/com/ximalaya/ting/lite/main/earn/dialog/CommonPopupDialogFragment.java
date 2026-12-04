package com.ximalaya.ting.lite.main.earn.dialog;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFullScreenDialogFragment;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class CommonPopupDialogFragment extends BaseFullScreenDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ImageView doi;
    public com.ximalaya.ting.android.host.model.earn.c doj;
    private com.ximalaya.ting.android.host.b.a dok;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CommonPopupDialogFragment.java", CommonPopupDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 63);
    }

    public static Bundle a(com.ximalaya.ting.android.host.model.earn.c cVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_argument_dialog_data_model", cVar);
        return bundle;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("key_argument_dialog_data_model");
            if (serializable instanceof com.ximalaya.ting.android.host.model.earn.c) {
                this.doj = (com.ximalaya.ting.android.host.model.earn.c) serializable;
            }
        }
        if (this.doj == null) {
            this.doj = new com.ximalaya.ting.android.host.model.earn.c(0);
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_common_popup;
        View view = (View) com.ximalaya.a.c.Hm().a(new i(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.doi = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_guide_banner);
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        awR();
        this.doi.setOnClickListener(new AnonymousClass1());
        viewFindViewById.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(this.doi, "default", "");
        AutoTraceHelper.a(viewFindViewById, "default", "");
        awQ();
        return view;
    }

    static final View a(CommonPopupDialogFragment commonPopupDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CommonPopupDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment$1", "android.view.View", "v", "", "void"), 73);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                CommonPopupDialogFragment.this.dX(view);
                CommonPopupDialogFragment.this.dismissAllowingStateLoss();
                CommonPopupDialogFragment.this.awP();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CommonPopupDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment$2", "android.view.View", "v", "", "void"), 84);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                CommonPopupDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void awQ() {
        switch (this.doj.from) {
            case 1:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10084).mO("dialogView").bj("cardUrl", this.doj.linkUrl).ath();
                break;
            case 2:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(12095).mO("dialogView").ath();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awP() {
        switch (this.doj.from) {
            case 1:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10085).mO("dialogClick").bj("cardUrl", this.doj.linkUrl).ath();
                break;
            case 2:
                new com.ximalaya.ting.android.xmtrace.g.j().nl(12096).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "马上提现").ath();
                break;
        }
    }

    void awR() {
        if (this.doi == null) {
            return;
        }
        com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(this.doi, this.doj.imageUrl, -1, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment.3
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, Bitmap bitmap) {
                if (CommonPopupDialogFragment.this.doi == null || bitmap == null) {
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                com.ximalaya.ting.android.host.c.e.log("未登录弹框==宽度=" + width + "  高度==" + height);
                if (width <= 0 || height <= 0) {
                    return;
                }
                int iD = com.ximalaya.ting.android.framework.g.b.d(CommonPopupDialogFragment.this.eY(), 300.0f);
                int i = (height * iD) / width;
                ViewGroup.LayoutParams layoutParams = CommonPopupDialogFragment.this.doi.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iD;
                    layoutParams.height = i;
                    CommonPopupDialogFragment.this.doi.setLayoutParams(layoutParams);
                }
                com.ximalaya.ting.android.host.c.e.log("设置==宽度=" + iD + "  高度==" + i);
            }
        });
    }

    public void a(com.ximalaya.ting.android.host.b.a aVar) {
        this.dok = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dX(View view) {
        String str = this.doj.linkUrl;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("iting://") || str.startsWith("uting://")) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(eY(), Uri.parse(str));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) fragmentActivityEY;
            if (str.startsWith("http") || str.startsWith("https")) {
                Bundle bundle = new Bundle();
                bundle.putString("extra_url", str);
                mainActivity.a(NativeHybridFragment.H(bundle), view, 0, 0);
            }
        }
    }
}
