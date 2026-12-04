package com.ximalaya.ting.android.downloadservice;

import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private SubordinatedAlbum bpA;
    private int bpB;
    private String bpC;
    private boolean isPaid;

    public SubordinatedAlbum getAlbum() {
        return this.bpA;
    }

    public void setAlbum(SubordinatedAlbum subordinatedAlbum) {
        this.bpA = subordinatedAlbum;
    }

    public int HL() {
        return this.bpB;
    }

    public void jj(int i) {
        this.bpB = i;
    }

    public String toString() {
        return "DownLoadedAlbum [mAlbum=" + this.bpA + ", mDownloadTrackCount=" + this.bpB + "]";
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setPaid(boolean z) {
        this.isPaid = z;
    }

    public void setSerializeStatus(int i) {
        SubordinatedAlbum subordinatedAlbum = this.bpA;
        if (subordinatedAlbum != null) {
            subordinatedAlbum.setSerializeStatus(i);
        }
    }

    public void eC(String str) {
        this.bpC = str;
    }

    public String HM() {
        return this.bpC;
    }
}
