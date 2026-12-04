package com.ximalaya.ting.lite.main.play.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.model.play.OneKeyMetadatasModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OneKeyChooseTypeDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView dop;
    private com.ximalaya.ting.lite.main.base.a.a<OneKeyMetadatasModel> dsL;
    private RecyclerView dxe;
    private a dxh;
    private boolean bGV = false;
    private long dxf = -100;
    private List<OneKeyMetadatasModel> dxg = new ArrayList();

    public interface a {
        void a(OneKeyMetadatasModel oneKeyMetadatasModel);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("OneKeyChooseTypeDialogFragment.java", OneKeyChooseTypeDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 53);
    }

    static final View a(OneKeyChooseTypeDialogFragment oneKeyChooseTypeDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_dialog_onekey_choose_type;
        View view = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dop = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cancel);
        this.dxe = (RecyclerView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_rv_type);
        ayr();
        view.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.a(view, "default", "");
        this.dop.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(this.dop, "default", "");
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("OneKeyChooseTypeDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment$1", "android.view.View", "v", "", "void"), 63);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            OneKeyChooseTypeDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("OneKeyChooseTypeDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment$2", "android.view.View", "v", "", "void"), 70);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            OneKeyChooseTypeDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void ayr() {
        ArrayList parcelableArrayList;
        this.dxg.clear();
        Bundle arguments = getArguments();
        if (arguments != null && (parcelableArrayList = arguments.getParcelableArrayList("key_metadatas_model_list")) != null && parcelableArrayList.size() != 0) {
            this.dxg.addAll(parcelableArrayList);
        }
        this.dsL = new com.ximalaya.ting.lite.main.base.a.a<OneKeyMetadatasModel>(eY(), this.dxg) { // from class: com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment.3
            @Override // com.ximalaya.ting.lite.main.base.a.a
            public void a(com.ximalaya.ting.lite.main.base.a.c cVar, OneKeyMetadatasModel oneKeyMetadatasModel, int i, int i2) {
                if (oneKeyMetadatasModel.id == OneKeyChooseTypeDialogFragment.this.dxf) {
                    cVar.cB(com.ximalaya.ting.android.a.a.f.main_tv_title, com.ximalaya.ting.android.a.a.e.main_round_bg_red_radius_100);
                    cVar.cE(com.ximalaya.ting.android.a.a.f.main_tv_title, -1);
                } else {
                    cVar.cB(com.ximalaya.ting.android.a.a.f.main_tv_title, com.ximalaya.ting.android.a.a.e.main_round_bg_radius_f3f4f5_dp100);
                    cVar.cE(com.ximalaya.ting.android.a.a.f.main_tv_title, WebView.NIGHT_MODE_COLOR);
                }
                cVar.O(com.ximalaya.ting.android.a.a.f.main_tv_title, oneKeyMetadatasModel.name);
                cVar.b(new AnonymousClass1(cVar, i2, oneKeyMetadatasModel));
            }

            /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment$3$1, reason: invalid class name */
            class AnonymousClass1 implements View.OnClickListener {
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
                final /* synthetic */ com.ximalaya.ting.lite.main.base.a.c dxj;
                final /* synthetic */ OneKeyMetadatasModel dxk;
                final /* synthetic */ int sp;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("OneKeyChooseTypeDialogFragment.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.OneKeyChooseTypeDialogFragment$3$1", "android.view.View", "v", "", "void"), 102);
                }

                AnonymousClass1(com.ximalaya.ting.lite.main.base.a.c cVar, int i, OneKeyMetadatasModel oneKeyMetadatasModel) {
                    this.dxj = cVar;
                    this.sp = i;
                    this.dxk = oneKeyMetadatasModel;
                }

                static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                    if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                        AutoTraceHelper.a(anonymousClass1.dxj.itemView, "default", new AutoTraceHelper.DataWrap(anonymousClass1.sp, anonymousClass1.dxk));
                        OneKeyChooseTypeDialogFragment.this.dismissAllowingStateLoss();
                        if (anonymousClass1.dxk.id != OneKeyChooseTypeDialogFragment.this.dxf && OneKeyChooseTypeDialogFragment.this.dxh != null) {
                            OneKeyChooseTypeDialogFragment.this.dxh.a(anonymousClass1.dxk);
                        }
                        OneKeyChooseTypeDialogFragment.this.bL(anonymousClass1.dxk.id);
                    }
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws Throwable {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                    PluginAgent.aspectOf().onClick(aVarA);
                    com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
                }
            }

            @Override // com.ximalaya.ting.lite.main.base.a.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int e(OneKeyMetadatasModel oneKeyMetadatasModel, int i) {
                return com.ximalaya.ting.android.a.a.h.main_item_onekey_choose_item_grid;
            }
        };
        this.dxe.setAdapter(this.dsL);
        this.dxe.setLayoutManager(new GridLayoutManager(eY(), 3));
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(com.ximalaya.ting.android.a.a.j.host_popup_window_from_bottom_animation);
        }
        return dialogOnCreateDialog;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.bGV = false;
    }

    public boolean isShowing() {
        return this.bGV;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        com.ximalaya.ting.lite.main.base.a.a<OneKeyMetadatasModel> aVar = this.dsL;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    public void bL(long j) {
        this.dxf = j;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    public void a(a aVar) {
        this.dxh = aVar;
    }
}
