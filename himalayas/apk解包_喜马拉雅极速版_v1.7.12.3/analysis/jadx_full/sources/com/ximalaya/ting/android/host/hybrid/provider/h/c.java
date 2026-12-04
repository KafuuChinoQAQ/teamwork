package com.ximalaya.ting.android.host.hybrid.provider.h;

import android.media.MediaPlayer;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class c extends MediaPlayer {
    private String bNZ;

    @Override // android.media.MediaPlayer
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super.setDataSource(str);
        this.bNZ = str;
    }

    public String PW() {
        return this.bNZ;
    }

    @Override // android.media.MediaPlayer
    public void reset() {
        super.reset();
        this.bNZ = "";
    }
}
