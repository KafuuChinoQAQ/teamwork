package com.ximalaya.ting.android.host.fragment.other;

import android.R;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class PreItingDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Uri Ki;
    private ImageView bIq;
    private TextView bIr;
    private boolean bIu;
    private String bIv;
    private View mV;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PreItingDialogFragment.java", PreItingDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 53);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            int i = com.ximalaya.ting.android.host.a.f.host_dialog_pre_iting;
            ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
            this.mV = (View) com.ximalaya.a.c.Hm().a(new m(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            window.setLayout(com.ximalaya.ting.android.framework.g.b.d(getContext(), 280.0f), -2);
        }
        View view = this.mV;
        if (view != null) {
            this.bIq = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_cover);
            this.bIr = (TextView) this.mV.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title);
            View viewFindViewById = this.mV.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_close);
            View viewFindViewById2 = this.mV.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_continue);
            viewFindViewById.setOnClickListener(new AnonymousClass1());
            viewFindViewById2.setOnClickListener(new AnonymousClass2());
            AutoTraceHelper.d(viewFindViewById2, "");
            AutoTraceHelper.d(viewFindViewById, "");
            loadData();
        }
        return this.mV;
    }

    static final View a(PreItingDialogFragment preItingDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.PreItingDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PreItingDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.PreItingDialogFragment$1", "android.view.View", "v", "", "void"), 64);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            PreItingDialogFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.PreItingDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PreItingDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.PreItingDialogFragment$2", "android.view.View", "v", "", "void"), 70);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            PreItingDialogFragment.this.NN();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void loadData() {
        try {
            if (this.bIu) {
                NP();
            } else {
                NO();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void NO() {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, this.bIv);
        CommonRequestM.getBatchTracks(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.fragment.other.PreItingDialogFragment.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(TrackM trackM) {
                if (!PreItingDialogFragment.this.IX() || trackM == null) {
                    return;
                }
                if (trackM.getCoverUrlMiddle() != null) {
                    com.ximalaya.ting.android.framework.c.h.bZ(PreItingDialogFragment.this.getContext()).a(PreItingDialogFragment.this.bIq, trackM.getCoverUrlMiddle(), -1);
                }
                if (trackM.getTrackTitle() != null) {
                    PreItingDialogFragment.this.bIr.setText(trackM.getTrackTitle());
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                PreItingDialogFragment.this.NN();
            }
        });
    }

    private void NP() {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, this.bIv);
        CommonRequestM.getAlbumSimpleInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.android.host.fragment.other.PreItingDialogFragment.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AlbumM albumM) {
                if (!PreItingDialogFragment.this.IX() || albumM == null) {
                    return;
                }
                if (albumM.getCoverUrlMiddle() != null) {
                    com.ximalaya.ting.android.framework.c.h.bZ(PreItingDialogFragment.this.getContext()).a(PreItingDialogFragment.this.bIq, albumM.getCoverUrlMiddle(), -1);
                }
                if (albumM.getAlbumTitle() != null) {
                    PreItingDialogFragment.this.bIr.setText(albumM.getAlbumTitle());
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                PreItingDialogFragment.this.NN();
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NN() {
        Intent intent = new Intent(getContext(), (Class<?>) MainActivity.class);
        intent.setData(this.Ki);
        startActivity(intent);
        dismiss();
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
