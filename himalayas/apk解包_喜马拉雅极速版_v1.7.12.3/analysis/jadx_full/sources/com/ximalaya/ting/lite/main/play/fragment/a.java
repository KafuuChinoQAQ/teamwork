package com.ximalaya.ting.lite.main.play.fragment;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.play.adapter.ChooseTrackQualityAdapter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.host.view.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private InterfaceC0321a dxH;

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.fragment.a$a, reason: collision with other inner class name */
    public interface InterfaceC0321a {
        void avR();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ChooseTrackQualityDialog.java", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 34);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "android.view.View", "v", "", "void"), 83);
    }

    public a(Context context, BaseBottonDialogAdapter baseBottonDialogAdapter, InterfaceC0321a interfaceC0321a) {
        super(context, baseBottonDialogAdapter);
        this.dxH = interfaceC0321a;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new b(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    static final void a(a aVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar2) {
        if (i == 1) {
            aVar.nT(100);
        } else if (i == 2) {
            aVar.nT(0);
        } else if (i == 3) {
            aVar.nT(1);
        }
    }

    private void nT(int i) {
        p.getDownloadService().activeTrackQualitySetting();
        p.getDownloadService().setTrackQualityLevel(i);
        dismiss();
        InterfaceC0321a interfaceC0321a = this.dxH;
        if (interfaceC0321a != null) {
            interfaceC0321a.avR();
        }
        String str = null;
        if (i != 100) {
            switch (i) {
                case 0:
                    str = "标准";
                    break;
                case 1:
                    str = "高清";
                    break;
            }
        } else {
            str = "自动选择";
        }
        new com.ximalaya.ting.android.host.xdcs.a.b().setSrcModule("音质选择").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(str).statIting("lite-event", "pageClick");
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        super.onClick(view);
        if (view.getId() == com.ximalaya.ting.android.a.a.f.host_tv_edit_dialog) {
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcModule("音质选择").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("取消").statIting("lite-event", "pageClick");
        }
    }

    @Override // com.ximalaya.ting.android.host.view.a, android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public static a a(Context context, InterfaceC0321a interfaceC0321a) {
        a aVar = new a(context, new ChooseTrackQualityAdapter(context, Arrays.asList(new com.ximalaya.ting.android.host.model.j.a(-1, "智能选择", 1, "根据是否连接WiFi自动切换音质选择"), new com.ximalaya.ting.android.host.model.j.a(-1, "标准音质", 2, "流量消耗少，网络条件差时推荐"), new com.ximalaya.ting.android.host.model.j.a(com.ximalaya.ting.android.a.a.e.main_ic_track_quality_high, "高清音质", 3, "更高收听品质的选择，日常使用推荐"))), interfaceC0321a);
        aVar.ka("选择下载音质");
        aVar.ev(false);
        return aVar;
    }
}
