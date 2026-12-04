package com.ximalaya.ting.lite.main.play.view;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.album.v;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.view.image.TouchableImageView;
import com.ximalaya.ting.android.host.view.list.NotifyingScrollView;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.play.adapter.AbsWoTingAdapter;
import com.ximalaya.ting.lite.main.play.fragment.PlayFragment;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private LinearLayout dAa;
    private ViewGroup dAb;
    private View dAc;
    private TextView dAd;
    private C0323a dAe;
    private List<v> dAh;
    private String dAi;
    private int ddM;
    private final PlayFragment dzZ;
    private boolean hasInit;
    private List<Album> list;
    private boolean dAf = true;
    private boolean dAg = true;
    private long dAj = 0;

    public void IJ() {
    }

    public a(PlayFragment playFragment) {
        this.dzZ = playFragment;
    }

    public void setList(List<Album> list) {
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试——推荐专辑模块请求渲染");
        this.list = list;
        if (!azJ()) {
            this.dAf = true;
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试——推荐专辑模块等待通知渲染");
            return;
        }
        this.dAf = false;
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试——推荐专辑模块执行渲染");
        if (list == null || list.size() <= 0) {
            azH();
            return;
        }
        azI();
        for (int i = 0; i < list.size(); i++) {
            Album album = list.get(i);
            if (album instanceof AlbumM) {
                ((AlbumM) album).setIndexOfList(i);
            }
        }
        if (this.dAe == null) {
            this.dAe = new C0323a(this.dAa);
        }
        this.dAe.setAlbumList(list);
    }

    public void a(com.ximalaya.ting.lite.main.play.a.a aVar) {
        if (this.hasInit) {
            return;
        }
        ((ViewStub) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_view_stub_recommend)).inflate();
        this.hasInit = true;
        this.dAa = (LinearLayout) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_related_albums);
        this.dAb = (ViewGroup) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_playpage_recommend);
        this.dAc = aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_more_recommend_album);
        this.dAd = (TextView) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_tag_related_album);
        if (aVar instanceof View.OnClickListener) {
            this.dAc.setOnClickListener((View.OnClickListener) aVar);
            AutoTraceHelper.d(this.dAc, "");
        }
    }

    public void azH() {
        if (this.dzZ.IX() && this.hasInit) {
            this.dAb.setVisibility(8);
        }
    }

    public void azI() {
        if (azJ()) {
            this.dAb.setVisibility(0);
        }
    }

    public boolean azJ() {
        return this.dzZ.IX() && this.dAg && this.hasInit;
    }

    public void aze() {
        if (this.dAf) {
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试通知渲染专辑模块");
            setList(this.list);
            a(this.dAh, this.ddM, this.dAi);
        }
    }

    public void a(List<v> list, int i, String str) {
        this.dAh = list;
        this.ddM = i;
        this.dAi = str;
        if (!azJ()) {
            this.dAf = true;
        } else {
            this.dAf = false;
        }
    }

    public void setTitle(String str) {
        if (this.hasInit) {
            if (TextUtils.isEmpty(str)) {
                this.dAd.setText("相似节目");
            } else {
                this.dAd.setText(str);
            }
        }
    }

    public void b(NotifyingScrollView notifyingScrollView, int i) {
        if (i == 0) {
            azK();
        }
    }

    private void azK() {
        List<Album> list;
        int size;
        ViewGroup viewGroupAzM;
        int childCount;
        if (!azJ() || (list = this.list) == null || (size = list.size()) == 0 || (viewGroupAzM = this.dAe.azM()) == null || (childCount = viewGroupAzM.getChildCount()) == 0) {
            return;
        }
        if (childCount >= 2 && size > 3 && ev(viewGroupAzM.getChildAt(1))) {
            od(6);
        } else {
            if (childCount < 1 || !ev(viewGroupAzM.getChildAt(0))) {
                return;
            }
            od(3);
        }
    }

    private void od(int i) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.dAj <= 2000) {
            return;
        }
        this.dAj = jCurrentTimeMillis;
        List<Album> list = this.list;
        if (list == null || list.size() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i3 = 0; i3 < this.list.size() && i3 <= (i2 = i - 1); i3++) {
            Album album = this.list.get(i3);
            if (album != null && (album instanceof AlbumM)) {
                AlbumM albumM = (AlbumM) album;
                sb.append(albumM.getId());
                sb2.append(albumM.getRecommendTrace());
                sb3.append(albumM.getRecommentSrc());
                if (i3 != i2) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        PlayFragment playFragment = this.dzZ;
        long jAzu = playFragment != null ? playFragment.azu() : 0L;
        new com.ximalaya.ting.android.xmtrace.g.j().nl(10083).mO("slipPage").bj("currModule", com.ximalaya.ting.lite.main.model.album.g.PERSONAL_REC_TYPE_RECOMMEND).bj("currPage", "playPage").bj("currPageId", "" + jAzu).bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, sb.toString()).bj("rec_track", sb2.toString()).bj("rec_src", sb3.toString()).ath();
    }

    private boolean ev(View view) {
        int height;
        if (view == null || (height = view.getHeight()) == 0) {
            return false;
        }
        Rect rect = new Rect();
        return view.getGlobalVisibleRect(rect) && rect.bottom - rect.top >= ((int) (((float) height) * 0.6f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.view.a$a, reason: collision with other inner class name */
    class C0323a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private List<Album> albumList;
        private final int dAk = 2;
        private final int dAl = 3;
        private ViewGroup dAm;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RecommendAlbumView.java", C0323a.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS);
        }

        public C0323a(ViewGroup viewGroup) {
            this.dAm = viewGroup;
        }

        public void setAlbumList(List<Album> list) {
            if (list.size() < 3) {
                a.this.azH();
            }
            this.albumList = list;
            azN();
        }

        private int azL() {
            if (l.c(this.albumList)) {
                return 0;
            }
            return Math.min(2, this.albumList.size() / 3);
        }

        public ViewGroup azM() {
            return this.dAm;
        }

        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v4 */
        private void azN() {
            int i;
            CharSequence albumTitle;
            if (a.this.dzZ == null || this.dAm == null || !a.this.dzZ.IX()) {
                return;
            }
            if (this.dAm.getChildCount() != 0) {
                this.dAm.removeAllViews();
            }
            int iAzL = azL();
            if (iAzL == 0) {
                return;
            }
            Context contextEY = a.this.dzZ.eY();
            if (contextEY == null) {
                contextEY = a.this.dzZ.getContext();
            }
            if (contextEY == null) {
                return;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextEY);
            boolean z = false;
            int i2 = 0;
            while (i2 < iAzL) {
                LinearLayout linearLayout = new LinearLayout(contextEY);
                linearLayout.setOrientation(z ? 1 : 0);
                linearLayout.setPadding(com.ximalaya.ting.android.framework.g.b.d(contextEY, 4.0f), z ? 1 : 0, com.ximalaya.ting.android.framework.g.b.d(contextEY, 4.0f), z ? 1 : 0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(contextEY, 14.0f);
                int i3 = i2 * 3;
                ?? r4 = z;
                while (true) {
                    i = i2 + 1;
                    if (i3 < i * 3) {
                        if (i3 < this.albumList.size()) {
                            Album album = this.albumList.get(i3);
                            int i4 = com.ximalaya.ting.android.a.a.h.main_play_fra_recommend_item;
                            org.a.a.a.InterfaceC0333a interfaceC0333a = ajc$tjp_0;
                            Object[] objArr = new Object[3];
                            objArr[r4] = org.a.b.a.b.pc(i4);
                            objArr[1] = linearLayout;
                            objArr[2] = org.a.b.a.b.gJ(r4);
                            org.a.a.a aVarA = org.a.b.b.b.a(interfaceC0333a, (Object) this, (Object) layoutInflaterFrom, objArr);
                            com.ximalaya.a.c cVarHm = com.ximalaya.a.c.Hm();
                            Object[] objArr2 = new Object[6];
                            objArr2[r4] = this;
                            objArr2[1] = layoutInflaterFrom;
                            objArr2[2] = org.a.b.a.b.pc(i4);
                            objArr2[3] = linearLayout;
                            objArr2[4] = org.a.b.a.b.gJ(r4);
                            objArr2[5] = aVarA;
                            View view = (View) cVarHm.a(new c(objArr2).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                            view.setTag(com.ximalaya.ting.android.a.a.f.main_anchor_ad_view, album);
                            TouchableImageView touchableImageView = (TouchableImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_cover);
                            TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_play_count);
                            TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_album_title);
                            ImageView imageView = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
                            h.bZ(contextEY).a(touchableImageView, album.getValidCover(), com.ximalaya.ting.android.a.a.e.host_default_album_73);
                            textView.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(contextEY, com.ximalaya.ting.android.a.a.e.main_play_count), null, null, null);
                            if (album instanceof AlbumM) {
                                AlbumM albumM = (AlbumM) album;
                                albumTitle = AbsWoTingAdapter.a(contextEY, albumM, null);
                                textView.setText(x.aw(albumM.getPlayCountByAdInfo()));
                                imageView.setVisibility(albumM.isVipAlbum() ? 0 : 4);
                            } else {
                                albumTitle = album.getAlbumTitle();
                                textView.setText(x.aw(album.getPlayCount()));
                                imageView.setVisibility(4);
                            }
                            textView2.setText(albumTitle);
                            touchableImageView.setOnClickListener(new AnonymousClass1(album));
                            AutoTraceHelper.a(touchableImageView, "播放页", album);
                            linearLayout.addView(view);
                        }
                        i3++;
                        iAzL = iAzL;
                        r4 = 0;
                    }
                }
                this.dAm.addView(linearLayout, layoutParams);
                i2 = i;
                iAzL = iAzL;
                z = false;
            }
        }

        static final View a(C0323a c0323a, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
            return layoutInflater.inflate(i, viewGroup, z);
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.play.view.a$a$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ Album cjL;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("RecommendAlbumView.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.view.RecommendAlbumView$RecommendRowAlbumAdapter$1", "android.view.View", "v", "", "void"), 430);
            }

            AnonymousClass1(Album album) {
                this.cjL = album;
            }

            static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                Album album = anonymousClass1.cjL;
                if (album == null) {
                    return;
                }
                com.ximalaya.ting.android.host.manager.z.a.a(album.getId(), 16, 22, anonymousClass1.cjL.getRecommentSrc(), anonymousClass1.cjL.getRecommendTrace(), -1, a.this.dzZ.eY());
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }
    }
}
