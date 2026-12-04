package com.ximalaya.ting.android.framework.c.a;

import android.content.Context;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.ximalaya.ting.android.routeservice.service.c.b {
    private Context mContext;

    private b() {
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.mContext = context;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void cT(boolean z) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).cT(z);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void a(Radio radio) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).a(radio);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public Track as(long j) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).as(j);
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public Radio at(long j) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).at(j);
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public List<HistoryModel> getTrackList() {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getTrackList();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public int JW() {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).JW();
        }
        return 0;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public List<Radio> JX() {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).JX();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void a(IXmDataChangedCallback iXmDataChangedCallback) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(iXmDataChangedCallback);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void b(IXmDataChangedCallback iXmDataChangedCallback) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).d(iXmDataChangedCallback);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public int au(long j) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            return com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).au(j);
        }
        return 0;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void e(long j, int i) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).e(j, i);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void JY() {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).JY();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void JZ() {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).JZ();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void j(Track track) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).A(track);
        }
    }
}
