package com.ximalaya.ting.lite.main.play.view;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.support.v4.view.t;
import android.support.v4.view.y;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements com.ximalaya.ting.android.host.manager.z.a.b {
    private com.ximalaya.ting.lite.main.play.a.b.a dAA;
    private ImageView dAB;
    private View dAC;
    private boolean dAD;
    com.ximalaya.ting.lite.main.play.a.a dAE;
    private final com.ximalaya.ting.lite.main.play.a.c dAx;
    private Album dAy;
    private com.ximalaya.ting.lite.main.album.a.a dAz;
    private TextView ddg;
    private boolean hasInit;
    private boolean isFavorite;
    private boolean dAf = true;
    private boolean dAg = true;
    private int dAF = com.ximalaya.ting.android.a.a.e.main_play_btn_collect_album;
    private int dAG = com.ximalaya.ting.android.a.a.e.main_btn_collected;

    public com.ximalaya.ting.lite.main.album.a.a azQ() {
        return this.dAz;
    }

    public e(com.ximalaya.ting.lite.main.play.a.c cVar, com.ximalaya.ting.lite.main.play.a.b.a aVar) {
        this.dAx = cVar;
        this.dAA = aVar;
    }

    public void a(com.ximalaya.ting.lite.main.play.a.a aVar) {
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        this.dAE = aVar;
        this.ddg = (TextView) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_header_owner_name);
        this.dAB = (ImageView) aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_header_owner_subscribe);
        this.dAC = aVar.findViewById(com.ximalaya.ting.android.a.a.f.main_layout_album_about_content);
        if (aVar instanceof View.OnClickListener) {
            View.OnClickListener onClickListener = (View.OnClickListener) aVar;
            this.dAB.setOnClickListener(onClickListener);
            this.ddg.setOnClickListener(onClickListener);
            AutoTraceHelper.d(this.dAB, "");
            AutoTraceHelper.d(this.ddg, "");
        }
    }

    public void azH() {
        if (this.dAx.IX() && this.hasInit) {
            this.ddg.setVisibility(8);
            this.dAB.setVisibility(4);
            this.dAC.setVisibility(4);
            com.ximalaya.ting.android.host.manager.z.a.b(this);
        }
    }

    public void azI() {
        if (azJ()) {
            this.ddg.setVisibility(0);
            this.dAB.setVisibility(0);
            this.dAC.setVisibility(0);
            com.ximalaya.ting.android.host.manager.z.a.a(this);
        }
    }

    public boolean azJ() {
        return this.dAx.IX() && this.dAg && this.hasInit;
    }

    public void aze() {
        if (this.dAf) {
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试通知渲染声音信息模块");
        }
    }

    public void b(String str, List<Object> list, boolean z) {
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试<声音基础信息模块>富文本请求渲染");
        if (!azJ()) {
            this.dAf = true;
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试<声音基础信息模块>富文本等待通知渲染");
        } else {
            this.dAf = false;
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试<声音基础信息模块>富文本执行渲染");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean azR() {
        ImageView imageView;
        if (!azJ() || (imageView = this.dAB) == null) {
            return false;
        }
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        return ((float) iArr[1]) >= ((float) com.ximalaya.ting.android.framework.g.b.cn(this.dAx.getContext())) * 0.6f;
    }

    public void a(Album album, long j) {
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试<声音基础信息模块>请求渲染");
        if (!azJ() || this.dAx.aza() == null || album == null) {
            this.dAf = true;
            azH();
            com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试<声音基础信息模块>等待通知渲染");
            return;
        }
        this.dAf = false;
        azI();
        com.ximalaya.ting.android.xmutil.d.log("PlayFragment渲染框架测试<声音基础信息模块>执行渲染");
        this.ddg.setText(album.getAlbumTitle());
        this.dAy = album;
        h(album);
        AutoTraceHelper.a(this.dAB, "播放页", this.dAy);
    }

    public void release() {
        com.ximalaya.ting.android.host.manager.z.a.b(this);
    }

    private void h(final Album album) {
        if (album == null) {
            return;
        }
        com.ximalaya.ting.android.host.manager.z.a.a(album, this.dAx.ayN(), this.dAB, this.dAF, this.dAG, new com.ximalaya.ting.android.host.manager.z.a.g() { // from class: com.ximalaya.ting.lite.main.play.view.e.1
            @Override // com.ximalaya.ting.android.host.manager.z.a.g
            public void eq(boolean z) {
                e.this.isFavorite = z;
                if (e.this.dAB != null) {
                    e.this.dAB.setContentDescription(z ? "已订阅" : "订阅");
                }
            }
        });
        com.ximalaya.ting.android.host.manager.z.a.a(this.dAx.ayN(), this.dAB, album, this.dAF, this.dAG, new com.ximalaya.ting.android.host.manager.z.a.d() { // from class: com.ximalaya.ting.lite.main.play.view.e.2
            @Override // com.ximalaya.ting.android.host.manager.z.a.d
            public boolean Yz() {
                if ((album instanceof AlbumM) && e.this.dAA != null) {
                    if (((AlbumM) album).isFavorite()) {
                        e.this.dAA.gm(false);
                    } else {
                        e.this.dAA.gm(true);
                    }
                }
                Album album2 = album;
                if ((album2 instanceof AlbumM) && ((AlbumM) album2).isFavorite()) {
                    return false;
                }
                if (e.this.dAD) {
                    return true;
                }
                e.this.dAD = true;
                t.ar(e.this.dAB).D(0.95f).E(0.95f).l(200L).a(new y() { // from class: com.ximalaya.ting.lite.main.play.view.e.2.1
                    @Override // android.support.v4.view.y
                    public void aO(View view) {
                    }

                    @Override // android.support.v4.view.y
                    public void aQ(View view) {
                    }

                    @Override // android.support.v4.view.y
                    public void aP(View view) {
                        t.ar(e.this.dAB).D(1.0f).E(1.0f).l(200L).start();
                    }
                }).start();
                return true;
            }

            @Override // com.ximalaya.ting.android.host.manager.z.a.d
            public void ep(boolean z) {
                TransitionDrawable transitionDrawable;
                e.this.dAD = false;
                if (e.this.azQ() != null) {
                    e.this.azQ().fW(z);
                }
                if (e.this.dAA != null && e.this.azR()) {
                    e.this.dAA.azb();
                }
                e.this.isFavorite = z;
                if (!z) {
                    e.this.dAB.setImageResource(e.this.dAF);
                }
                if (e.this.isFavorite) {
                    transitionDrawable = new TransitionDrawable(new Drawable[]{e.this.dAx.ayN().Ja().getDrawable(com.ximalaya.ting.android.a.a.e.main_semicircle_rectangle_ffece8), e.this.dAx.ayN().Ja().getDrawable(e.this.dAG)});
                } else {
                    transitionDrawable = new TransitionDrawable(new Drawable[]{e.this.dAx.ayN().Ja().getDrawable(com.ximalaya.ting.android.a.a.e.main_semicircle_rectangle_ffece8), e.this.dAx.ayN().Ja().getDrawable(e.this.dAF)});
                }
                transitionDrawable.startTransition(200);
                e.this.dAB.setImageDrawable(transitionDrawable);
                if (e.this.dAB != null) {
                    e.this.dAB.setContentDescription(e.this.isFavorite ? "已订阅" : "订阅");
                }
            }

            @Override // com.ximalaya.ting.android.host.manager.z.a.d
            public void fail(String str) {
                e.this.dAD = false;
                if (e.this.azQ() != null) {
                    e.this.azQ().avT();
                }
                com.ximalaya.ting.android.framework.g.g.fz(str);
            }
        });
        AutoTraceHelper.d(this.dAB, "");
    }

    @Override // com.ximalaya.ting.android.host.manager.z.a.b
    public void b(boolean z, long j) {
        if (azJ() && j == this.dAy.getId()) {
            Album album = this.dAy;
            if (album instanceof AlbumM) {
                ((AlbumM) album).setFavorite(z);
            }
            int i = z ? this.dAG : this.dAF;
            com.ximalaya.ting.lite.main.play.a.c cVar = this.dAx;
            if (cVar == null || cVar.getContext() == null || this.dAx.getContext().getResources() == null) {
                return;
            }
            this.dAB.setImageDrawable(this.dAx.getContext().getResources().getDrawable(i));
            this.dAB.setContentDescription(z ? "已订阅" : "订阅");
        }
    }
}
