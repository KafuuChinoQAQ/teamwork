package com.ximalaya.ting.lite.main.b;

import android.content.Context;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.ximalaya.ting.android.opensdk.player.service.c {
    public static long dwj;
    private ScheduledFuture cSX;
    private long dwk;
    private ScheduledExecutorService dwl;
    private long dwm;
    private List<a> dwn;
    private Context mContext;

    public interface a {
        void bK(long j);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        return false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    private static class b {
        private static final g dws = new g();
    }

    public static g aye() {
        return b.dws;
    }

    private g() {
        this.dwk = dwj;
        this.dwl = Executors.newScheduledThreadPool(1);
        this.cSX = null;
        this.dwm = 0L;
        this.dwn = new CopyOnWriteArrayList();
    }

    public void init(Context context) {
        this.mContext = context;
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
    }

    private long ayf() {
        Context context = this.mContext;
        if (context == null) {
            return dwj;
        }
        Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(context);
        if (trackEI == null) {
            return dwj;
        }
        return trackEI.getChannelId();
    }

    private void bH(final long j) {
        ScheduledFuture scheduledFuture;
        if (this.dwk != j && (scheduledFuture = this.cSX) != null) {
            scheduledFuture.cancel(true);
        }
        this.cSX = this.dwl.schedule(new Runnable() { // from class: com.ximalaya.ting.lite.main.b.g.1
            @Override // java.lang.Runnable
            public void run() {
                g.this.bJ(j);
            }
        }, 2L, TimeUnit.MINUTES);
    }

    private void ayg() {
        ScheduledFuture scheduledFuture = this.cSX;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.cSX = null;
        this.dwk = dwj;
    }

    private void ayh() {
        ScheduledFuture scheduledFuture = this.cSX;
        if (scheduledFuture == null) {
            return;
        }
        this.dwm = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        this.cSX.cancel(true);
        this.cSX = null;
    }

    private void bI(final long j) {
        long millis;
        ScheduledFuture scheduledFuture = this.cSX;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        if (j != this.dwk) {
            millis = TimeUnit.MINUTES.toMillis(2L);
        } else {
            millis = this.dwm;
        }
        this.cSX = this.dwl.schedule(new Runnable() { // from class: com.ximalaya.ting.lite.main.b.g.2
            @Override // java.lang.Runnable
            public void run() {
                g.this.bJ(j);
            }
        }, millis, TimeUnit.MILLISECONDS);
        this.dwk = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bJ(final long j) {
        List<a> list = this.dwn;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.k(new Runnable() { // from class: com.ximalaya.ting.lite.main.b.g.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = g.this.dwn.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).bK(j);
                }
            }
        });
    }

    public void a(a aVar) {
        this.dwn.add(aVar);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        bI(ayf());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        ayh();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        ayg();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        long channelId = playableModel instanceof Track ? ((Track) playableModel).getChannelId() : dwj;
        long channelId2 = playableModel2 instanceof Track ? ((Track) playableModel2).getChannelId() : dwj;
        if (channelId != channelId2) {
            bH(channelId2);
        }
    }
}
