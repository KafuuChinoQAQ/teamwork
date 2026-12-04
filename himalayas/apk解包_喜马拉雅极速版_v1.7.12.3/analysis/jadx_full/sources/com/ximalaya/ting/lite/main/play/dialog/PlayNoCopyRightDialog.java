package com.ximalaya.ting.lite.main.play.dialog;

import android.R;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.album.fragment.AlbumRecListFragment;

/* JADX INFO: loaded from: classes2.dex */
public class PlayNoCopyRightDialog extends BaseDialogFragment implements View.OnClickListener {
    public static final String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TextView bzv;
    private TextView dxr;
    private String recSrc = "";
    private String recTrack = "";
    private long trackId;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PlayNoCopyRightDialog.java", PlayNoCopyRightDialog.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 72);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.play.dialog.PlayNoCopyRightDialog", "android.view.View", "v", "", "void"), 98);
    }

    static {
        ajc$preClinit();
        TAG = PlayNoCopyRightDialog.class.getSimpleName();
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.trackId = arguments.getLong("track_id");
            this.recSrc = arguments.getString("rec_src");
            this.recTrack = arguments.getString("rec_track");
        }
        setStyle(com.ximalaya.ting.android.host.a.i.host_share_dialog, com.ximalaya.ting.android.host.a.i.host_share_dialog);
    }

    public static PlayNoCopyRightDialog c(long j, String str, String str2) {
        PlayNoCopyRightDialog playNoCopyRightDialog = new PlayNoCopyRightDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("track_id", j);
        bundle.putString("rec_src", str);
        bundle.putString("rec_track", str2);
        playNoCopyRightDialog.setArguments(bundle);
        return playNoCopyRightDialog;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        Window window = getDialog().getWindow();
        if (window == null) {
            dismissAllowingStateLoss();
            return null;
        }
        int i = com.ximalaya.ting.android.a.a.h.main_dialog_no_copy_right;
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        return (View) com.ximalaya.a.c.Hm().a(new l(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    static final View a(PlayNoCopyRightDialog playNoCopyRightDialog, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.bzv = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
        this.dxr = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_button);
        this.dxr.setOnClickListener(this);
        SpannableString spannableString = new SpannableString("亲，因为版权问题\n该内容已被下架");
        spannableString.setSpan(new AbsoluteSizeSpan(com.ximalaya.ting.android.framework.g.b.e(getContext(), 16.0f)), 8, 16, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#151515")), 8, 16, 33);
        spannableString.setSpan(new AbsoluteSizeSpan(com.ximalaya.ting.android.framework.g.b.e(getContext(), 14.0f)), 0, 8, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, 8, 33);
        spannableString.setSpan(new StyleSpan(1), 8, 16, 33);
        this.bzv.setText(spannableString);
        findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close).setOnClickListener(this);
    }

    static final void a(PlayNoCopyRightDialog playNoCopyRightDialog, View view, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_button) {
                playNoCopyRightDialog.dismiss();
                if (playNoCopyRightDialog.eY() instanceof MainActivity) {
                    Bundle bundleBC = AlbumRecListFragment.bC(playNoCopyRightDialog.trackId);
                    AlbumRecListFragment albumRecListFragment = new AlbumRecListFragment();
                    albumRecListFragment.setArguments(bundleBC);
                    ((MainActivity) playNoCopyRightDialog.eY()).F(albumRecListFragment);
                    return;
                }
                return;
            }
            if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_close) {
                playNoCopyRightDialog.dismiss();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new m(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
