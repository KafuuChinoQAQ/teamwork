package com.ximalaya.ting.android.routeservice.service.c;

import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface c extends b {
    void K(List<HistoryModel> list);

    void Kc();

    void a(HistoryModel historyModel);

    void a(d dVar);

    void b(HistoryModel historyModel);

    void b(Radio radio);

    void cU(boolean z);

    void e(long j, long j2);

    void release();
}
