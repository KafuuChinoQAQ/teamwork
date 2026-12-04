package com.ximalaya.ting.lite.main.download;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class h extends com.ximalaya.ting.android.host.adapter.a {
    private long ddL;
    private long dmt;
    private int dmu;
    private int dmv;
    private boolean dmw;

    public h(android.support.v4.app.j jVar, long j, long j2, boolean z) {
        super(jVar);
        this.ddL = j;
        this.dmt = j2;
        this.dmw = z;
    }

    @Override // com.ximalaya.ting.android.host.adapter.a, android.support.v4.view.o
    public int getCount() {
        return this.dmv <= 0 ? 1 : 2;
    }

    @Override // com.ximalaya.ting.android.host.adapter.a, android.support.v4.app.n
    public Fragment bi(int i) {
        if (i != 0) {
            return null;
        }
        DownloadedAlbumTrackListFragment downloadedAlbumTrackListFragmentO = DownloadedAlbumTrackListFragment.o(this.ddL, this.dmt);
        Bundle arguments = downloadedAlbumTrackListFragmentO.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            downloadedAlbumTrackListFragmentO.setArguments(arguments);
        }
        arguments.putBoolean("play_first", this.dmw);
        return downloadedAlbumTrackListFragmentO;
    }

    @Override // android.support.v4.view.o
    public CharSequence bT(int i) {
        if (i == 0) {
            return String.format(Locale.US, "声音(%d)", Integer.valueOf(this.dmu));
        }
        return i == 1 ? String.format(Locale.US, "视频(%d)", Integer.valueOf(this.dmv)) : "";
    }

    public void cF(int i, int i2) {
        this.dmu = i;
        this.dmv = i2;
    }
}
