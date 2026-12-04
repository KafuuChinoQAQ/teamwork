package com.ximalaya.ting.lite.main.home.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.j.j;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.android.xmtrace.widget.BasePopupWindow;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HomeChooseItemPopupWindow extends BasePopupWindow implements View.OnClickListener, View.OnKeyListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private View Xn;
    private BaseAdapter cqH;
    private TextView dsJ;
    private List<com.ximalaya.ting.android.host.data.model.b.d> dsU;
    private a duZ;
    private int dva;
    private View dvb;
    private RelativeLayout dvc;
    private GridView dvd;
    private Activity mActivity;

    public interface a {
        void cJ(int i, int i2);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeChooseItemPopupWindow.java", HomeChooseItemPopupWindow.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 53);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.view.HomeChooseItemPopupWindow", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axI() {
    }

    public HomeChooseItemPopupWindow(Activity activity, List<com.ximalaya.ting.android.host.data.model.b.d> list, int i) {
        super(activity);
        this.mActivity = activity;
        this.dva = i;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        int i2 = com.ximalaya.ting.android.a.a.h.main_home_choose_choose_category;
        this.Xn = (View) com.ximalaya.a.c.Hm().a(new h(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dsU = list;
        this.dsJ = (TextView) this.Xn.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_download_xmfull);
        this.dvc = (RelativeLayout) this.Xn.findViewById(com.ximalaya.ting.android.a.a.f.main_rl_down_info);
        this.Xn.findViewById(com.ximalaya.ting.android.a.a.f.main_pull_down_btn_up).setOnClickListener(this);
        this.Xn.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_container).setOnClickListener(this);
        this.dsJ.setOnClickListener(this);
        this.dvb = this.Xn.findViewById(com.ximalaya.ting.android.a.a.f.main_category_layout);
        this.dvd = (GridView) this.Xn.findViewById(com.ximalaya.ting.android.a.a.f.main_gv_items);
        int iCm = ((com.ximalaya.ting.android.framework.g.b.cm(activity) - (com.ximalaya.ting.android.framework.g.b.d(activity, 16.0f) * 2)) - (com.ximalaya.ting.android.framework.g.b.d(activity, 100.0f) * 3)) / 2;
        this.dvd.setNumColumns(3);
        this.dvd.setHorizontalSpacing(iCm);
        this.cqH = new ChooseItemAdapter(activity, this.dsU);
        this.dvd.setAdapter((ListAdapter) this.cqH);
        if (com.ximalaya.ting.android.host.util.a.h.eq(activity)) {
            this.dvc.setVisibility(8);
        } else {
            this.dvc.setVisibility(0);
        }
        this.Xn.setFocusable(true);
        this.Xn.setFocusableInTouchMode(true);
        this.Xn.setOnKeyListener(this);
        setAnimationStyle(0);
        setWidth(-1);
        setHeight(-1);
        setBackgroundDrawable(null);
        setTouchable(true);
        setFocusable(true);
        setContentView(this.Xn);
    }

    static final View a(HomeChooseItemPopupWindow homeChooseItemPopupWindow, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void nO(int i) {
        this.dva = i;
        this.cqH.notifyDataSetChanged();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rectMt;
        if (isShowing()) {
            return;
        }
        int i = 0;
        if (com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            this.dvc.setVisibility(8);
        } else {
            this.dvc.setVisibility(0);
            axJ();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            Activity activity = this.mActivity;
            if ((activity instanceof MainActivity) && (rectMt = ((MainActivity) activity).Mt()) != null) {
                i = rectMt.bottom;
            }
            if (i == 0) {
                i = view.getResources().getDisplayMetrics().heightPixels;
            }
            setHeight(i - rect.bottom);
        }
        super.showAsDropDown(view);
        if (this.dvb.getMeasuredHeight() <= 0) {
            this.Xn.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ximalaya.ting.lite.main.home.view.HomeChooseItemPopupWindow.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    view2.removeOnLayoutChangeListener(this);
                    HomeChooseItemPopupWindow.this.axI();
                }
            });
        } else {
            axI();
        }
    }

    static final void a(HomeChooseItemPopupWindow homeChooseItemPopupWindow, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_pull_down_btn_up || id == com.ximalaya.ting.android.a.a.f.main_ll_container) {
                homeChooseItemPopupWindow.dismiss();
            } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_download_xmfull) {
                homeChooseItemPopupWindow.dismiss();
                homeChooseItemPopupWindow.el(view);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void el(View view) {
        axK();
        j.VG().VH();
    }

    private void axJ() {
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6024).mO("dialogView").bj("currPage", "listeningToBook").bj("dialogTitle", "请选择分类").ath();
    }

    private void axK() {
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6025).mO("dialogClick").bj("currPage", "listeningToBook").bj("dialogTitle", "请选择分类").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "download").ath();
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        dismiss();
        return true;
    }

    private class ChooseItemAdapter extends HolderAdapter<com.ximalaya.ting.android.host.data.model.b.d> {
        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(View view, com.ximalaya.ting.android.host.data.model.b.d dVar, int i, HolderAdapter.a aVar) {
            if (q.KC().cV(view)) {
                HomeChooseItemPopupWindow.this.dva = i;
                notifyDataSetChanged();
                HomeChooseItemPopupWindow.this.dismiss();
                if (HomeChooseItemPopupWindow.this.duZ != null) {
                    HomeChooseItemPopupWindow.this.duZ.cJ(HomeChooseItemPopupWindow.this.dva, i);
                }
            }
        }

        public ChooseItemAdapter(Context context, List<com.ximalaya.ting.android.host.data.model.b.d> list) {
            super(context, list);
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public int IC() {
            return com.ximalaya.ting.android.a.a.h.main_item_home_choose_item_grid;
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public HolderAdapter.a buildHolder(View view) {
            return new a(view);
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.host.data.model.b.d dVar, int i) {
            a aVar2 = (a) aVar;
            aVar2.dvf.setText(dVar.getKeywordName());
            aVar2.dvf.setTextColor(Color.parseColor(i == HomeChooseItemPopupWindow.this.dva ? "#ffffff" : HomeChooseItemPopupWindow.this.mActivity.getString(com.ximalaya.ting.android.a.a.i.main_color_black)));
            aVar2.dvf.setBackgroundResource(i == HomeChooseItemPopupWindow.this.dva ? com.ximalaya.ting.android.a.a.e.main_round_bg_red_radius_100 : com.ximalaya.ting.android.a.a.e.main_round_bg_radius_f3f4f5_dp100);
            a((View) aVar2.dvf, dVar, i, aVar);
        }

        class a extends HolderAdapter.a {
            TextView dvf;

            public a(View view) {
                this.dvf = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_item_title);
            }
        }
    }

    public void a(a aVar) {
        this.duZ = aVar;
    }
}
