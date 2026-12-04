package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.host.view.image.TouchableImageView;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShareDialogAdapter extends HolderAdapter<com.ximalaya.ting.android.shareservice.a> {
    private a cif;
    private boolean cig;
    private List<com.ximalaya.ting.android.shareservice.a> cih;
    private boolean cii;

    public interface a {
        void b(View view, com.ximalaya.ting.android.shareservice.a aVar, int i, List<com.ximalaya.ting.android.shareservice.a> list);
    }

    public ShareDialogAdapter(Context context, List<com.ximalaya.ting.android.shareservice.a> list, boolean z) {
        super(context, list);
        this.cig = z;
        this.cih = list;
    }

    public void a(a aVar) {
        this.cif = aVar;
    }

    public void Yf() {
        this.cif = null;
    }

    public void en(boolean z) {
        this.cii = z;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, com.ximalaya.ting.android.shareservice.a aVar, int i, HolderAdapter.a aVar2) {
        a aVar3 = this.cif;
        if (aVar3 != null) {
            aVar3.b(view, aVar, i, this.cih);
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.host.a.f.host_item_panel_share_grid;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new b(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.shareservice.a aVar2, int i) {
        b bVar = (b) aVar;
        bVar.cik.setImageResource(aVar2.getIconResId());
        if ((this.context instanceof Activity) && com.ximalaya.ting.android.host.util.a.c.N((Activity) this.context) && !r.cy(this.context)) {
            if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_QQ)) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.share_sv_main_share_qq_friend_land);
            } else if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_QZONE)) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.share_sv_main_share_qq_zone_land);
            } else if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_SINA_WB)) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.share_sv_main_share_weibo_land);
            } else if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_WX_CIRCLE)) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.share_sv_main_share_weixin_circle_land);
            } else if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_WX_FRIEND)) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.share_sv_main_share_weixin_land);
            } else if (aVar2.getEnName().equals("tingZone")) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.host_share_ting_land);
            } else if (aVar2.getEnName().equals("xmGroup")) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.host_share_group_land);
            } else if (aVar2.getEnName().equals("qrcode")) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.host_share_qr_land);
            } else if ("dingTalk".equals(aVar2.getEnName())) {
                bVar.cik.setImageResource(com.ximalaya.ting.android.host.a.d.host_share_dingtalk_land);
            }
        } else if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_WX_FRIEND) && this.cii) {
            String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("toc", "shareBoardWechat", "");
            if (!TextUtils.isEmpty(string)) {
                bVar.cil.setVisibility(0);
                com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(bVar.cil, string, -1);
            }
        } else if (aVar2.getEnName().equals(IShareDstType.SHARE_TYPE_WX_CIRCLE) && this.cii) {
            String string2 = com.ximalaya.ting.android.configurecenter.d.Hu().getString("toc", "shareBoardMoment", "");
            if (!TextUtils.isEmpty(string2)) {
                bVar.cil.setVisibility(0);
                com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(bVar.cil, string2, -1);
            }
        } else if (c.a.TYPE_QR.getEnName().equals(aVar2.getEnName()) && this.cii) {
            String string3 = com.ximalaya.ting.android.configurecenter.d.Hu().getString("toc", "shareBoardPoster", "");
            if (!TextUtils.isEmpty(string3)) {
                bVar.cil.setVisibility(0);
                com.ximalaya.ting.android.framework.c.h.bZ(this.context).a(bVar.cil, string3, -1);
            }
        }
        bVar.cij.setText(aVar2.getTitle());
        a((View) bVar.cik, aVar2, i, aVar);
        AutoTraceHelper.d(bVar.cik, aVar2);
    }

    class b extends HolderAdapter.a {
        final TextView cij;
        final TouchableImageView cik;
        ImageView cil;

        public b(View view) {
            this.cij = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.main_group_share_title);
            this.cik = (TouchableImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.main_group_share_img);
            this.cil = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_group_share_corner);
            if (ShareDialogAdapter.this.cig) {
                ViewGroup.LayoutParams layoutParams = this.cik.getLayoutParams();
                layoutParams.width = com.ximalaya.ting.android.framework.g.b.d(this.cik.getContext(), 44.0f);
                layoutParams.height = com.ximalaya.ting.android.framework.g.b.d(this.cik.getContext(), 44.0f);
                this.cik.setLayoutParams(layoutParams);
            }
        }
    }
}
