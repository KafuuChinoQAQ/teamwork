package com.ximalaya.ting.lite.main.radio;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.b.f;
import com.ximalaya.ting.android.host.data.model.live.RadioM;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RadioListAdapter extends HolderAdapter<Radio> {
    private boolean bFx;
    private Fragment bSB;
    private boolean cUV;
    private boolean dAX;
    private com.ximalaya.ting.android.opensdk.player.service.c dAY;
    private FragmentActivity dvB;

    public RadioListAdapter(Context context, List<Radio> list) {
        super(context, list);
        this.bFx = false;
        this.dAX = false;
        this.dAY = new f.a() { // from class: com.ximalaya.ting.lite.main.radio.RadioListAdapter.1
            @Override // com.ximalaya.ting.android.host.b.f.a
            public void QP() {
                RadioListAdapter.this.notifyDataSetChanged();
            }

            @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
            public boolean a(XmPlayerException xmPlayerException) {
                return super.a(xmPlayerException);
            }

            @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
            public void Km() {
                super.Km();
                RadioListAdapter.this.cUV = true;
                RadioListAdapter.this.notifyDataSetChanged();
            }

            @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
            public void Kn() {
                super.Kn();
                RadioListAdapter.this.cUV = false;
                RadioListAdapter.this.notifyDataSetChanged();
            }
        };
    }

    public void O(Fragment fragment) {
        this.bSB = fragment;
    }

    public void setType(int i) {
        oe(i);
    }

    private void oe(int i) {
        if (i == 1) {
            this.bFx = true;
        } else if (i == 2) {
            this.dAX = true;
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Radio radio, int i, HolderAdapter.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_play_icon) {
            FragmentActivity fragmentActivity = this.dvB;
            if (fragmentActivity != null) {
                d.a(fragmentActivity, radio, view);
                a(this.dvB, radio);
                return;
            }
            Fragment fragment = this.bSB;
            if (fragment != null) {
                d.a(fragment.eY(), radio, view);
                a(this.bSB.eY(), radio);
            }
        }
    }

    private void a(Activity activity, Radio radio) {
        if (activity == null || radio == null || !(radio instanceof TypeRadio)) {
            return;
        }
        TypeRadio typeRadio = (TypeRadio) radio;
        String str = "play";
        if (d.l(this.context, radio.getDataId())) {
            str = com.ximalaya.ting.android.opensdk.player.a.eS(activity).isPlaying() ? "play" : "pause";
        }
        String radioType = typeRadio.getRadioType();
        com.ximalaya.ting.android.host.xdcs.a.b bVarPutParam = new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("首页_广播").setSrcModule(radioType).setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(str).putParam("radioId", String.valueOf(radio.getDataId()));
        String strUk = "";
        if ("cityRadio".equals(radioType)) {
            try {
                strUk = i.UW().UI().Uk();
                bVarPutParam.putParam("cityName", TextUtils.isEmpty(strUk) ? "" : strUk);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        bVarPutParam.statIting("lite-event", "pageClick");
        com.ximalaya.ting.android.xmutil.d.d("radio_ubt", ",radioType: " + radioType + ", 点击广播条播放&暂停按钮, status: " + str + ", radioId: " + radio.getDataId() + ", cityName: " + strUk);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_live_fm_list;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Radio radio, int i) {
        a aVar2 = (a) aVar;
        if (this.bFx) {
            d(aVar2.dBa, i);
        } else {
            aVar2.dBa.setVisibility(8);
        }
        h.bZ(this.context).a(aVar2.dBb, TextUtils.isEmpty(radio.getCoverUrlLarge()) ? radio.getCoverUrlSmall() : radio.getCoverUrlLarge(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
        aVar2.dBc.setText(radio.getRadioName());
        if (TextUtils.isEmpty(radio.getProgramName()) || radio.getProgramName().contains("null")) {
            aVar2.dBd.setText("暂无节目单");
        } else {
            aVar2.dBd.setText("正在直播： " + radio.getProgramName());
        }
        if (radio.getRadioPlayCount() == 0) {
            aVar2.dBe.setVisibility(8);
        } else {
            aVar2.dBe.setText(x.jv(radio.getRadioPlayCount()) + "人");
            aVar2.dBe.setVisibility(0);
        }
        if (!this.dAX) {
            if (d.l(this.context, radio.getDataId())) {
                if (this.cUV) {
                    l(aVar2.dBf);
                } else {
                    com.ximalaya.ting.android.host.util.d.a.dl(aVar2.dBf);
                    aVar2.dBf.setImageResource(!com.ximalaya.ting.android.opensdk.player.a.eS(this.context).isPlaying() ? com.ximalaya.ting.android.a.a.e.main_fm_play : com.ximalaya.ting.android.a.a.e.main_fm_pause);
                }
            } else {
                com.ximalaya.ting.android.host.util.d.a.dl(aVar2.dBf);
                aVar2.dBf.setImageResource(com.ximalaya.ting.android.a.a.e.main_fm_play);
            }
            a((View) aVar2.dBf, radio, i, aVar);
            AutoTraceHelper.d(aVar2.dBf, radio);
        } else {
            ViewGroup.LayoutParams layoutParams = aVar2.dBf.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            aVar2.dBf.setLayoutParams(layoutParams);
            com.ximalaya.ting.android.host.util.d.a.dl(aVar2.dBf);
            aVar2.dBf.setImageResource(com.ximalaya.ting.android.a.a.e.main_btn_more_selector);
        }
        if (getListData() == null) {
            aVar2.dpz.setVisibility(0);
        } else {
            aVar2.dpz.setVisibility(i != getListData().size() + (-1) ? 0 : 8);
        }
        if ((radio instanceof RadioM) && ((RadioM) radio).isSearchModuleItemClicked()) {
            aVar2.dBc.setTextColor(Color.parseColor("#999999"));
        } else {
            aVar2.dBc.setTextColor(Color.parseColor("#111111"));
        }
    }

    private void d(TextView textView, int i) {
        textView.setVisibility(0);
        StringBuilder sb = new StringBuilder();
        int i2 = i + 1;
        sb.append(i2);
        sb.append("");
        textView.setText(sb.toString());
        if (i2 == 1) {
            textView.setTextColor(Color.parseColor("#F86442"));
            return;
        }
        if (i2 == 2) {
            textView.setTextColor(Color.parseColor("#f79100"));
        } else if (i2 == 3) {
            textView.setTextColor(Color.parseColor("#9ebc0c"));
        } else if (i2 > 3) {
            textView.setTextColor(Color.parseColor("#999999"));
        }
    }

    private void l(ImageView imageView) {
        imageView.setImageResource(com.ximalaya.ting.android.a.a.e.main_fm_icon_loading);
        com.ximalaya.ting.android.host.util.d.a.f(this.context, imageView);
    }

    public static class a extends HolderAdapter.a {
        public final TextView dBa;
        public final ImageView dBb;
        public final TextView dBc;
        public final TextView dBd;
        public final TextView dBe;
        public final ImageView dBf;
        public final View dpz;

        public a(View view) {
            this.dBa = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_rank);
            this.dBb = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_fm_img);
            this.dBc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_fm_name);
            this.dBd = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_program_name);
            this.dBe = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_play_count);
            this.dpz = view.findViewById(com.ximalaya.ting.android.a.a.f.main_list_divider);
            this.dBf = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_icon);
        }
    }
}
