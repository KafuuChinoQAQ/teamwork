package com.ximalaya.ting.android.host.manager.statistic;

import android.os.HandlerThread;
import com.ximalaya.ting.android.opensdk.model.track.Track;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.ximalaya.ting.android.opensdk.player.e.b {
    private HandlerThread bPL;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ximalaya.ting.android.opensdk.player.e.b
    public com.ximalaya.ting.android.opensdk.player.e.d g(int i, Object obj) {
        HandlerThread handlerThread = this.bPL;
        if (handlerThread == null) {
            return null;
        }
        if (i != 11) {
            switch (i) {
                case 0:
                    if (obj != null && (obj instanceof Track)) {
                        return new h(handlerThread.getLooper(), (Track) obj);
                    }
                    break;
                case 1:
                    if (obj != null && (obj instanceof Track)) {
                        return new i(handlerThread.getLooper(), (Track) obj);
                    }
                    if (obj != null && (obj instanceof com.ximalaya.ting.android.opensdk.model.history.a)) {
                        return new i(this.bPL.getLooper(), (com.ximalaya.ting.android.opensdk.model.history.a) obj);
                    }
                    break;
                case 2:
                    if (obj != null && (obj instanceof Track)) {
                        return new f(handlerThread.getLooper(), (Track) obj);
                    }
                    break;
                case 3:
                    if (obj != null && (obj instanceof Track)) {
                        return new g(handlerThread.getLooper(), (Track) obj);
                    }
                    if (obj != null && (obj instanceof com.ximalaya.ting.android.opensdk.model.history.a)) {
                        return new g(this.bPL.getLooper(), (com.ximalaya.ting.android.opensdk.model.history.a) obj);
                    }
                    break;
                case 4:
                    if (obj != null && (obj instanceof Track)) {
                        return new a(handlerThread.getLooper(), (Track) obj);
                    }
                    break;
                case 5:
                    if (obj != null && (obj instanceof Track)) {
                        return new b(handlerThread.getLooper(), (Track) obj);
                    }
                    if (obj != null && (obj instanceof com.ximalaya.ting.android.opensdk.model.history.a)) {
                        return new b(this.bPL.getLooper(), (com.ximalaya.ting.android.opensdk.model.history.a) obj);
                    }
                    break;
            }
        } else {
            if (obj != null && (obj instanceof Track)) {
                return new d(handlerThread.getLooper(), (Track) obj);
            }
            if (obj != null && (obj instanceof com.ximalaya.ting.android.opensdk.model.history.a)) {
                return new d(this.bPL.getLooper(), (com.ximalaya.ting.android.opensdk.model.history.a) obj);
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.b
    public void a(HandlerThread handlerThread) {
        this.bPL = handlerThread;
    }
}
