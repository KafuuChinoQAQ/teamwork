package com.ximalaya.ting.android.routeservice.service.c;

import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.routeservice.base.IService;
import com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IService {
    int JW();

    List<Radio> JX();

    void JY();

    void JZ();

    void a(Radio radio);

    void a(IXmDataChangedCallback iXmDataChangedCallback);

    Track as(long j);

    Radio at(long j);

    int au(long j);

    void b(IXmDataChangedCallback iXmDataChangedCallback);

    void cT(boolean z);

    void e(long j, int i);

    List<HistoryModel> getTrackList();

    void j(Track track);
}
