package com.ximalaya.ting.lite.main.subscribe;

import android.content.Context;
import android.support.v7.widget.CardView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WoTingSubscribeGridAdapter extends HolderAdapter<a> {
    private int dCU;
    private int dCV;

    public WoTingSubscribeGridAdapter(Context context) {
        super(context, new ArrayList());
        this.dCV = (com.ximalaya.ting.android.framework.g.b.cm(context) - com.ximalaya.ting.android.framework.g.b.d(context, 42.0f)) / 3;
        this.dCU = this.dCV - com.ximalaya.ting.android.framework.g.b.d(context, 16.0f);
    }

    public static List<a> j(List<? extends Album> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            a aVar = null;
            for (int i = 0; i < list.size(); i++) {
                int i2 = i % 3;
                if (i2 == 0) {
                    aVar = new a();
                    aVar.dCW = list.get(i);
                    if (i == list.size() - 1) {
                        arrayList.add(aVar);
                    }
                } else if (i2 == 1) {
                    aVar.dCX = list.get(i);
                    if (i == list.size() - 1) {
                        arrayList.add(aVar);
                    }
                } else {
                    aVar.dCY = list.get(i);
                    arrayList.add(aVar);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(new a());
            } else if (((a) arrayList.get(arrayList.size() - 1)).aAN() && !z) {
                arrayList.add(new a());
            }
        } else if (!z) {
            arrayList.add(new a());
        }
        return arrayList;
    }

    public static List<Album> aW(List<a> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = null;
        if (!list.isEmpty()) {
            arrayList = new ArrayList();
            for (a aVar : list) {
                if (aVar != null) {
                    if (aVar.dCW != null) {
                        arrayList.add(aVar.dCW);
                    }
                    if (aVar.dCX != null) {
                        arrayList.add(aVar.dCX);
                    }
                    if (aVar.dCY != null) {
                        arrayList.add(aVar.dCY);
                    }
                }
            }
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, a aVar, int i, HolderAdapter.a aVar2) {
        Album album;
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_item_grid_ll1) {
            album = aVar.dCW;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_item_grid_ll2) {
            album = aVar.dCX;
        } else {
            album = id == com.ximalaya.ting.android.a.a.f.main_item_grid_ll3 ? aVar.dCY : null;
        }
        i(album);
    }

    private void i(Album album) {
        int i;
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            com.ximalaya.ting.android.host.data.model.d.b attentionModel = albumM.getAttentionModel();
            if (attentionModel != null) {
                int unreadNum = attentionModel.getUnreadNum();
                attentionModel.setUnreadNum(0);
                notifyDataSetChanged();
                i = unreadNum;
            } else {
                i = 0;
            }
            com.ximalaya.ting.android.host.manager.z.a.a(albumM, 9, 6, albumM.getRecommentSrc(), albumM.getRecTrack(), i, MainApplication.getMainActivity());
            return;
        }
        com.ximalaya.ting.android.host.manager.z.a.a(album.getId(), 9, 6, (String) null, (String) null, -1, MainApplication.getMainActivity());
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_woting_subscribe_grid;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new b(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, a aVar2, int i) {
        b bVar = (b) aVar;
        bVar.dDr.setVisibility(8);
        if (aVar2.dCW != null) {
            bVar.dDd.setVisibility(0);
            a(i, aVar2.dCW, bVar.dCZ, bVar.dDa, bVar.dDb, bVar.dDc, bVar.dDd);
            a((View) bVar.dDd, aVar2, i, aVar);
            AutoTraceHelper.a((View) bVar.dDd, "default", new AutoTraceHelper.DataWrap((i * 3) + 1, aVar2.dCW));
        } else {
            bVar.dDd.setVisibility(8);
        }
        if (aVar2.dCX != null) {
            bVar.dDl.setVisibility(0);
            a(i, aVar2.dCX, bVar.dDh, bVar.dDi, bVar.dDj, bVar.dDk, bVar.dDl);
            a((View) bVar.dDl, aVar2, i, aVar);
            AutoTraceHelper.a((View) bVar.dDl, "default", new AutoTraceHelper.DataWrap((i * 3) + 2, aVar2.dCX));
        } else {
            bVar.dDl.setVisibility(8);
        }
        if (aVar2.dCY != null) {
            bVar.dDq.setVisibility(0);
            a(i, aVar2.dCY, bVar.dDm, bVar.dDn, bVar.dDo, bVar.dDp, bVar.dDq);
            a((View) bVar.dDq, aVar2, i, aVar);
            AutoTraceHelper.a((View) bVar.dDq, "default", new AutoTraceHelper.DataWrap((i * 3) + 3, aVar2.dCY));
            return;
        }
        bVar.dDq.setVisibility(8);
    }

    private void a(int i, Album album, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, LinearLayout linearLayout) {
        AlbumM albumM = album instanceof AlbumM ? (AlbumM) album : null;
        h.bZ(this.context).a(imageView, album.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
        if (albumM == null) {
            imageView2.setVisibility(4);
            textView2.setText(album.getAlbumTitle());
        } else {
            com.ximalaya.ting.android.host.data.model.d.b attentionModel = albumM.getAttentionModel();
            com.ximalaya.ting.android.host.util.e.b.setBackgroundDrawable(linearLayout, com.ximalaya.ting.android.host.util.e.b.k(this.context, com.ximalaya.ting.android.a.a.e.host_bg_list_selector));
            if (com.ximalaya.ting.android.host.util.a.e(albumM) != -1) {
                imageView2.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(4);
            }
            textView2.setText(albumM.getAlbumTitle());
            textView.setVisibility(8);
            if (attentionModel != null && attentionModel.getUnreadNum() > 0) {
                textView.setVisibility(0);
                textView.setText(x.jv(attentionModel.getUnreadNum()) + "更新");
            }
            if (albumM.getStatus() == 2) {
                textView.setVisibility(0);
                textView.setText("已下架");
            }
            AutoTraceHelper.a((View) linearLayout, "default", new AutoTraceHelper.DataWrap(i, albumM));
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.width = this.dCV;
        linearLayout.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        int i2 = this.dCU;
        layoutParams2.height = i2;
        layoutParams2.width = i2;
        imageView.setLayoutParams(layoutParams2);
    }

    public Album aAM() {
        if (l.c(this.listData)) {
            return null;
        }
        a aVar = (a) this.listData.get(this.listData.size() - 1);
        if (aVar == null) {
            return null;
        }
        if (aVar.dCY != null) {
            return aVar.dCY;
        }
        if (aVar.dCX != null) {
            return aVar.dCX;
        }
        if (aVar.dCW != null) {
            return aVar.dCW;
        }
        return null;
    }

    public static class a {
        public Album dCW;
        public Album dCX;
        public Album dCY;

        public boolean aAN() {
            return (this.dCW == null || this.dCX == null || this.dCY == null) ? false : true;
        }
    }

    class b extends HolderAdapter.a {
        RoundImageView dCZ;
        ImageView dDa;
        TextView dDb;
        TextView dDc;
        LinearLayout dDd;
        CardView dDe;
        CardView dDf;
        CardView dDg;
        RoundImageView dDh;
        ImageView dDi;
        TextView dDj;
        TextView dDk;
        LinearLayout dDl;
        RoundImageView dDm;
        ImageView dDn;
        TextView dDo;
        TextView dDp;
        LinearLayout dDq;
        View dDr;

        public b(View view) {
            this.dCZ = (RoundImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover_riv1);
            this.dDa = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_pay_cover_tag_iv1);
            this.dDb = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ask_update_tv1);
            this.dDc = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_subscribe_album_title_tv1);
            this.dDd = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_item_grid_ll1);
            this.dDe = (CardView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover_cv1);
            this.dDh = (RoundImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover_riv2);
            this.dDi = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_pay_cover_tag_iv2);
            this.dDj = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ask_update_tv2);
            this.dDk = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_subscribe_album_title_tv2);
            this.dDl = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_item_grid_ll2);
            this.dDf = (CardView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover_cv2);
            this.dDm = (RoundImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover_riv3);
            this.dDn = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_pay_cover_tag_iv3);
            this.dDo = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ask_update_tv3);
            this.dDp = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_subscribe_album_title_tv3);
            this.dDq = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_item_grid_ll3);
            this.dDg = (CardView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover_cv3);
            this.dDr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_subscribe_more);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.dDr.getLayoutParams();
            int i = WoTingSubscribeGridAdapter.this.dCU;
            layoutParams.height = i;
            layoutParams.width = i;
            this.dDr.setLayoutParams(layoutParams);
        }
    }
}
