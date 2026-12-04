package com.ximalaya.ting.lite.main.base;

import android.support.v4.app.Fragment;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.a.c;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.album.n;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMainAlbumAdapter extends HolderAdapter<Album> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseMainAlbumAdapter.java", BaseMainAlbumAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 88);
    }

    public abstract HolderAdapter.a Q(View view, int i);

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, Album album, int i, HolderAdapter.a aVar) {
    }

    protected int avc() {
        return 1;
    }

    public abstract int nB(int i);

    protected int o(int i, Object obj) {
        return 1;
    }

    public BaseMainAlbumAdapter(MainActivity mainActivity, List<Album> list) {
        super(mainActivity, list);
    }

    public void F(Fragment fragment) {
        if (this.context instanceof MainActivity) {
            ((MainActivity) this.context).F(fragment);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, Album album, int i) {
        if (album == null) {
            return;
        }
        b bVar = (b) aVar;
        Spanned spannedG = g(album);
        if (!TextUtils.isEmpty(spannedG)) {
            bVar.bzv.setText(spannedG);
        } else {
            bVar.bzv.setText(album.getAlbumTitle());
        }
        h.bZ(this.context).a(bVar.bFs, album.getValidCover(), com.ximalaya.ting.android.host.a.d.host_default_album_145);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        HolderAdapter.a aVarQ;
        int iNB;
        Album album = (Album) getItem(i);
        boolean z = (album instanceof AlbumM) && ((AlbumM) album).isAd();
        if (view == null) {
            if (z) {
                iNB = avV();
            } else {
                iNB = nB(i);
            }
            LayoutInflater layoutInflater = this.layoutInflater;
            view = (View) c.Hm().a(new com.ximalaya.ting.lite.main.base.a(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iNB), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iNB), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            if (z) {
                aVarQ = R(view, i);
            } else {
                aVarQ = Q(view, i);
            }
            view.setTag(aVarQ);
        } else {
            aVarQ = (HolderAdapter.a) view.getTag();
        }
        if (i < getCount()) {
            if (z) {
                a((a) aVarQ, (AlbumM) album, i);
            } else {
                a(aVarQ, album, i);
            }
        } else if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException(getClass().getName() + " error:getView listData:" + this.listData + "position:" + i);
        }
        return view;
    }

    static final View a(BaseMainAlbumAdapter baseMainAlbumAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public final int IC() {
        throw new UnsupportedOperationException("请使用getCovertViewIdByPosition(int)");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return avc() + 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        Object item = getItem(i);
        if ((item instanceof AlbumM) && ((AlbumM) item).isAd()) {
            return 0;
        }
        int iO = o(i, item);
        if (iO == 0 && com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException("getOtherViewType 返回值必须从1 开始");
        }
        return iO;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public final HolderAdapter.a buildHolder(View view) {
        throw new UnsupportedOperationException("请使用buildHolderByPosition(View, int)");
    }

    protected String d(Album album) {
        if (album == null) {
            return "";
        }
        String albumIntro = album.getAlbumIntro();
        if (!(album instanceof AlbumM)) {
            return albumIntro;
        }
        AlbumM albumM = (AlbumM) album;
        if (TextUtils.isEmpty(albumIntro)) {
            albumIntro = albumM.getSubTitle();
        }
        if (TextUtils.isEmpty(albumIntro)) {
            return (albumM.getTracks() == null || albumM.getTracks().get(0) == null) ? "" : albumM.getTracks().get(0).getTrackTitle();
        }
        return albumIntro;
    }

    public static class b extends HolderAdapter.a {
        public View bFq;
        public View bFr;
        public ImageView bFs;
        public TextView bzv;
        public TextView dkC;
        public TextView dkD;
        public ImageView dkE;

        public b(View view) {
            this.bFq = view;
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.dkC = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_tag_iv_1);
            this.dkD = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_tag_iv_2);
            this.dkE = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_activity_123_2018);
        }
    }

    protected Spanned g(Album album) {
        if (album == null || !(album instanceof AlbumM)) {
            return null;
        }
        AlbumM albumM = (AlbumM) album;
        StringBuilder sb = new StringBuilder();
        if (albumM.getSerialState() == 2 || albumM.isCompleted() || (albumM.getAttentionModel() != null && albumM.getAttentionModel().getSerialState() == 2)) {
            sb.append("<img src=\"");
            sb.append(com.ximalaya.ting.android.a.a.e.main_tag_complete_top_new);
            sb.append("\">  ");
        }
        if (TextUtils.isEmpty(sb)) {
            return null;
        }
        sb.append(albumM.getAlbumTitle());
        return Html.fromHtml(sb.toString(), l.et(this.context), null);
    }

    public int avV() {
        return com.ximalaya.ting.android.a.a.h.main_album_ad_layout;
    }

    private void a(a aVar, AlbumM albumM, int i) {
        aVar.bFu.setMaxLines(2);
        if (albumM.getGdtAd() != null) {
            n gdtAd = albumM.getGdtAd();
            h.bZ(this.context).a(aVar.bFs, Advertis.checkAdSourceIsThirdPath(gdtAd.getIconUrl()), com.ximalaya.ting.android.a.a.e.host_default_album_145);
            aVar.bzv.setText(gdtAd.getTitle() == null ? "" : gdtAd.getTitle());
            aVar.bFu.setText(gdtAd.getDesc() == null ? "" : gdtAd.getDesc());
            gdtAd.onExposured(aVar.bFq);
            com.ximalaya.ting.android.host.manager.c.c.a(this.context, aVar.dkC, aVar.dkD, albumM.getAd(), gdtAd, "cate_list");
            return;
        }
        Advertis ad = albumM.getAd();
        h.bZ(this.context).a(aVar.bFs, ad.getImageUrl(), com.ximalaya.ting.android.a.a.e.host_default_album_145);
        aVar.bzv.setText(ad.getName() == null ? "" : ad.getName());
        aVar.bFu.setText(ad.getDescription() == null ? "" : ad.getDescription());
        com.ximalaya.ting.android.host.manager.c.c.a(this.context, aVar.dkC, aVar.dkD, ad);
    }

    private a R(View view, int i) {
        return new a(view);
    }

    public static class a extends HolderAdapter.a {
        public View bFq;
        public View bFr;
        public ImageView bFs;
        public TextView bFu;
        public TextView bzv;
        public TextView dkC;
        public TextView dkD;

        public a(View view) {
            this.bFq = view;
            this.bFs = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_cover);
            this.bFr = view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_border);
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_title);
            this.bFu = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subtitle);
            this.dkC = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_tag_iv_1);
            this.dkD = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ad_tag_iv_2);
        }
    }
}
