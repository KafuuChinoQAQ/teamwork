package com.ximalaya.ting.android.opensdk.player.d;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.RemoteControlClient;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.SystemClock;
import com.vivo.push.util.VivoPushException;
import com.ximalaya.ting.android.opensdk.a.b;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.player.service.h;
import com.ximalaya.ting.android.opensdk.util.e;
import com.ximalaya.ting.android.player.m;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String TAG = "a";
    private AudioManager bMN;
    private MediaSession cNk;
    private RemoteControlClient cNl;
    private ComponentName cNm;
    private WireControlReceiver cNn = new WireControlReceiver();
    private Context mContext;

    public a(Context context) {
        this.mContext = context;
        this.bMN = (AudioManager) context.getSystemService("audio");
    }

    public void amG() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
        intentFilter.setPriority(VivoPushException.REASON_CODE_ACCESS);
        try {
            this.mContext.registerReceiver(this.cNn, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                this.cNk = new MediaSession(this.mContext, "MusicService");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            MediaSession mediaSession = this.cNk;
            if (mediaSession != null) {
                mediaSession.setCallback(new MediaSession.Callback() { // from class: com.ximalaya.ting.android.opensdk.player.d.a.1
                    @Override // android.media.session.MediaSession.Callback
                    public boolean onMediaButtonEvent(Intent intent) {
                        a.this.cNn.onReceive(a.this.mContext, intent);
                        return super.onMediaButtonEvent(intent);
                    }
                });
                this.cNk.setFlags(3);
            }
        }
    }

    public void release() {
        Context context;
        AudioManager audioManager;
        AudioManager audioManager2;
        MediaSession mediaSession;
        if (Build.VERSION.SDK_INT >= 21 && (mediaSession = this.cNk) != null) {
            try {
                mediaSession.setActive(false);
                this.cNk.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ComponentName componentName = this.cNm;
        if (componentName != null && (audioManager2 = this.bMN) != null) {
            try {
                audioManager2.unregisterMediaButtonEventReceiver(componentName);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        RemoteControlClient remoteControlClient = this.cNl;
        if (remoteControlClient != null && (audioManager = this.bMN) != null) {
            try {
                audioManager.unregisterRemoteControlClient(remoteControlClient);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        WireControlReceiver wireControlReceiver = this.cNn;
        if (wireControlReceiver == null || (context = this.mContext) == null) {
            return;
        }
        try {
            context.unregisterReceiver(wireControlReceiver);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void amH() {
        RemoteControlClient remoteControlClient;
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21 && this.cNk != null) {
            this.cNk.setPlaybackState(new PlaybackState.Builder().setActions(1847L).setState(3, xmPlayerServiceAnZ.amP(), 1.0f).build());
        }
        if (Build.VERSION.SDK_INT < 18 || (remoteControlClient = this.cNl) == null) {
            return;
        }
        remoteControlClient.setPlaybackState(3, xmPlayerServiceAnZ.amP(), 1.0f);
    }

    private void a(MediaSession mediaSession) {
        if (mediaSession != null && Build.VERSION.SDK_INT >= 21) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            try {
                intent.setComponent(new ComponentName(this.mContext, (Class<?>) WireControlReceiver.class));
                mediaSession.setMediaButtonReceiver(PendingIntent.getBroadcast(this.mContext.getApplicationContext(), 0, intent, 0));
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setUsage(1).setContentType(2);
                mediaSession.setPlaybackToLocal(builder.build());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ama() {
        final Track track;
        if (Build.VERSION.SDK_INT >= 14) {
            this.cNm = new ComponentName(this.mContext.getPackageName(), WireControlReceiver.class.getName());
            try {
                this.bMN.registerMediaButtonEventReceiver(this.cNm);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(this.cNm);
            this.cNl = new RemoteControlClient(PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728));
            try {
                this.bMN.registerRemoteControlClient(this.cNl);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.cNl.setTransportControlFlags(669);
            amI();
            RemoteControlClient remoteControlClient = this.cNl;
            if (remoteControlClient != null) {
                remoteControlClient.setPlaybackState(3);
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            PlaybackState playbackStateBuild = new PlaybackState.Builder().setActions(1847L).setState(3, 0L, 1.0f, SystemClock.elapsedRealtime()).build();
            MediaSession mediaSession = this.cNk;
            if (mediaSession != null) {
                a(mediaSession);
                this.cNk.setActive(true);
                this.cNk.setPlaybackState(playbackStateBuild);
            }
            final XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ == null || (track = (Track) xmPlayerServiceAnZ.aoh().anp()) == null) {
                return;
            }
            e.a(this.mContext, track, 0, 0, new e.b() { // from class: com.ximalaya.ting.android.opensdk.player.d.a.2
                @Override // com.ximalaya.ting.android.opensdk.util.e.b
                public void p(Bitmap bitmap) {
                    try {
                        if (Build.VERSION.SDK_INT >= 21) {
                            MediaMetadata.Builder builder = new MediaMetadata.Builder();
                            h hVarFe = h.fe(a.this.mContext);
                            if ((hVarFe != null ? hVarFe.anF() : true) && bitmap != null && !bitmap.isRecycled()) {
                                builder.putBitmap("android.media.metadata.ART", bitmap);
                            }
                            builder.putString("android.media.metadata.TITLE", track.getTrackTitle());
                            if (track.getAlbum() != null) {
                                builder.putString("android.media.metadata.ALBUM", track.getAlbum().getAlbumTitle());
                            }
                            if (track.getAnnouncer() != null) {
                                builder.putString("android.media.metadata.ARTIST", track.getAnnouncer().getNickname());
                            }
                            builder.putLong("android.media.metadata.DURATION", xmPlayerServiceAnZ.getDuration());
                            if (a.this.cNk != null) {
                                a.this.cNk.setMetadata(builder.build());
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    public void amb() {
        RemoteControlClient remoteControlClient;
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 14 && (remoteControlClient = this.cNl) != null) {
            remoteControlClient.setPlaybackState(2);
        }
        if (this.cNk == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        this.cNk.setPlaybackState(new PlaybackState.Builder().setState(2, xmPlayerServiceAnZ.amP(), 1.0f).build());
    }

    public void amc() {
        RemoteControlClient remoteControlClient;
        if (Build.VERSION.SDK_INT >= 14 && (remoteControlClient = this.cNl) != null) {
            remoteControlClient.setPlaybackState(1);
        }
        if (this.cNk == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        this.cNk.setPlaybackState(new PlaybackState.Builder().setState(1, 0L, 1.0f).build());
    }

    private void amI() {
        XmPlayerService xmPlayerServiceAnZ;
        Track track;
        if (this.cNl == null || (xmPlayerServiceAnZ = XmPlayerService.anZ()) == null || xmPlayerServiceAnZ.aoh() == null || (track = (Track) xmPlayerServiceAnZ.aoh().anp()) == null) {
            return;
        }
        final String trackTitle = track.getTrackTitle();
        final String albumTitle = track.getAlbum() != null ? track.getAlbum().getAlbumTitle() : "";
        final String nickname = track.getAnnouncer() != null ? track.getAnnouncer().getNickname() : "";
        final long duration = xmPlayerServiceAnZ.getDuration();
        e.a(this.mContext, track, 0, 0, new e.b() { // from class: com.ximalaya.ting.android.opensdk.player.d.a.3
            @Override // com.ximalaya.ting.android.opensdk.util.e.b
            public void p(Bitmap bitmap) {
                a.this.a(trackTitle, albumTitle, nickname, duration, bitmap);
                if (a.this.cNl != null) {
                    a.this.cNl.setPlaybackState(3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3, long j, Bitmap bitmap) {
        if (this.cNl != null && Build.VERSION.SDK_INT >= 14) {
            RemoteControlClient.MetadataEditor metadataEditorEditMetadata = this.cNl.editMetadata(true);
            metadataEditorEditMetadata.putString(7, str);
            metadataEditorEditMetadata.putString(1, str2);
            metadataEditorEditMetadata.putString(2, str3);
            metadataEditorEditMetadata.putLong(9, j);
            h hVarFe = h.fe(this.mContext);
            boolean zAnF = hVarFe != null ? hVarFe.anF() : true;
            if (zAnF && (bitmap == null || bitmap.isRecycled())) {
                int identifier = this.mContext.getResources().getIdentifier("reflect_player_cover_default", "drawable", this.mContext.getPackageName());
                if (identifier <= 0 && b.isDebug) {
                    throw new RuntimeException("请内置名为player_cover_default资源图片，作为锁屏封面默认图");
                }
                bitmap = BitmapFactory.decodeResource(this.mContext.getResources(), identifier);
            }
            if (zAnF && bitmap != null && !bitmap.isRecycled()) {
                try {
                    metadataEditorEditMetadata.putBitmap(100, bitmap);
                    m.i("kevin_test_notification", "bitmap put to MetadataEditor : " + bitmap);
                } catch (Exception unused) {
                }
            }
            try {
                metadataEditorEditMetadata.apply();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
