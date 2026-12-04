package com.ximalaya.ting.lite.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.lite.b.r;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SearchAnchorAdapter extends HolderAdapter<com.ximalaya.ting.android.host.model.d.a> {
    private BaseFragment2 ddl;

    public SearchAnchorAdapter(Context context, List<com.ximalaya.ting.android.host.model.d.a> list) {
        super(context, list);
    }

    public void f(BaseFragment2 baseFragment2) {
        this.ddl = baseFragment2;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, com.ximalaya.ting.android.host.model.d.a aVar, int i, HolderAdapter.a aVar2) {
        if (view.getId() == com.ximalaya.ting.android.c.a.c.search_tv_circle) {
            this.ddl.F(NativeHybridFragment.f(aVar.getCommunityUrl(), false));
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.c.a.d.search_anchor_item;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.d.a aVar2, int i) {
        String logo;
        a aVar3 = (a) aVar;
        if (aVar2.isRecommend() && aVar2.isShowRecommendTag()) {
            aVar3.ddn.setText(l.d(aVar3.ddn.getContext(), TextUtils.isEmpty(aVar2.getNickName()) ? "" : aVar2.getNickName(), com.ximalaya.ting.android.c.a.b.search_tag_recommend));
        } else {
            aVar3.ddn.setText(TextUtils.isEmpty(aVar2.getNickName()) ? "" : aVar2.getNickName());
        }
        aVar3.ddp.setText(x.jv(aVar2.getTracksCounts()));
        aVar3.ddq.setText(x.aw(aVar2.getFollowersCounts()));
        com.ximalaya.ting.android.host.util.e.b.a(aVar3.ddo, aVar2.getUid(), aVar2.isVerified(), aVar2.getAnchorGrade(), aVar2.getVerifyType(), this.ddl);
        if (aVar2.isSearchModuleItemClicked()) {
            aVar3.ddn.setTextColor(Color.parseColor("#999999"));
        } else {
            aVar3.ddn.setTextColor(Color.parseColor("#111111"));
        }
        if (!TextUtils.isEmpty(aVar2.getVerifyTitle())) {
            aVar3.ddr.setText(aVar2.getVerifyTitle());
            r.a(0, aVar3.ddr);
        } else if (!TextUtils.isEmpty(aVar2.getPersonDescribe())) {
            aVar3.ddr.setText(aVar2.getPersonDescribe());
            r.a(0, aVar3.ddr);
        } else {
            r.a(4, aVar3.ddr);
        }
        if (aVar2.getLiveStatus() == 9) {
            r.a(0, aVar3.ddt);
            aVar3.ddt.setImageDrawable(new com.ximalaya.ting.android.host.util.e.b.C0259b(this.context).bR(20, 15).bS(com.ximalaya.ting.android.c.a.C0185a.search_orange_ff6d4b, 2).i("直播中", 10, com.ximalaya.ting.android.c.a.C0185a.search_white).afZ());
        } else if (aVar2.getLiveStatus() == 5) {
            r.a(0, aVar3.ddt);
            aVar3.ddt.setImageDrawable(new com.ximalaya.ting.android.host.util.e.b.C0259b(this.context).bR(20, 15).bS(com.ximalaya.ting.android.c.a.C0185a.search_blue_5ba6ff, 2).i("即将直播", 10, com.ximalaya.ting.android.c.a.C0185a.search_white).afZ());
        } else {
            r.a(4, aVar3.ddt);
        }
        if (TextUtils.isEmpty(aVar2.getLogo())) {
            if (TextUtils.isEmpty(aVar2.getMiddleLogo())) {
                logo = TextUtils.isEmpty(aVar2.getLargeLogo()) ? "" : aVar2.getLargeLogo();
            } else {
                logo = aVar2.getMiddleLogo();
            }
        } else {
            logo = aVar2.getLogo();
        }
        h.bZ(this.context).a(aVar3.ddm, logo, com.ximalaya.ting.android.c.a.b.host_default_avatar_88);
        if (aVar2.isVip()) {
            r.a(0, aVar3.dds);
        } else {
            r.a(8, aVar3.dds);
        }
        r.a(i + 1 != getCount() ? 0 : 4, aVar3.ddu);
        if (aVar2.getCommunityType() != -1) {
            r.a(0, aVar3.ddv, aVar3.ddw);
            c(aVar3.ddw, aVar2.getCommunityType());
            r.a(8, aVar3.ddy, aVar3.ddx);
            a(aVar3.ddw, aVar2, i, (HolderAdapter.a) aVar3);
            return;
        }
        r.a(8, aVar3.ddv);
    }

    private void c(TextView textView, int i) {
        if (i == 2) {
            textView.setText("私享圈");
            int iD = com.ximalaya.ting.android.framework.g.b.d(this.context, 4.0f);
            textView.setPadding(iD, 0, iD, 0);
            textView.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.c.a.b.search_circle_pay, 0, 0, 0);
            return;
        }
        textView.setText("圈子");
        int iD2 = com.ximalaya.ting.android.framework.g.b.d(this.context, 7.0f);
        textView.setPadding(iD2, 0, iD2, 0);
        textView.setCompoundDrawablesWithIntrinsicBounds(com.ximalaya.ting.android.c.a.b.search_circle_free, 0, 0, 0);
    }

    public static class a extends HolderAdapter.a {
        final ImageView ddm;
        final TextView ddn;
        final ImageView ddo;
        final TextView ddp;
        final TextView ddq;
        final TextView ddr;
        final ImageView dds;
        final ImageView ddt;
        final View ddu;
        final LinearLayout ddv;
        final TextView ddw;
        final TextView ddx;
        final ImageView ddy;

        public a(View view) {
            this.ddm = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_station_image);
            this.ddn = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_station_name);
            this.ddo = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_anchor_grade);
            this.ddp = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_sounds_num);
            this.ddq = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_fans_num);
            this.ddr = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_personDescribe);
            this.dds = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_vip_tag);
            this.ddt = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_live_status);
            this.ddu = view.findViewById(com.ximalaya.ting.android.c.a.c.search_anchor_item_divider);
            this.ddv = (LinearLayout) view.findViewById(com.ximalaya.ting.android.c.a.c.search_live_state_layout);
            this.ddw = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_circle);
            this.ddy = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_live_playing);
            this.ddx = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_tv_live_playing);
        }
    }
}
