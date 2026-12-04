package com.ximalaya.ting.lite.main.album.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.astuetz.PagerSlidingTabStrip;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.text.MarqueeTextView;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.download.BatchDownloadFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment;
import com.ximalaya.ting.lite.main.view.StickyNavLayout;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumFragmentNew extends BaseFragment2 implements View.OnClickListener, View.OnLayoutChangeListener, com.ximalaya.ting.android.host.b.f, com.ximalaya.ting.lite.main.album.c.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private Bundle Jd;
    private LayoutInflater RR;
    private int SM;
    private int bjA;
    private View brZ;
    private int cNO;
    private boolean cNW;
    private long ddL;
    private PagerSlidingTabStrip dfh;
    private View dhT;
    private View dhU;
    private int dhV;
    private com.ximalaya.ting.android.framework.adapter.c dhW;
    private AlbumM dhX;
    private Track dhY;
    private boolean dhZ;
    private TextView dhv;
    private RelativeLayout diA;
    private ImageView diB;
    private TextView diC;
    private boolean diD;
    private int dia;
    private ViewGroup dib;
    private StickyNavLayout dic;
    private LottieAnimationView did;
    private boolean die;
    private com.ximalaya.ting.android.host.manager.z.a.C0249a dif;
    private boolean dig;
    private boolean dih;
    private View dii;
    private ImageView dij;
    private MarqueeTextView dik;
    private View dil;
    private View dim;
    private ImageView din;
    private TextView dio;
    private TextView dip;
    private TextView diq;
    private TextView dir;
    private RelativeLayout dis;
    private ImageView dit;
    private ImageView diu;
    private ImageView div;
    private LinearLayout diw;
    private TextView dix;
    private TextView diy;
    private ImageView diz;
    private ViewPager rT;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNew.java", AlbumFragmentNew.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 604);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew", "android.view.View", "v", "", "void"), 894);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public boolean IE() {
        return true;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "albumNew";
    }

    @Override // com.ximalaya.ting.android.host.b.f
    public void a(Class<?> cls, int i, Object... objArr) {
    }

    public AlbumFragmentNew() {
        super(true, 1, null);
        this.dhV = 0;
        this.dhZ = true;
        this.dia = 1;
        this.cNO = 0;
        this.cNW = true;
        this.die = com.ximalaya.ting.android.host.manager.a.c.SI();
        this.dih = false;
        this.diD = false;
    }

    public static AlbumFragmentNew a(String str, long j, int i, int i2) {
        return a(str, null, null, j, i, i2, -1);
    }

    public static AlbumFragmentNew a(String str, String str2, String str3, long j, int i, int i2, int i3) {
        return a(str, str2, str3, j, i, i2, i3, null);
    }

    public static AlbumFragmentNew a(String str, String str2, String str3, long j, int i, int i2, int i3, com.ximalaya.ting.android.host.manager.z.a.C0249a c0249a) {
        Bundle bundle = new Bundle();
        bundle.putString(Message.TITLE, str);
        bundle.putLong("album_id", j);
        bundle.putString("rec_src", str2);
        bundle.putString("rec_track", str3);
        bundle.putInt("play_source", i2);
        bundle.putInt("from", i);
        bundle.putInt("newTrackCount", i3);
        bundle.putSerializable("option", c0249a);
        AlbumFragmentNew albumFragmentNew = new AlbumFragmentNew();
        albumFragmentNew.setArguments(bundle);
        return albumFragmentNew;
    }

    protected void avi() {
        ViewGroup.LayoutParams layoutParams;
        this.dii = findViewById(com.ximalaya.ting.android.a.a.f.main_title_bar);
        if (com.ximalaya.ting.android.framework.c.m.but && (layoutParams = this.dii.getLayoutParams()) != null) {
            layoutParams.height += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
            this.dii.setLayoutParams(layoutParams);
            this.dii.setPadding(0, com.ximalaya.ting.android.framework.g.b.cq(this.mContext), 0, 0);
        }
        View view = this.dii;
        if (view != null && view.getBackground() != null) {
            this.dii.getBackground().setAlpha(0);
        }
        this.dij = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_back_btn);
        this.dik = (MarqueeTextView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_single_page_title);
    }

    private void avj() {
        this.Jd = getArguments();
        Bundle bundle = this.Jd;
        if (bundle != null) {
            this.ddL = bundle.getLong("album_id", -1L);
            this.SM = this.Jd.getInt("from", -1);
            this.dhV = this.Jd.getInt("newTrackCount");
            this.dif = (com.ximalaya.ting.android.host.manager.z.a.C0249a) this.Jd.getSerializable("option");
            Album album = (Album) this.Jd.getParcelable("album");
            if (album instanceof AlbumM) {
                this.dhX = (AlbumM) album;
            }
            if (album != null && this.ddL <= 0) {
                this.ddL = album.getId();
                this.Jd.putLong("album_id", this.ddL);
            }
            this.bjA = this.Jd.getInt("request_code_key_album_fragment");
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_net_error_title_bar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.RR = LayoutInflater.from(eY());
        avj();
        avi();
        Om();
        this.cNW = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("key_is_asc" + this.ddL, this.cNW);
        com.ximalaya.ting.android.framework.c.m.a(getWindow(), false, this);
    }

    private void g(AlbumM albumM) {
        StickyNavLayout stickyNavLayout;
        if (albumM == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putAll(this.Jd);
        Track track = this.dhY;
        if (track != null) {
            bundle.putParcelable("track", track);
        }
        bundle.putParcelable("album", albumM);
        bundle.putBoolean("isNoCopyright", albumM.isNoCopyright());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("详情");
        arrayList.add(new com.ximalaya.ting.android.framework.adapter.c.a(AlbumFragmentNewDetail.class, (String) arrayList2.get(arrayList2.size() - 1), bundle));
        arrayList2.add("节目");
        arrayList.add(new com.ximalaya.ting.android.framework.adapter.c.a(AlbumFragmentNewList.class, (String) arrayList2.get(arrayList2.size() - 1), bundle));
        arrayList2.add("找相似");
        arrayList.add(new com.ximalaya.ting.android.framework.adapter.c.a(AlbumRecListFragment.class, (String) arrayList2.get(arrayList2.size() - 1), AlbumRecListFragment.bA(albumM.getId())));
        if (arrayList.size() <= 3) {
            this.dfh.setShouldExpand(true);
            this.dfh.setShouldExpandByContent(false);
        } else {
            this.dfh.setShouldExpand(false);
            this.dfh.setShouldExpandByContent(true);
        }
        this.dhW = new com.ximalaya.ting.android.framework.adapter.c(fa(), arrayList);
        this.rT.setOffscreenPageLimit(arrayList.size());
        int i = -1;
        if (albumM != null && "tracks".equals(albumM.getViewTab())) {
            Field declaredField = null;
            try {
                declaredField = ViewPager.class.getDeclaredField("MX");
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
                i = 1;
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
                try {
                    declaredField.set(this.rT, 1);
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                    i = 1;
                }
            }
        }
        this.rT.setAdapter(this.dhW);
        if (i > 0) {
            this.rT.setCurrentItem(i);
        }
        this.dfh.setViewPager(this.rT);
        this.dfh.setVisibility(0);
        this.dhT.setVisibility(0);
        this.dhU.setVisibility(8);
        if (!this.dih || (stickyNavLayout = this.dic) == null) {
            return;
        }
        this.dih = false;
        stickyNavLayout.aBe();
    }

    private void Om() {
        int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 50.0f);
        if (com.ximalaya.ting.android.framework.c.m.but) {
            iD += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
        }
        this.dic = (StickyNavLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_album_stickynav);
        this.brZ = findViewById(com.ximalaya.ting.android.a.a.f.main_rl_no_content);
        this.dhv = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_download_full_xmly);
        this.dic.setTopOffset(iD);
        this.dic.setScrollListener(new a(this.mContext));
        this.dib = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_topview);
        this.dfh = (PagerSlidingTabStrip) findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_indicator);
        this.rT = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_content);
        this.dhT = findViewById(com.ximalaya.ting.android.a.a.f.main_indicator_border);
        this.dhU = findViewById(com.ximalaya.ting.android.a.a.f.main_indicator_top_border);
        this.did = (LottieAnimationView) findViewById(com.ximalaya.ting.android.a.a.f.main_lottie_vip_toast);
        this.rT.a(new ViewPager.e() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.1
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
                if (AlbumFragmentNew.this.IY() != null) {
                    if (i != 0) {
                        AlbumFragmentNew.this.IY().setSlide(false);
                    } else if (f >= 0.0f) {
                        AlbumFragmentNew.this.IY().setSlide(true);
                    } else {
                        AlbumFragmentNew.this.IY().setSlide(false);
                    }
                }
            }
        });
    }

    private long avk() {
        Track track;
        long albumId;
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
        if (!aVarES.isPlaying()) {
            return -1L;
        }
        PlayableModel playableModelAlh = aVarES.alh();
        if (playableModelAlh instanceof Track) {
            track = (Track) playableModelAlh;
            SubordinatedAlbum album = track.getAlbum();
            albumId = album != null ? album.getAlbumId() : -1L;
        } else {
            track = null;
            albumId = -1;
        }
        if (albumId != this.ddL || track == null) {
            return -1L;
        }
        return track.getDataId();
    }

    private void avl() {
        int i;
        if (IX() && this.dhZ) {
            a(BaseFragment.a.LOADING);
        }
        HashMap map = new HashMap();
        map.put("isAsc", String.valueOf(this.cNW));
        map.put("isVideoAsc", String.valueOf(true));
        map.put("page", this.dia + "");
        map.put("pre_page", this.cNO + "");
        map.put("pageSize", "20");
        map.put("url_from", "homepage");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, this.ddL + "");
        map.put("device", "android");
        map.put("source", String.valueOf(com.ximalaya.ting.android.host.manager.z.a.kI(this.SM)));
        map.put("ac", com.ximalaya.ting.android.host.util.c.c.eE(this.mActivity).toUpperCase());
        map.put("supportWebp", String.valueOf(com.ximalaya.ting.android.host.util.a.c.ZI()));
        this.dhY = com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).bc(this.ddL);
        if (this.dhY != null) {
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, this.dhY.getDataId() + "");
        }
        if (com.ximalaya.ting.android.host.manager.z.a.kI(this.SM) == 2 && (i = this.dhV) > 0) {
            map.put("newTrackCount", String.valueOf(i));
        }
        if (avk() != -1) {
            map.put("playingTrackId", String.valueOf(avk()));
        }
        CommonRequestM.getAlbumInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final AlbumM albumM) {
                if (AlbumFragmentNew.this.IX()) {
                    AlbumFragmentNew.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.3.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (AlbumFragmentNew.this.IX()) {
                                if (albumM == null && AlbumFragmentNew.this.dhZ) {
                                    AlbumFragmentNew.this.a(BaseFragment.a.NOCONTENT);
                                } else if (albumM != null) {
                                    AlbumFragmentNew.this.dhX = albumM;
                                    AlbumFragmentNew.this.avm();
                                    AlbumFragmentNew.this.a(BaseFragment.a.OK);
                                }
                                AlbumFragmentNew.this.dhZ = false;
                            }
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, final String str) {
                if (AlbumFragmentNew.this.IX()) {
                    AlbumFragmentNew.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.3.2
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (AlbumFragmentNew.this.IX()) {
                                if (AlbumFragmentNew.this.dhZ) {
                                    com.ximalaya.ting.android.framework.g.g.fz(str);
                                    AlbumFragmentNew.this.a(BaseFragment.a.NETWOEKERROR);
                                } else {
                                    AlbumFragmentNew.this.a(BaseFragment.a.OK);
                                    com.ximalaya.ting.android.framework.g.g.fz(str);
                                }
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        avl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avm() {
        if (this.dhX == null) {
            return;
        }
        avp();
        avq();
        avr();
        if (l(this.dhX)) {
            avn();
        } else if (this.dhX.isOfflineHidden()) {
            avo();
        } else {
            g(this.dhX);
        }
    }

    private void avn() {
        g(this.dhX);
    }

    private void avo() {
        this.rT.setVisibility(8);
        this.dhU.setVisibility(8);
        this.dfh.setVisibility(8);
        this.dhT.setVisibility(8);
        this.brZ.setVisibility(0);
        this.dhv.setVisibility(4);
        ((TextView) this.brZ.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_no_content_info)).setText("当前节目暂时已下架，无法收听");
    }

    private void avp() {
        AlbumM albumM = this.dhX;
        if (albumM != null) {
            this.dik.setText(albumM.getAlbumTitle());
            this.dij.setOnClickListener(new AnonymousClass4());
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNew.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew$3", "android.view.View", "v", "", "void"), 574);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            AlbumFragmentNew.this.ID();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void avq() {
        if (this.dhZ) {
            LayoutInflater layoutInflater = this.RR;
            int i = com.ximalaya.ting.android.a.a.h.main_album_single_head_part;
            ViewGroup viewGroup = this.dib;
            this.dil = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), viewGroup)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            this.dim = findViewById(com.ximalaya.ting.android.a.a.f.main_album_single_blur_bg);
            this.din = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_single_album_cover);
            this.dip = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_single_album_title);
            this.dio = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_single_play_times);
            this.diu = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_share);
            this.diz = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_space_album_tag);
            this.diq = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_album_single_subscribe_numb);
            this.dis = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_album_subscribe);
            this.dir = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_album_subscribe);
            this.div = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_toolbar_book);
            this.dit = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_album_download);
            this.diw = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_album_tags);
            this.dix = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_tag_1);
            this.diy = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_tag_2);
            this.diA = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_vip_resource);
            this.diB = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_vip_border);
            this.diC = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_vip_intro);
            this.dil.addOnLayoutChangeListener(this);
            this.din.setOnClickListener(this);
            this.dis.setOnClickListener(this);
            this.div.setOnClickListener(this);
            this.dit.setOnClickListener(this);
            this.diu.setOnClickListener(this);
            this.diA.setOnClickListener(this);
            AutoTraceHelper.d(this.div, this.dhX);
            AutoTraceHelper.d(this.dir, this.dhX);
            AutoTraceHelper.d(this.dit, this.dhX);
            AutoTraceHelper.d(this.diu, this.dhX);
            AutoTraceHelper.d(this.din, this.dhX);
        }
    }

    static final View a(AlbumFragmentNew albumFragmentNew, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void avr() {
        if (this.dhX == null) {
            return;
        }
        int dimension = (int) getResources().getDimension(com.ximalaya.ting.android.a.a.d.main_album_fragment_album_cover_width);
        com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(this.din, this.dhX.getLargeCover(), com.ximalaya.ting.android.a.a.e.main_album_default_1_145, dimension, dimension, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.5
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, final Bitmap bitmap) {
                if (!AlbumFragmentNew.this.IX() || bitmap == null) {
                    return;
                }
                com.ximalaya.ting.android.host.util.e.b.a(AlbumFragmentNew.this.dim, bitmap, new com.ximalaya.ting.android.host.util.e.b.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.5.1
                    @Override // com.ximalaya.ting.android.host.util.e.b.a
                    public void jN(int i) {
                        int iHSVToColor;
                        float[] fArr = new float[3];
                        if (i == -11908534) {
                            i = bitmap.getPixel(2, 2);
                        }
                        Color.colorToHSV(i, fArr);
                        if ((fArr[1] >= 0.1d || fArr[2] <= 0.9d) && ((fArr[1] >= 0.1d || fArr[2] >= 0.1d) && (fArr[1] <= 0.9d || fArr[2] >= 0.1d))) {
                            fArr[1] = 0.3f;
                            fArr[2] = 0.5f;
                            iHSVToColor = Color.HSVToColor(255, fArr);
                        } else {
                            iHSVToColor = -13816531;
                        }
                        AlbumFragmentNew.this.dim.setBackgroundColor(iHSVToColor);
                    }
                });
            }
        });
        if (this.dhX.getStatus() == 2 || this.dhX.getPlayCount() <= 0) {
            this.dio.setVisibility(4);
        } else {
            this.dio.setVisibility(0);
            this.dio.setText(com.ximalaya.ting.android.host.util.a.j.aw(this.dhX.getPlayCount()));
        }
        this.dip.setText(this.dhX.getAlbumTitle());
        if (this.dhX.getIsFinished() == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("完结");
            Drawable drawableK = android.support.v4.content.a.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_finish_tag);
            if (drawableK != null) {
                drawableK.setBounds(0, 0, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 32.0f), com.ximalaya.ting.android.framework.g.b.d(this.mContext, 18.0f));
                spannableStringBuilder.setSpan(new com.ximalaya.ting.android.host.util.e.a(drawableK), 0, spannableStringBuilder.length(), 17);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new com.ximalaya.ting.android.host.view.m(com.ximalaya.ting.android.framework.g.b.d(this.mContext, 6.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                spannableStringBuilder.append((CharSequence) this.dhX.getAlbumTitle());
                this.dip.setText(spannableStringBuilder);
            }
        } else {
            this.dip.setText(this.dhX.getAlbumTitle());
        }
        j(this.dhX);
        this.diq.setVisibility(0);
        k(this.dhX);
        i(this.dhX);
        h(this.dhX);
    }

    private void h(AlbumM albumM) {
        if (albumM == null) {
            return;
        }
        if (albumM.isVipFree() || albumM.getVipFreeType() == 1) {
            this.diz.setVisibility(0);
            this.diz.setImageResource(com.ximalaya.ting.android.host.util.a.e(albumM));
            this.diB.setVisibility(0);
            com.ximalaya.ting.android.host.model.album.c albumGuideVipResourceInfo = albumM.getAlbumGuideVipResourceInfo();
            boolean z = (albumGuideVipResourceInfo == null || TextUtils.isEmpty(albumGuideVipResourceInfo.buttonContent)) ? false : true;
            if (z) {
                this.diC.setText(albumGuideVipResourceInfo.buttonContent);
            }
            if (z && !albumM.isVip()) {
                this.diA.setVisibility(0);
                new com.ximalaya.ting.android.xmtrace.g.j().nl(12737).mO("exposure").bj(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE, "vipTips").bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(albumM.getId())).ath();
            } else {
                this.diA.setVisibility(8);
            }
            if (!albumM.isVip() || !com.ximalaya.ting.android.host.manager.a.c.SI() || this.SM == 10 || getView() == null) {
                return;
            }
            getView().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.6
                @Override // java.lang.Runnable
                public void run() {
                    if (AlbumFragmentNew.this.IX()) {
                        AlbumFragmentNew.this.did.setVisibility(0);
                        AlbumFragmentNew.this.did.rl();
                    }
                }
            }, 500L);
        }
    }

    private void i(AlbumM albumM) {
        if (albumM == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (albumM.getTagResults() != null) {
            for (com.ximalaya.ting.android.host.model.album.v vVar : albumM.getTagResults()) {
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
        }
        if (com.ximalaya.ting.android.host.util.a.l.c(arrayList)) {
            this.diw.setVisibility(4);
            return;
        }
        this.diw.setVisibility(0);
        if (arrayList.size() >= 2) {
            this.diy.setVisibility(0);
            this.diy.setText(((com.ximalaya.ting.android.host.model.album.m) arrayList.get(1)).getTagName());
            this.diy.setOnClickListener(new AnonymousClass7(arrayList));
        }
        this.dix.setText(((com.ximalaya.ting.android.host.model.album.m) arrayList.get(0)).getTagName());
        this.dix.setVisibility(0);
        this.dix.setOnClickListener(new AnonymousClass8(arrayList));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew$7, reason: invalid class name */
    class AnonymousClass7 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ List diI;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNew.java", AnonymousClass7.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew$6", "android.view.View", "v", "", "void"), 819);
        }

        AnonymousClass7(List list) {
            this.diI = list;
        }

        static final void a(AnonymousClass7 anonymousClass7, View view, org.a.a.a aVar) {
            AlbumFragmentNew.this.a((com.ximalaya.ting.android.host.model.album.m) anonymousClass7.diI.get(1));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew$8, reason: invalid class name */
    class AnonymousClass8 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ List diI;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumFragmentNew.java", AnonymousClass8.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew$7", "android.view.View", "v", "", "void"), 828);
        }

        AnonymousClass8(List list) {
            this.diI = list;
        }

        static final void a(AnonymousClass8 anonymousClass8, View view, org.a.a.a aVar) {
            AlbumFragmentNew.this.a((com.ximalaya.ting.android.host.model.album.m) anonymousClass8.diI.get(0));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.host.model.album.m mVar) {
        if (mVar == null) {
            return;
        }
        HomeCategoryContentTabFragment homeCategoryContentTabFragment = new HomeCategoryContentTabFragment();
        homeCategoryContentTabFragment.setArguments(com.ximalaya.ting.lite.main.home.manager.a.B(this.dhX.getCategoryId(), mVar.getTagId(), mVar.getMetadataValueId()));
        F(homeCategoryContentTabFragment);
    }

    private void j(AlbumM albumM) {
        if (albumM == null) {
            return;
        }
        long subscribeCount = albumM.getSubscribeCount();
        if (!com.ximalaya.ting.android.host.manager.a.c.SI() && com.ximalaya.ting.android.framework.c.a.bY(this.mContext).c(albumM)) {
            subscribeCount++;
            albumM.setSubscribeCount(subscribeCount);
        }
        String strAw = com.ximalaya.ting.android.host.util.a.j.aw(subscribeCount);
        String str = String.format("%s 人订阅", strAw);
        SpannableString spannableString = new SpannableString(str);
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(1.3f);
        StyleSpan styleSpan = new StyleSpan(1);
        spannableString.setSpan(relativeSizeSpan, str.indexOf(strAw), str.indexOf(strAw) + strAw.length(), 18);
        spannableString.setSpan(styleSpan, str.indexOf(strAw), str.indexOf(strAw) + strAw.length(), 18);
        this.diq.setText(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(AlbumM albumM) {
        if (albumM == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI() && com.ximalaya.ting.android.framework.c.a.bY(this.mContext).c(albumM)) {
            albumM.setFavorite(true);
        }
        if (albumM.isFavorite()) {
            this.dir.setText("已订阅");
            this.dis.setBackground(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_round_bg_radius_80ffffff_dp100));
            this.dir.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_tag_finish), null, null, null);
            this.div.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_ablum_fragment_toolbar_not_book);
            return;
        }
        this.dir.setText("订阅");
        this.dis.setBackground(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_round_bg_radius_ffffff_dp100));
        this.dir.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_ic_tag_add), null, null, null);
        this.div.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_album_fragment_toolbar_book);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_album_new;
    }

    static final void a(AlbumFragmentNew albumFragmentNew, View view, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_rl_album_subscribe || id == com.ximalaya.ting.android.a.a.f.main_toolbar_book) {
                albumFragmentNew.dT(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_album_single_album_cover) {
                albumFragmentNew.dS(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_iv_album_download) {
                albumFragmentNew.dR(view);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_tv_download_full_xmly) {
                albumFragmentNew.dQ(view);
            } else if (id == com.ximalaya.ting.android.a.a.f.main_album_share) {
                albumFragmentNew.avt();
            } else if (id == com.ximalaya.ting.android.a.a.f.main_rl_vip_resource) {
                albumFragmentNew.avs();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void avs() {
        if (this.dhX == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.H(this.mContext, 0);
            return;
        }
        com.ximalaya.ting.android.host.model.album.c albumGuideVipResourceInfo = this.dhX.getAlbumGuideVipResourceInfo();
        if (albumGuideVipResourceInfo != null && !TextUtils.isEmpty(albumGuideVipResourceInfo.url)) {
            Bundle bundle = new Bundle();
            bundle.putString("extra_url", albumGuideVipResourceInfo.url);
            a(NativeHybridFragment.H(bundle), (View) null, 0, 0);
        }
        new com.ximalaya.ting.android.xmtrace.g.j().no(12738).bj("currPage", "albumPage").bj("currPageId", String.valueOf(this.dhX.getId())).bj("currModule", "vipTips").bj("currItem", com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).bj("currItemId", "购买").ath();
    }

    private void avt() {
        if (this.dhX == null) {
            return;
        }
        com.ximalaya.ting.lite.main.e.b.a(this.mActivity, this.dhX, 12);
    }

    private void dQ(View view) {
        String str;
        if (!com.ximalaya.ting.android.host.util.a.h.eq(this.mActivity)) {
            com.ximalaya.ting.android.host.manager.j.j.VG().VH();
            return;
        }
        long albumId = getAlbumId();
        if (albumId < 0) {
            str = "iting://open";
        } else {
            str = "iting://open?msg_type=13&album_id=" + albumId;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.framework.g.g.fz("打开失败");
        }
    }

    private void dR(View view) {
        AlbumM albumM = this.dhX;
        if (albumM == null || albumM.isOfflineHidden()) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            Bundle bundle = new Bundle();
            com.ximalaya.ting.android.host.manager.login.b.f(bundle, "下载需登录哦");
            com.ximalaya.ting.android.host.manager.a.c.a(this.mContext, 0, bundle);
        } else {
            BatchDownloadFragment batchDownloadFragmentP = BatchDownloadFragment.p(this.dhX.isPaid() ? 3 : 1, this.dhX.getId());
            batchDownloadFragmentP.a((com.ximalaya.ting.android.host.b.f) this);
            a(batchDownloadFragmentP, view);
        }
    }

    private void dS(View view) {
        if (this.dhX != null) {
            avu();
        } else {
            com.ximalaya.ting.android.framework.g.g.fz("错误的数据");
        }
    }

    private void dT(View view) {
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            Bundle bundle = new Bundle();
            com.ximalaya.ting.android.host.manager.login.b.f(bundle, "订阅需登录哦");
            com.ximalaya.ting.android.host.manager.a.c.a(this.mContext, 0, bundle);
            return;
        }
        com.ximalaya.ting.android.host.manager.z.a.a(this.dhX, this, new com.ximalaya.ting.android.host.b.d() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.9
            @Override // com.ximalaya.ting.android.host.b.d
            public void onError() {
            }

            @Override // com.ximalaya.ting.android.host.b.d
            public void v(int i, boolean z) {
                if (AlbumFragmentNew.this.IX()) {
                    AlbumFragmentNew.this.dhX.setFavorite(z);
                    AlbumFragmentNew albumFragmentNew = AlbumFragmentNew.this;
                    albumFragmentNew.k(albumFragmentNew.dhX);
                    if (AlbumFragmentNew.this.bjA == 4097) {
                        AlbumFragmentNew albumFragmentNew2 = AlbumFragmentNew.this;
                        albumFragmentNew2.h(Integer.valueOf(albumFragmentNew2.bjA), AlbumFragmentNew.this.dhX);
                    }
                }
            }
        });
    }

    private void avu() {
        d(AlbumIntroDetailFragmentNew.o(this.dhX), com.ximalaya.ting.android.a.a.C0184a.host_dialog_push_in, com.ximalaya.ting.android.a.a.C0184a.host_dialog_push_out);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        jQ(com.ximalaya.ting.android.a.a.e.host_no_content);
        gf("暂无内容");
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.framework.view.snackbar.i.dismiss();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38436;
        super.IJ();
        if (!this.dhZ) {
            final Track trackBc = com.ximalaya.ting.android.opensdk.player.a.eS(eY()).bc(this.ddL);
            if (getView() != null) {
                getView().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.10
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AlbumFragmentNew.this.IX()) {
                            AlbumFragmentNew albumFragmentNew = AlbumFragmentNew.this;
                            albumFragmentNew.k(albumFragmentNew.dhX);
                            AlbumFragmentNew.this.dhY = trackBc;
                        }
                    }
                }, 500L);
            }
        }
        avw();
        if (l(this.dhX)) {
            avn();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        AlbumM albumM;
        View view = this.dil;
        if (view != null) {
            view.removeOnLayoutChangeListener(this);
        }
        if (this.bjA == 4098 && (albumM = this.dhX) != null) {
            h(Boolean.valueOf(albumM.isCommented()));
        }
        LottieAnimationView lottieAnimationView = this.did;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int avv() {
        PagerSlidingTabStrip pagerSlidingTabStrip = this.dfh;
        if (pagerSlidingTabStrip != null) {
            return pagerSlidingTabStrip.getCurrentItem();
        }
        return -1;
    }

    private void avw() {
        if (this.die != com.ximalaya.ting.android.host.manager.a.c.SI() || this.dig) {
            this.die = com.ximalaya.ting.android.host.manager.a.c.SI();
            this.dig = false;
            this.dih = true;
            if (getView() != null) {
                getView().post(new Runnable() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumFragmentNew.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int iAvv;
                        AlbumFragmentNew.this.loadData();
                        if (AlbumFragmentNew.this.dhW == null || (iAvv = AlbumFragmentNew.this.avv()) == -1) {
                            return;
                        }
                        Fragment fragmentJl = AlbumFragmentNew.this.dhW.jl(iAvv);
                        if (fragmentJl instanceof AlbumFragmentNewList) {
                            ((AlbumFragmentNewList) fragmentJl).reload();
                        }
                    }
                });
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2;
        if (this.dic == null || (view2 = this.dil) == null) {
            return;
        }
        int measuredHeight = view2.getMeasuredHeight();
        if (com.ximalaya.ting.android.framework.c.m.but) {
            measuredHeight += com.ximalaya.ting.android.framework.g.b.cq(this.mContext);
        }
        this.dic.setTopViewHeight(measuredHeight);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        AlbumM albumM = this.dhX;
        if (albumM == null || !albumM.isOfflineHidden()) {
            return super.Ni();
        }
        return false;
    }

    public StickyNavLayout avx() {
        return this.dic;
    }

    public View avy() {
        return this.dil;
    }

    private class a implements StickyNavLayout.b {
        int diJ;

        @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
        public void fU(boolean z) {
        }

        @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
        public void z(int i, int i2, int i3) {
        }

        private a(Context context) {
            this.diJ = com.ximalaya.ting.android.framework.g.b.d(context, 30.0f);
        }

        @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
        public void cz(int i, int i2) {
            if (AlbumFragmentNew.this.dii != null) {
                if (i >= this.diJ) {
                    AlbumFragmentNew.this.dii.getBackground().setAlpha(255);
                } else {
                    AlbumFragmentNew.this.dii.getBackground().setAlpha((i * 255) / this.diJ);
                }
                if (!AlbumFragmentNew.this.diD || i >= this.diJ) {
                    if (AlbumFragmentNew.this.diD || i < this.diJ) {
                        return;
                    }
                    com.ximalaya.ting.android.framework.c.m.c(AlbumFragmentNew.this.getWindow(), true);
                    AlbumFragmentNew.this.diD = true;
                    AlbumFragmentNew.this.dij.setImageResource(com.ximalaya.ting.android.a.a.e.host_arrow_orange_normal_left);
                    AlbumFragmentNew.this.diu.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_share_black);
                    AlbumFragmentNew.this.dik.setVisibility(0);
                    AlbumFragmentNew.this.div.setVisibility(0);
                    return;
                }
                com.ximalaya.ting.android.framework.c.m.c(AlbumFragmentNew.this.getWindow(), false);
                AlbumFragmentNew.this.diD = false;
                AlbumFragmentNew.this.dij.setImageResource(com.ximalaya.ting.android.a.a.e.main_arrow_white_normal_left);
                AlbumFragmentNew.this.diu.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_share_white);
                AlbumFragmentNew.this.dik.setVisibility(4);
                AlbumFragmentNew.this.div.setVisibility(4);
            }
        }

        @Override // com.ximalaya.ting.lite.main.view.StickyNavLayout.b
        public void cA(int i, int i2) {
            if (AlbumFragmentNew.this.dii != null) {
                int i3 = 0;
                if (i != 0 && i == i2) {
                    i3 = 255;
                }
                AlbumFragmentNew.this.dii.getBackground().setAlpha(i3);
            }
        }
    }

    public long getAlbumId() {
        AlbumM albumM = this.dhX;
        if (albumM != null) {
            return albumM.getId();
        }
        return this.ddL;
    }

    private boolean l(AlbumM albumM) {
        if (albumM == null || albumM.getVipFreeType() == 1 || albumM.isVipFree()) {
            return false;
        }
        return albumM.isPaid();
    }
}
