package com.ximalaya.ting.lite.main.album.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.layout.FlowLayout;
import com.ximalaya.ting.android.host.view.other.RichWebView;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.base.BaseImageViewerFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumFragmentNewDetail extends BaseImageViewerFragment implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private int SM;
    private boolean bHZ;
    private long ddL;
    private AlbumM dhX;
    private boolean diK;
    private View diL;
    private RichWebView diM;
    private TextView diN;
    private View diO;
    private FlowLayout diP;
    private View diQ;
    private View diR;
    private int mPlaySource;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNewDetail.java", AlbumFragmentNewDetail.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewDetail", "android.view.View", "v", "", "void"), 269);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "albumNewDetail";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    public AlbumFragmentNewDetail() {
        super(false, 1, null);
        this.diK = true;
        this.bHZ = true;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        avj();
        avA();
        avz();
        gf("本节目没有简介哦");
    }

    private void avz() {
        this.diO = findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_tags);
        this.diP = (FlowLayout) this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_tag_container);
    }

    private void avA() {
        this.diL = findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_intro);
        this.diQ = findViewById(com.ximalaya.ting.android.a.a.f.main_view_blur);
        RelativeLayout relativeLayout = (RelativeLayout) this.diL.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_intro);
        try {
            RichWebView richWebView = new RichWebView(this.mActivity);
            relativeLayout.addView(richWebView, new ViewGroup.LayoutParams(-1, -2));
            richWebView.aio();
            richWebView.setOnImageClickListener(this);
            this.diM = richWebView;
            this.diM.setURLClickListener(new RichWebView.f() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewDetail.1
                @Override // com.ximalaya.ting.android.host.view.other.RichWebView.f
                public boolean kh(String str) {
                    com.ximalaya.ting.android.host.util.a.l.a(AlbumFragmentNewDetail.this, str);
                    return true;
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.diN = (TextView) this.diL.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_intro_arrow);
        this.diN.setOnClickListener(this);
        AutoTraceHelper.d(this.diN, this.dhX);
    }

    private void i(AlbumM albumM) {
        List<com.ximalaya.ting.android.host.model.album.v> tagResults;
        if (albumM == null || (tagResults = albumM.getTagResults()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.ximalaya.ting.android.host.model.album.v vVar : tagResults) {
            int tagId = vVar.getTagId();
            List<com.ximalaya.ting.android.host.model.search.i> metadataList = vVar.getMetadataList();
            int metadataId = -1;
            if (!com.ximalaya.ting.android.host.util.a.l.c(metadataList)) {
                for (com.ximalaya.ting.android.host.model.search.i iVar : metadataList) {
                    if (iVar.getMetadataValueId() == tagId) {
                        metadataId = iVar.getMetadataId();
                        break;
                    }
                }
            }
            arrayList.add(new com.ximalaya.ting.android.host.model.album.m(vVar.getTagName(), metadataId, tagId));
        }
        this.diO.setVisibility(0);
        this.diP.removeAllViews();
        this.diP.setVisibility(0);
        if (!com.ximalaya.ting.android.host.util.a.l.c(tagResults)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                com.ximalaya.ting.android.host.model.album.m mVar = (com.ximalaya.ting.android.host.model.album.m) arrayList.get(i);
                TextView textView = new TextView(eY());
                textView.setTextSize(2, 13.0f);
                textView.setText(mVar.getTagName());
                textView.setGravity(17);
                textView.setPadding(com.ximalaya.ting.android.framework.g.b.d(getContext(), 12.0f), 0, com.ximalaya.ting.android.framework.g.b.d(getContext(), 12.0f), 0);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setMaxLines(1);
                textView.setCompoundDrawables(null, null, com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_tag_more_grey), null);
                textView.setCompoundDrawablePadding(com.ximalaya.ting.android.framework.g.b.d(getContext(), 2.0f));
                textView.setTextColor(Color.parseColor("#333333"));
                textView.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_round_bg_radius_stroke_dddddd_dp28);
                textView.setOnClickListener(new AnonymousClass2(mVar));
                FlowLayout.LayoutParams layoutParams = new FlowLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(5, 5, 6, 8);
                this.diP.addView(textView, layoutParams);
            }
            return;
        }
        this.diP.removeAllViews();
        this.diP.setVisibility(8);
        this.diO.setVisibility(8);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewDetail$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.host.model.album.m diT;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNewDetail.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewDetail$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1);
        }

        AnonymousClass2(com.ximalaya.ting.android.host.model.album.m mVar) {
            this.diT = mVar;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (AlbumFragmentNewDetail.this.dhX == null) {
                return;
            }
            HomeCategoryContentTabFragment homeCategoryContentTabFragment = new HomeCategoryContentTabFragment();
            homeCategoryContentTabFragment.setArguments(com.ximalaya.ting.lite.main.home.manager.a.B(AlbumFragmentNewDetail.this.dhX.getCategoryId(), anonymousClass2.diT.getTagId(), anonymousClass2.diT.getMetadataValueId()));
            AlbumFragmentNewDetail.this.F(homeCategoryContentTabFragment);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void avj() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ddL = arguments.getLong("album_id", -1L);
            this.SM = arguments.getInt("from", -1);
            this.mPlaySource = arguments.getInt("play_source", -1);
            Album album = (Album) arguments.getParcelable("album");
            if (album instanceof AlbumM) {
                this.dhX = (AlbumM) album;
                this.diK = "tracks".equals(this.dhX.getViewTab());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(AlbumM albumM) {
        if (albumM == null) {
            a(BaseFragment.a.NOCONTENT);
            return;
        }
        final String shortIntroRich = albumM.getShortIntroRich();
        String intro = albumM.getIntro();
        if (TextUtils.isEmpty(shortIntroRich) && com.ximalaya.ting.android.host.util.a.l.c(albumM.getTagResults())) {
            a(BaseFragment.a.NOCONTENT);
            return;
        }
        final RichWebView.e eVar = new RichWebView.e();
        eVar.cBK = 0;
        eVar.cBJ = 0;
        eVar.color = Ja().getString(com.ximalaya.ting.android.a.a.i.main_color_black);
        if (!TextUtils.isEmpty(shortIntroRich) && this.diM != null) {
            boolean z = !TextUtils.isEmpty(intro) && intro.getBytes().length > 600;
            this.diL.setVisibility(0);
            if (z) {
                this.diN.setVisibility(0);
                this.diQ.setVisibility(0);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.diM.getLayoutParams();
            if (z) {
                layoutParams.height = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 130.0f);
            }
            this.diM.setLayoutParams(layoutParams);
            this.diM.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewDetail.3
                @Override // java.lang.Runnable
                public void run() {
                    if (!AlbumFragmentNewDetail.this.IX() || AlbumFragmentNewDetail.this.diM == null) {
                        return;
                    }
                    com.ximalaya.ting.android.host.util.a.l.a(AlbumFragmentNewDetail.this.diM, AlbumFragmentNewDetail.this.mContext, shortIntroRich, eVar);
                    AlbumFragmentNewDetail.this.diM.onResume();
                }
            }, 300L);
        }
        i(albumM);
        a(BaseFragment.a.OK);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_album_detail;
    }

    static final void a(AlbumFragmentNewDetail albumFragmentNewDetail, View view, org.a.a.a aVar) {
        AlbumM albumM;
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view) && view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_album_intro_arrow && (albumM = albumFragmentNewDetail.dhX) != null) {
            albumFragmentNewDetail.a(AlbumIntroDetailFragment.n(albumM), view);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private static void a(AlbumFragmentNewDetail albumFragmentNewDetail) {
        AlbumM albumM;
        if (albumFragmentNewDetail == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(albumFragmentNewDetail);
        if (!albumFragmentNewDetail.diK && (albumM = albumFragmentNewDetail.dhX) != null) {
            albumFragmentNewDetail.m(albumM);
            return;
        }
        albumFragmentNewDetail.a(BaseFragment.a.LOADING);
        HashMap map = new HashMap();
        map.put("url_from", "detail");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumFragmentNewDetail.ddL + "");
        map.put("device", "android");
        map.put("ac", com.ximalaya.ting.android.host.util.c.c.eE(albumFragmentNewDetail.eY()).toUpperCase());
        map.put("supportWebp", String.valueOf(com.ximalaya.ting.android.host.util.a.c.ZI()));
        CommonRequestM.getAlbumInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNewDetail.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AlbumM albumM2) {
                AlbumFragmentNewDetail albumFragmentNewDetail2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (albumFragmentNewDetail2 = (AlbumFragmentNewDetail) weakReference2.get()) == null) {
                    return;
                }
                albumFragmentNewDetail2.bHZ = false;
                if (albumFragmentNewDetail2.IX()) {
                    if (albumM2 == null) {
                        albumFragmentNewDetail2.a(BaseFragment.a.NOCONTENT);
                        return;
                    }
                    albumFragmentNewDetail2.a(BaseFragment.a.OK);
                    albumFragmentNewDetail2.dhX.setAlbumComments(albumM2.getAlbumComments());
                    albumFragmentNewDetail2.dhX.setAlbumRecommends(albumM2.getAlbumRecommends());
                    albumFragmentNewDetail2.dhX.setAnnouncer(albumM2.getAnnouncer());
                    albumFragmentNewDetail2.dhX.setAlbumTags(albumM2.getAlbumTags());
                    albumFragmentNewDetail2.dhX.setTagResults(albumM2.getTagResults());
                    albumFragmentNewDetail2.m(albumM2);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                AlbumFragmentNewDetail albumFragmentNewDetail2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (albumFragmentNewDetail2 = (AlbumFragmentNewDetail) weakReference2.get()) == null || !albumFragmentNewDetail2.IX()) {
                    return;
                }
                albumFragmentNewDetail2.a(BaseFragment.a.OK);
                if (!albumFragmentNewDetail2.bHZ) {
                    albumFragmentNewDetail2.m(null);
                } else {
                    albumFragmentNewDetail2.a(BaseFragment.a.NETWOEKERROR);
                }
                com.ximalaya.ting.android.framework.g.g.fz(str);
            }
        });
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38303;
        super.IJ();
        RichWebView richWebView = this.diM;
        if (richWebView != null) {
            richWebView.onResume();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        RichWebView richWebView = this.diM;
        if (richWebView != null) {
            richWebView.onPause();
        }
        super.onPause();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RichWebView richWebView = this.diM;
        if (richWebView != null) {
            richWebView.destroy();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        View view;
        super.a(aVar);
        switch (aVar) {
            case NETWOEKERROR:
                view = this.brY;
                break;
            case NOCONTENT:
                view = this.brZ;
                break;
            case LOADING:
                view = this.brX;
                break;
            default:
                view = null;
                break;
        }
        if (view == null) {
            return;
        }
        view.setPadding(0, 0, 0, com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 200.0f));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        if (this.diR == null) {
            this.diR = super.wI();
        }
        return this.diR;
    }
}
