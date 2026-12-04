package com.ximalaya.ting.lite.main.setting.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.a.c;
import com.ximalaya.ting.android.host.util.a.k;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment;
import java.util.List;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes2.dex */
public class PlanTerminateAdapter extends BaseAdapter {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private final Activity aYD;
    private final m cQp;
    private final List<com.ximalaya.ting.android.host.data.model.f.a> dCb;
    private final PlanTerminateFragment dCc;
    boolean isSwitchOn;
    private final LayoutInflater layoutInflater;
    private final List<com.ximalaya.ting.android.host.data.model.f.a> list;

    public static class a {
        public TextView dCd;
        public TextView dCe;
        public TextView dCf;
        public ImageView dCg;
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("PlanTerminateAdapter.java", PlanTerminateAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 68);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public PlanTerminateAdapter(PlanTerminateFragment planTerminateFragment, List<com.ximalaya.ting.android.host.data.model.f.a> list) {
        this.isSwitchOn = true;
        this.aYD = planTerminateFragment.eY();
        this.dCc = planTerminateFragment;
        this.layoutInflater = LayoutInflater.from(planTerminateFragment.eY());
        this.list = list;
        this.isSwitchOn = list.get(0).isSwitchOn();
        this.dCb = list;
        this.cQp = m.fr(this.aYD);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.dCb.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: oh, reason: merged with bridge method [inline-methods] */
    public com.ximalaya.ting.android.host.data.model.f.a getItem(int i) {
        return this.dCb.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        a aVar;
        if (view == null) {
            aVar = new a();
            LayoutInflater layoutInflater = this.layoutInflater;
            int i2 = com.ximalaya.ting.android.a.a.h.main_item_terminate_list;
            view2 = (View) c.Hm().a(new com.ximalaya.ting.lite.main.setting.adapter.a(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            view2.setLayoutParams(new AbsListView.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(this.aYD, 50.0f)));
            aVar.dCd = (TextView) view2.findViewById(com.ximalaya.ting.android.a.a.f.main_terminate_title);
            aVar.dCf = (TextView) view2.findViewById(com.ximalaya.ting.android.a.a.f.main_terminate_txt);
            aVar.dCe = (TextView) view2.findViewById(com.ximalaya.ting.android.a.a.f.main_terminate_timer);
            aVar.dCg = (ImageView) view2.findViewById(com.ximalaya.ting.android.a.a.f.main_select_flag);
            view2.setTag(aVar);
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        com.ximalaya.ting.android.host.data.model.f.a item = getItem(i);
        aVar.dCd.setText(item.getName());
        this.isSwitchOn = this.cQp.getBoolean("isOnForPlan", true);
        if (i == 0) {
            aVar.dCf.setVisibility(8);
            aVar.dCe.setVisibility(8);
            if (!this.isSwitchOn) {
                aVar.dCg.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_radio_check);
                this.dCc.ayH();
                this.dCc.oi(-1);
            } else {
                aVar.dCg.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_radio_uncheck);
            }
        } else {
            aVar.dCe.setVisibility(8);
            aVar.dCf.setVisibility(8);
            if (this.list.get(i).isSelected()) {
                if ((item.indexSelected >= 1 || item.indexSelected == -2) && getItem(0).timeLeft > 0) {
                    aVar.dCf.setVisibility(0);
                    aVar.dCe.setVisibility(0);
                    aVar.dCe.setText(k.n(getItem(0).timeLeft));
                    aVar.dCg.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_radio_check);
                } else {
                    aVar.dCf.setVisibility(8);
                    aVar.dCe.setVisibility(8);
                    aVar.dCg.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_radio_check);
                }
            } else {
                aVar.dCg.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_radio_uncheck);
            }
        }
        return view2;
    }

    static final View a(PlanTerminateAdapter planTerminateAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }
}
