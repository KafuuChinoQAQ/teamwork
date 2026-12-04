package com.ximalaya.ting.android.host.manager.share;

import android.graphics.Bitmap;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.track.Track;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    public long activityId;
    public long albumId;
    public Bitmap auJ;
    public String audioUrl;
    public long categoryId;
    private AlbumM ciA;
    public com.ximalaya.ting.android.host.model.share.c ciB;
    public String ciC;
    public String ciD;
    public long ciE;
    public long ciF;
    public String ciG;
    public int ciH;
    public int ciI;
    public String ciJ;
    public int ciK;
    public String ciL;
    public String[] ciM;
    public int ciN;
    public String ciO;
    public String ciP;
    public Track ciz;
    public long communityId;
    public long feedId;
    public long liveId;
    public String picUrl;
    public long radioId;
    public int rankingListId;
    public long roomId;
    public String title;
    public long topicId;
    public long trackId;
    public long uid;
    public long weikeCourseId;
    public int weikeCourseType;

    public k(int i) {
        this(i, null);
    }

    public k(int i, String str) {
        this.activityId = -1L;
        this.trackId = -1L;
        this.albumId = -1L;
        this.rankingListId = -1;
        this.categoryId = -1L;
        this.ciC = "";
        this.ciG = "";
        this.ciK = -1;
        this.ciN = 1;
        this.ciK = i;
        this.ciL = str;
    }

    public AlbumM Yi() {
        return this.ciA;
    }

    public void c(AlbumM albumM) {
        this.ciA = albumM;
        int i = this.ciK;
        if ((i == 12 || i == 36 || i == 34) && albumM != null && albumM.isPaid() && albumM.isCpsProductExist()) {
            this.ciK = 34;
            this.ciH = 6;
            this.ciI = 3;
        }
    }
}
