package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.export.external.DexLoader;

/* JADX INFO: loaded from: classes.dex */
class bm extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f3761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private bo f3762b;
    private VideoView c;
    private Context d;
    private String e;

    public bm(Context context) {
        super(context.getApplicationContext());
        this.d = null;
        this.d = context;
    }

    private void b(Bundle bundle, Object obj) {
        boolean zA;
        a();
        if (b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            zA = this.f3762b.a(this.f3761a, bundle, this, obj);
        } else {
            zA = false;
        }
        if (zA) {
            return;
        }
        VideoView videoView = this.c;
        if (videoView != null) {
            videoView.stopPlayback();
        }
        if (this.c == null) {
            this.c = new VideoView(getContext());
        }
        this.e = bundle.getString("videoUrl");
        this.c.setVideoURI(Uri.parse(this.e));
        this.c.setOnErrorListener(this);
        Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
        intent.addFlags(268435456);
        Context applicationContext = getContext().getApplicationContext();
        intent.setPackage(applicationContext.getPackageName());
        applicationContext.startActivity(intent);
    }

    void a() {
        setBackgroundColor(WebView.NIGHT_MODE_COLOR);
        if (this.f3762b == null) {
            s.a(true).a(getContext().getApplicationContext(), false, false);
            bn bnVarA = s.a(true).a();
            DexLoader dexLoaderB = bnVarA != null ? bnVarA.b() : null;
            if (dexLoaderB != null && QbSdk.canLoadVideo(getContext())) {
                this.f3762b = new bo(dexLoaderB);
            }
        }
        bo boVar = this.f3762b;
        if (boVar == null || this.f3761a != null) {
            return;
        }
        this.f3761a = boVar.a(getContext().getApplicationContext());
    }

    public void a(Activity activity) {
        VideoView videoView;
        if (b() || (videoView = this.c) == null) {
            return;
        }
        if (videoView.getParent() == null) {
            Window window = activity.getWindow();
            FrameLayout frameLayout = (FrameLayout) window.getDecorView();
            window.addFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            window.addFlags(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            frameLayout.setBackgroundColor(WebView.NIGHT_MODE_COLOR);
            MediaController mediaController = new MediaController(activity);
            mediaController.setMediaPlayer(this.c);
            this.c.setMediaController(mediaController);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            frameLayout.addView(this.c, layoutParams);
        }
        if (Build.VERSION.SDK_INT >= 8) {
            this.c.start();
        }
    }

    void a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !b() && (videoView2 = this.c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.d = null;
            if (!b() && (videoView = this.c) != null) {
                videoView.stopPlayback();
                this.c = null;
            }
        }
        if (i == 2 && !b()) {
            this.d = activity;
            a(activity);
        }
        if (b()) {
            this.f3762b.a(this.f3761a, activity, i);
        }
    }

    void a(Bundle bundle, Object obj) {
        b(bundle, obj);
    }

    public boolean b() {
        return (this.f3762b == null || this.f3761a == null) ? false : true;
    }

    public void c() {
        if (b()) {
            this.f3762b.a(this.f3761a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.d instanceof Activity) {
                Activity activity = (Activity) this.d;
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            }
            Context context = getContext();
            if (context != null) {
                Toast.makeText(context, "播放失败，请选择其它播放器播放", 1).show();
                Context applicationContext = context.getApplicationContext();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setDataAndType(Uri.parse(this.e), "video/*");
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
