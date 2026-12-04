package com.ximalaya.ting.lite.main.album.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.TopSlideView1;
import com.ximalaya.ting.android.host.view.other.LocalTemplateWebView;
import com.ximalaya.ting.android.host.view.other.RichWebView;
import com.ximalaya.ting.lite.main.base.BaseImageViewerFragment;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumIntroDetailFragmentNew extends BaseImageViewerFragment {
    private RichWebView.f cBu = new RichWebView.f() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragmentNew.3
        @Override // com.ximalaya.ting.android.host.view.other.RichWebView.f
        public boolean kh(String str) {
            com.ximalaya.ting.android.host.util.a.l.a(AlbumIntroDetailFragmentNew.this, str);
            return true;
        }
    };
    private LocalTemplateWebView djN;
    private AlbumM djO;
    private View djP;
    private TopSlideView1 djQ;

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "albumIntroDetailNew";
    }

    public static AlbumIntroDetailFragmentNew o(AlbumM albumM) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("album", albumM);
        AlbumIntroDetailFragmentNew albumIntroDetailFragmentNew = new AlbumIntroDetailFragmentNew();
        albumIntroDetailFragmentNew.setArguments(bundle);
        return albumIntroDetailFragmentNew;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.djO = (AlbumM) arguments.getParcelable("album");
        }
        setTitle(com.ximalaya.ting.android.a.a.i.main_album_rich_intro);
        this.djN = (LocalTemplateWebView) findViewById(com.ximalaya.ting.android.a.a.f.main_webview_content);
        this.djN.setVisibility(4);
        this.djN.setOnImageClickListener(this);
        this.djN.setURLClickListener(this.cBu);
        this.djN.aio();
        this.djP = findViewById(com.ximalaya.ting.android.a.a.f.main_v_mask);
        this.djQ = (TopSlideView1) findViewById(com.ximalaya.ting.android.a.a.f.main_top_slid_view);
        this.djQ.setOnFinishListener(new a());
        this.djQ.setSlideListener(new b());
        this.djQ.setInnerScrollView(this.djN);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        a(BaseFragment.a.LOADING);
        if (IX()) {
            avm();
        }
    }

    private void avm() {
        AlbumM albumM = this.djO;
        if (albumM == null) {
            a(BaseFragment.a.NOCONTENT);
        } else {
            p(albumM);
            a(BaseFragment.a.OK);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public Animation.AnimationListener b(int i, final boolean z, int i2) {
        return new Animation.AnimationListener() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragmentNew.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (!AlbumIntroDetailFragmentNew.this.IX() || z) {
                    return;
                }
                AlbumIntroDetailFragmentNew.this.djP.setVisibility(4);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (AlbumIntroDetailFragmentNew.this.IX() && z) {
                    AlbumIntroDetailFragmentNew.this.djP.setVisibility(0);
                }
            }
        };
    }

    private void p(AlbumM albumM) {
        if (albumM != null) {
            com.ximalaya.ting.lite.main.model.album.a aVar = new com.ximalaya.ting.lite.main.model.album.a();
            if (!TextUtils.isEmpty(albumM.getValidCover())) {
                aVar.setCover(albumM.getValidCover());
            } else {
                aVar.setCover("http://fdfs.xmcdn.com/group45/M00/63/69/wKgKlFuOScHhcPyaAAAnJk4mQ3M951.png");
            }
            aVar.setIntro(albumM.getIntroRich());
            aVar.setOutline(albumM.getOutline());
            aVar.setSalePoint(albumM.getSalePointPopup());
            aVar.setTitle(albumM.getAlbumTitle());
            new com.ximalaya.ting.android.opensdk.util.a().a(aVar, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragmentNew.2
                @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                public void j(Exception exc) {
                }

                @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
                public void bg(String str) {
                    String strAh = com.ximalaya.ting.android.framework.g.k.ah(AlbumIntroDetailFragmentNew.this.mContext, "albumDetailTemplate/index.html");
                    if (strAh.contains("var tplData")) {
                        strAh = strAh.replace("var tplData =", "var tplData = " + str);
                    }
                    if (!AlbumIntroDetailFragmentNew.this.IX() || AlbumIntroDetailFragmentNew.this.djN == null) {
                        return;
                    }
                    AlbumIntroDetailFragmentNew.this.djN.setData(strAh);
                    AlbumIntroDetailFragmentNew.this.djN.setVisibility(0);
                }
            });
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        LocalTemplateWebView localTemplateWebView = this.djN;
        if (localTemplateWebView != null) {
            ViewGroup viewGroup = (ViewGroup) localTemplateWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.djN);
            }
            this.djN.destroy();
            this.djN = null;
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        LocalTemplateWebView localTemplateWebView = this.djN;
        if (localTemplateWebView != null) {
            localTemplateWebView.onResume();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        LocalTemplateWebView localTemplateWebView = this.djN;
        if (localTemplateWebView != null) {
            localTemplateWebView.onPause();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) {
        super.a(fVar);
        ImageView imageView = (ImageView) fVar.jX("back");
        if (imageView != null) {
            imageView.setImageResource(com.ximalaya.ting.android.a.a.e.main_close_dialog_recommend);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_album_intro_new;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    class a implements SlideView.a {
        private boolean djS;

        a() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.a
        public boolean IF() {
            if (!this.djS) {
                this.djS = true;
                AlbumIntroDetailFragmentNew.this.ID();
            }
            return true;
        }
    }

    class b implements SlideView.b {
        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void KZ() {
        }

        b() {
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void KY() {
            AlbumIntroDetailFragmentNew.this.j(false, true);
            AlbumIntroDetailFragmentNew.this.djP.setVisibility(4);
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.b
        public void La() {
            AlbumIntroDetailFragmentNew.this.k(false, true);
            AlbumIntroDetailFragmentNew.this.djP.setVisibility(0);
        }
    }
}
