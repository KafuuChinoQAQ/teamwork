package com.ximalaya.ting.lite.main.album.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.view.other.RichWebView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumIntroDetailFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private String content;
    RichWebView djF;
    private TextView djG;
    private com.ximalaya.ting.android.host.view.f djH;
    private AlbumM djI;
    private TextView djJ;
    private TextView djK;

    static {
        ajc$preClinit();
    }

    static final void a(AlbumIntroDetailFragment albumIntroDetailFragment, View view, org.a.a.a aVar) {
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AlbumIntroDetailFragment.java", AlbumIntroDetailFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "albumIntroDetail";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public AlbumIntroDetailFragment() {
        super(true, null);
        this.djF = null;
        this.content = "暂无简介";
    }

    public static AlbumIntroDetailFragment n(AlbumM albumM) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("album", albumM);
        AlbumIntroDetailFragment albumIntroDetailFragment = new AlbumIntroDetailFragment();
        albumIntroDetailFragment.setArguments(bundle);
        return albumIntroDetailFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38536;
        super.IJ();
        RichWebView richWebView = this.djF;
        if (richWebView != null) {
            richWebView.onResume();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        RichWebView richWebView = this.djF;
        if (richWebView != null) {
            richWebView.onPause();
        }
        super.onPause();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        RichWebView richWebView = this.djF;
        if (richWebView != null) {
            richWebView.destroy();
            this.djF = null;
        }
        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        if (getArguments() != null) {
            this.djI = (AlbumM) getArguments().getParcelable("album");
        }
        this.djG = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_short_intro);
        this.djJ = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_track_title);
        this.djK = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_play_num_and_time);
        if (this.djI != null) {
            setTitle(com.ximalaya.ting.android.a.a.i.main_album_rich_intro);
            this.djJ.setText(this.djI.getAlbumTitle());
            this.djK.setText(com.ximalaya.ting.android.framework.g.x.c(this.djI.getPlayCount(), jm(com.ximalaya.ting.android.a.a.i.main_num_read)) + com.ximalaya.ting.android.framework.g.x.ax(this.djI.getCreatedAt()));
            a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragment.1
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    if (AlbumIntroDetailFragment.this.IX()) {
                        if (TextUtils.isEmpty(AlbumIntroDetailFragment.this.djI.getIntroRich())) {
                            AlbumIntroDetailFragment.this.djG.setText("暂无简介");
                        } else {
                            AlbumIntroDetailFragment albumIntroDetailFragment = AlbumIntroDetailFragment.this;
                            albumIntroDetailFragment.a(albumIntroDetailFragment.djG, AlbumIntroDetailFragment.this.djI.getIntroRich());
                        }
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final TextView textView, String str) {
        try {
            if (this.djF == null) {
                ((ViewStub) findViewById(com.ximalaya.ting.android.a.a.f.main_view_stub_webview)).inflate();
                this.djF = (RichWebView) findViewById(com.ximalaya.ting.android.a.a.f.main_webview);
                this.djF.setVerticalScrollBarEnabled(false);
                this.djF.setURLClickListener(new RichWebView.f() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragment.2
                    @Override // com.ximalaya.ting.android.host.view.other.RichWebView.f
                    public boolean kh(String str2) {
                        com.ximalaya.ting.android.host.util.a.l.a(AlbumIntroDetailFragment.this, str2);
                        return true;
                    }
                });
                this.djF.setOnImageClickListener(new RichWebView.c() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragment.3
                    @Override // com.ximalaya.ting.android.host.view.other.RichWebView.c
                    public void e(List<com.ximalaya.ting.android.host.view.f.c> list, int i) {
                        AlbumIntroDetailFragment albumIntroDetailFragment = AlbumIntroDetailFragment.this;
                        albumIntroDetailFragment.djH = new com.ximalaya.ting.android.host.view.f(albumIntroDetailFragment.eY());
                        AlbumIntroDetailFragment.this.djH.ak(list);
                        AlbumIntroDetailFragment.this.djH.f(i, AlbumIntroDetailFragment.this.getView());
                    }
                });
            }
            this.djF.setData(str, new RichWebView.e());
            this.djG.setVisibility(8);
        } catch (Throwable th) {
            th.printStackTrace();
            this.djG.setVisibility(0);
            textView.setTextColor(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_rich_text_color));
            com.ximalaya.ting.android.host.view.richtext.f.aF(this.mContext, str).eK(true).a(new com.ximalaya.ting.android.host.view.richtext.d() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragment.5
                @Override // com.ximalaya.ting.android.host.view.richtext.d
                public void f(List<String> list, int i) {
                    AlbumIntroDetailFragment albumIntroDetailFragment = AlbumIntroDetailFragment.this;
                    albumIntroDetailFragment.djH = new com.ximalaya.ting.android.host.view.f(albumIntroDetailFragment.eY());
                    AlbumIntroDetailFragment.this.djH.setData(list);
                    AlbumIntroDetailFragment.this.djH.f(i, AlbumIntroDetailFragment.this.getView());
                }
            }).a(new com.ximalaya.ting.android.host.view.richtext.e() { // from class: com.ximalaya.ting.lite.main.album.fragment.AlbumIntroDetailFragment.4
                @Override // com.ximalaya.ting.android.host.view.richtext.e
                public boolean ki(String str2) {
                    if (str2 == null) {
                        return true;
                    }
                    com.ximalaya.ting.android.host.util.a.l.a(AlbumIntroDetailFragment.this, str2, textView);
                    return true;
                }
            }).eL(com.ximalaya.ting.android.xmutil.f.fP(this.mContext)).g(textView);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_album_intro;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new q(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
