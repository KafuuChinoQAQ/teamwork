package com.ximalaya.ting.android.opensdk.player.service;

import android.os.RemoteException;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private IXmDataCallback cLc;
    private PlayableModel cNK;
    private PlayableModel cNL;
    private Map<String, String> cNM;
    private int cNN;
    private int cNO;
    private int cNP;
    private int cNQ;
    private int cNU;
    private int mPlaySource = 1;
    private final List<Track> cNJ = new ArrayList();
    private volatile int cNR = -1;
    private int cNS = -1;
    private a cNT = a.PLAY_MODEL_LIST;
    private boolean cNV = false;
    private boolean cNW = true;
    private boolean cNX = true;
    private int cNY = -1;

    static /* synthetic */ int b(f fVar) {
        int i = fVar.cNO;
        fVar.cNO = i - 1;
        return i;
    }

    static /* synthetic */ int f(f fVar) {
        int i = fVar.cNN;
        fVar.cNN = i + 1;
        return i;
    }

    public boolean alT() {
        return this.cNV;
    }

    public a b(a aVar) {
        this.cNT = aVar;
        return aVar;
    }

    public a alm() {
        return this.cNT;
    }

    public int getPlaySource() {
        if (anp() == null) {
            return 1;
        }
        Track track = (Track) anp();
        if (TextUtils.isEmpty(track.getKind())) {
            return 1;
        }
        if (PlayableModel.KIND_RADIO.endsWith(track.getKind())) {
            this.mPlaySource = 3;
        } else if ("track".endsWith(track.getKind())) {
            this.mPlaySource = 2;
        } else if (PlayableModel.KIND_SCHEDULE.endsWith(track.getKind())) {
            String str = track.getStartTime() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + track.getEndTime();
            if (com.ximalaya.ting.android.opensdk.util.c.lE(str) == 0) {
                this.mPlaySource = 3;
            } else if (com.ximalaya.ting.android.opensdk.util.c.lE(str) == -1) {
                this.mPlaySource = 2;
            }
        }
        return this.mPlaySource;
    }

    public List<Track> alo() {
        return this.cNJ;
    }

    public Map<String, String> getParams() {
        if (this.cNM == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.putAll(this.cNM);
        map.put("pre_page", this.cNO + "");
        map.put("page", this.cNN + "");
        map.put("positive_seq", this.cNX + "");
        map.put("total_page", this.cNQ + "");
        map.put("local_is_asc", this.cNW + "");
        return map;
    }

    public Radio getRadio() {
        PlayableModel playableModel = this.cNK;
        if (playableModel instanceof Radio) {
            return (Radio) playableModel;
        }
        return null;
    }

    public void f(Radio radio) {
        if (radio == null) {
            return;
        }
        if (this.mPlaySource != 3) {
            alO();
            this.mPlaySource = 3;
        }
        if (radio.equals(this.cNK)) {
            return;
        }
        this.cNL = this.cNK;
        this.cNK = radio;
    }

    public void alO() {
        synchronized (this.cNJ) {
            this.cNM = null;
            this.cNJ.clear();
            this.cNN = 0;
            this.cNO = 0;
            this.cNP = 0;
            this.cNQ = 0;
            this.cNR = -1;
            this.cNU = 0;
            this.cNS = -1;
            this.cNK = null;
            this.cNL = null;
            this.cNX = true;
        }
    }

    public void a(Map<String, String> map, List<Track> list) {
        if (map != null) {
            if (map.containsKey("local_is_asc")) {
                this.cNW = Boolean.parseBoolean(map.remove("local_is_asc"));
            } else {
                if (map.containsKey("asc")) {
                    this.cNW = Boolean.parseBoolean(map.get("asc"));
                }
                if (map.containsKey("isAsc")) {
                    this.cNW = Boolean.parseBoolean(map.get("isAsc"));
                }
            }
            if (!map.containsKey("track_base_url")) {
                map = null;
            }
        }
        this.mPlaySource = 2;
        alO();
        synchronized (this.cNJ) {
            this.cNQ = 0;
            this.cNM = map;
            if (this.cNM != null) {
                if (map.containsKey(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)) {
                    map.remove(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID);
                }
                String strRemove = this.cNM.remove("positive_seq");
                if (!TextUtils.isEmpty(strRemove)) {
                    this.cNX = Boolean.valueOf(strRemove).booleanValue();
                }
                if (this.cNM.containsKey("total_page") && this.cNM.get("total_page") != null) {
                    this.cNQ = Integer.valueOf(this.cNM.remove("total_page")).intValue() + 1;
                } else {
                    this.cNQ = 0;
                }
                if (this.cNM.containsKey("count") && this.cNM.get("count") != null) {
                    this.cNP = Integer.valueOf(this.cNM.get("count")).intValue();
                } else {
                    this.cNP = 0;
                }
                if (this.cNP <= 0) {
                    this.cNP = 20;
                }
                if (this.cNM.containsKey("page") && this.cNM.get("page") != null) {
                    this.cNN = Integer.valueOf(this.cNM.get("page")).intValue();
                } else {
                    this.cNN = 0;
                }
                if (this.cNN <= 0) {
                    this.cNN = list.size() / this.cNP;
                }
                if (this.cNM.containsKey("pre_page") && this.cNM.get("pre_page") != null) {
                    this.cNO = Integer.valueOf(this.cNM.get("pre_page")).intValue();
                    if (this.cNO < 0) {
                        this.cNO = 0;
                    }
                } else {
                    this.cNO = 0;
                }
            } else {
                this.cNP = 0;
                this.cNN = 0;
                this.cNO = 0;
            }
            this.cNJ.clear();
            this.cNJ.addAll(list);
            this.cNU = this.cNJ.size();
            if (this.cNJ.contains(this.cNK)) {
                this.cNR = this.cNJ.indexOf(this.cNK);
            } else {
                this.cNR = -1;
            }
        }
    }

    public void aA(List<Track> list) {
        synchronized (this.cNJ) {
            this.cNJ.addAll(list);
            this.cNU = this.cNJ.size();
            if (this.cNJ.contains(this.cNK)) {
                this.cNR = this.cNJ.indexOf(this.cNK);
            }
        }
    }

    public void G(Track track) {
        synchronized (this.cNJ) {
            if (track != null) {
                int iIndexOf = this.cNJ.indexOf(track);
                if (iIndexOf == -1) {
                    this.cNJ.add(this.cNR + 1, track);
                    this.cNU = this.cNJ.size();
                    this.cNY = this.cNR + 1;
                    track.setAddToNextTrack(true);
                } else {
                    this.cNY = iIndexOf;
                }
            }
        }
    }

    public void aB(List<Track> list) {
        synchronized (this.cNJ) {
            this.cNJ.addAll(0, list);
            this.cNU = this.cNJ.size();
            if (this.cNJ.contains(this.cNK)) {
                this.cNR = this.cNJ.indexOf(this.cNK);
            }
        }
    }

    public int anm() {
        return this.cNU;
    }

    public void a(int i, Track track) {
        Track track2 = alo().get(i);
        if (track2 != null) {
            track2.updateBaseInfoByTrack(track);
        } else {
            alo().set(i, track);
        }
        PlayableModel playableModel = this.cNK;
        if (playableModel == null || track == null || playableModel.getDataId() != track.getDataId()) {
            return;
        }
        PlayableModel playableModel2 = this.cNK;
        if (playableModel2 instanceof Track) {
            ((Track) playableModel2).updateBaseInfoByTrack(track);
        } else {
            this.cNK = track;
        }
    }

    public int fj(boolean z) {
        int i = this.mPlaySource;
        if (i != 3 && i == 2) {
            return fm(z);
        }
        return -1;
    }

    public Track ann() {
        if (this.cNR < 0 || this.cNR + 1 >= this.cNJ.size()) {
            return null;
        }
        return this.cNJ.get(this.cNR + 1);
    }

    public int ano() {
        return anu();
    }

    public int amO() {
        return this.cNR;
    }

    public void mv(int i) {
        this.cNY = -1;
        if (i != this.cNR) {
            this.cNS = this.cNR;
            this.cNR = i;
            this.cNL = this.cNK;
        }
        this.cNK = mx(this.cNR);
        if (my(i + 1)) {
            ant();
        }
        if (mw(i - 1)) {
            ans();
        }
    }

    private boolean mw(int i) {
        if (this.cNM == null || i - com.ximalaya.ting.android.opensdk.player.c.a.cNj > 0 || !anq()) {
            return false;
        }
        com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "needLoadNextPage currPage:" + this.cNN + ", currPageSize:" + this.cNP + ", next:" + i);
        return true;
    }

    public PlayableModel anp() {
        return this.cNK;
    }

    public PlayableModel mx(int i) {
        List<Track> list = this.cNJ;
        if (list == null || list.size() <= 0 || i < 0 || i >= this.cNJ.size()) {
            return null;
        }
        return this.cNJ.get(i);
    }

    public boolean alc() {
        return this.cNW;
    }

    public synchronized boolean alb() {
        this.cNW = !this.cNW;
        this.cNX = this.cNX ? false : true;
        if (this.cNJ != null && this.cNJ.size() > 0) {
            Collections.reverse(this.cNJ);
            if (this.cNK != null) {
                this.cNR = this.cNJ.indexOf(this.cNK);
            }
            if (this.cNL != null) {
                this.cNS = this.cNJ.indexOf(this.cNL);
            }
        }
        return true;
    }

    public void fk(boolean z) {
        if (!this.cNX && !z) {
            fl(true);
            return;
        }
        if (!anr()) {
            IXmDataCallback iXmDataCallback = this.cLc;
            if (iXmDataCallback != null) {
                try {
                    iXmDataCallback.a(null, false, this.cNX);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (this.cNM != null && !this.cNV) {
            ant();
        } else {
            d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", this.cNX);
        }
    }

    public void fl(boolean z) {
        boolean z2 = true;
        if (!this.cNX && !z) {
            fk(true);
            return;
        }
        if (!anq()) {
            IXmDataCallback iXmDataCallback = this.cLc;
            if (iXmDataCallback != null) {
                try {
                    if (this.cNX) {
                        z2 = false;
                    }
                    iXmDataCallback.a(null, false, z2);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (this.cNM != null && !this.cNV) {
            ans();
        } else {
            d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", true ^ this.cNX);
        }
    }

    protected boolean anq() {
        int i;
        int i2 = this.cNQ;
        return i2 > 0 && (i = this.cNO) < i2 && i > 0;
    }

    protected boolean anr() {
        int i = this.cNQ;
        return i > 0 && this.cNN < i;
    }

    public void a(IXmDataCallback iXmDataCallback) {
        this.cLc = iXmDataCallback;
    }

    private void ans() {
        Map<String, String> map;
        com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "loadPrePageSync");
        if (this.cNV || (map = this.cNM) == null) {
            d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", true ^ this.cNX);
            return;
        }
        this.cNV = true;
        map.put("page", "" + this.cNO);
        if (!this.cNM.containsKey("count")) {
            this.cNM.put("count", "20");
        }
        com.ximalaya.ting.android.opensdk.b.b.a(this.cNM, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.a>() { // from class: com.ximalaya.ting.android.opensdk.player.service.f.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.opensdk.model.track.a aVar) {
                com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "getTrackList 获取播放器下一页数据");
                f.this.cNV = false;
                boolean z = true;
                if (aVar == null) {
                    f fVar = f.this;
                    fVar.d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", true ^ fVar.cNX);
                    return;
                }
                f.this.cNQ = aVar.getTotalPage();
                List<Track> tracks = aVar.getTracks();
                if (tracks == null || tracks.size() == 0) {
                    f fVar2 = f.this;
                    fVar2.d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", true ^ fVar2.cNX);
                    return;
                }
                f.b(f.this);
                synchronized (f.this.cNJ) {
                    if (!f.this.cNJ.containsAll(tracks)) {
                        if (f.this.cNX) {
                            f.this.cNJ.addAll(0, tracks);
                            f.this.cNR += tracks.size();
                        } else {
                            Collections.reverse(tracks);
                            f.this.cNJ.addAll(tracks);
                        }
                    }
                }
                f fVar3 = f.this;
                fVar3.cNU = fVar3.cNJ.size();
                boolean zAnq = f.this.anq();
                if (f.this.cLc != null) {
                    try {
                        IXmDataCallback iXmDataCallback = f.this.cLc;
                        if (f.this.cNX) {
                            z = false;
                        }
                        iXmDataCallback.a(tracks, zAnq, z);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        f fVar4 = f.this;
                        fVar4.d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", fVar4.cNX);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "getTrackList 获取播放器下一页数据 onError " + i + ", " + str);
                f.this.cNV = false;
                f fVar = f.this;
                fVar.d(i, str, fVar.cNX ^ true);
            }
        }, "getTrackListM");
    }

    private void ant() {
        Map<String, String> map;
        com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "loadNextPageSync");
        if (this.cNV || (map = this.cNM) == null) {
            d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", this.cNX);
            return;
        }
        this.cNV = true;
        map.put("page", "" + (this.cNN + 1));
        if (!this.cNM.containsKey("count")) {
            this.cNM.put("count", "20");
        }
        com.ximalaya.ting.android.opensdk.b.b.a(this.cNM, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.opensdk.model.track.a>() { // from class: com.ximalaya.ting.android.opensdk.player.service.f.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.opensdk.model.track.a aVar) {
                f.this.cNV = false;
                com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "getTrackList 获取播放器下一页数据");
                if (aVar == null) {
                    f fVar = f.this;
                    fVar.d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", fVar.cNX);
                    return;
                }
                f.this.cNQ = aVar.getTotalPage();
                List<Track> tracks = aVar.getTracks();
                if (tracks == null || tracks.size() == 0) {
                    f fVar2 = f.this;
                    fVar2.d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", fVar2.cNX);
                    return;
                }
                f.f(f.this);
                if (!(aVar instanceof com.ximalaya.ting.android.opensdk.model.track.c) || !((com.ximalaya.ting.android.opensdk.model.track.c) aVar).isRepeatless()) {
                    synchronized (f.this.cNJ) {
                        if (!f.this.cNJ.containsAll(tracks)) {
                            if (f.this.cNX) {
                                f.this.cNJ.addAll(tracks);
                            } else {
                                Collections.reverse(tracks);
                                f.this.cNJ.addAll(0, tracks);
                                f.this.cNR += tracks.size();
                            }
                            f.this.cNU = f.this.cNJ.size();
                        }
                    }
                } else {
                    synchronized (f.this.cNJ) {
                        Iterator<Track> it = tracks.iterator();
                        while (it.hasNext()) {
                            int iIndexOf = f.this.cNJ.indexOf(it.next());
                            if (iIndexOf != -1) {
                                f.this.cNJ.remove(iIndexOf);
                            }
                        }
                        f.this.cNJ.addAll(tracks);
                        f.this.cNU = f.this.cNJ.size();
                        f.this.cNR = f.this.cNJ.indexOf(f.this.cNK);
                    }
                }
                boolean zAnr = f.this.anr();
                if (f.this.cLc != null) {
                    try {
                        f.this.cLc.a(tracks, zAnr, f.this.cNX);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        f fVar3 = f.this;
                        fVar3.d(TbsListener.ErrorCode.INFO_CODE_BASE, "加载失败", fVar3.cNX);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "getTrackList 获取播放器下一页数据 onError " + i + ", " + str);
                f.this.cNV = false;
                f fVar = f.this;
                fVar.d(i, str, fVar.cNX);
            }
        }, "getTrackListM");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i, String str, boolean z) {
        IXmDataCallback iXmDataCallback = this.cLc;
        if (iXmDataCallback != null) {
            try {
                iXmDataCallback.c(i, str, z);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    private boolean my(int i) {
        if (this.cNM == null || com.ximalaya.ting.android.opensdk.player.c.a.cNj + i < this.cNU || !anr()) {
            return false;
        }
        com.ximalaya.ting.android.xmutil.d.i("XmPlayListControl", "needLoadNextPage currPage:" + this.cNN + ", currPageSize:" + this.cNP + ", next:" + i);
        return true;
    }

    private int fm(boolean z) {
        int i = this.cNY;
        if (i != -1) {
            return i;
        }
        a aVar = this.cNT;
        if (z && aVar == a.PLAY_MODEL_SINGLE_LOOP) {
            aVar = a.PLAY_MODEL_LIST;
        }
        switch (aVar) {
            case PLAY_MODEL_LIST:
                int i2 = this.cNR + 1;
                if (my(i2)) {
                    ant();
                }
                if (i2 < this.cNU) {
                    return i2;
                }
                return -1;
            case PLAY_MODEL_LIST_LOOP:
                int i3 = this.cNR + 1;
                if (my(i3)) {
                    ant();
                }
                if (i3 < this.cNU) {
                    return i3;
                }
                return 0;
            case PLAY_MODEL_SINGLE_LOOP:
                return this.cNR;
            case PLAY_MODEL_RANDOM:
                double dRandom = Math.random();
                double d = this.cNU;
                Double.isNaN(d);
                int i4 = (int) (dRandom * d);
                int i5 = this.cNR;
                return i4;
            default:
                return -1;
        }
    }

    private int anu() {
        a aVar = this.cNT;
        if (aVar == a.PLAY_MODEL_SINGLE_LOOP) {
            aVar = a.PLAY_MODEL_LIST;
        }
        switch (aVar) {
            case PLAY_MODEL_LIST:
                int i = this.cNR - 1;
                if (mw(i)) {
                    ans();
                }
                if (i >= 0) {
                    return i;
                }
                return -1;
            case PLAY_MODEL_LIST_LOOP:
                int i2 = this.cNR - 1;
                if (mw(i2)) {
                    ans();
                }
                if (i2 < 0) {
                    i2 = this.cNU - 1;
                }
                return i2;
            case PLAY_MODEL_SINGLE_LOOP:
                return this.cNR;
            case PLAY_MODEL_RANDOM:
                double dRandom = Math.random();
                double d = this.cNU;
                Double.isNaN(d);
                int i3 = (int) (dRandom * d);
                int i4 = this.cNR;
                return i3;
            default:
                return -1;
        }
    }

    public void mg(int i) {
        List<Track> list = this.cNJ;
        if (list == null || list.size() < i) {
            return;
        }
        this.cNJ.remove(i);
        switch (this.cNT) {
            case PLAY_MODEL_LIST:
            case PLAY_MODEL_LIST_LOOP:
                if (i <= this.cNR) {
                    this.cNR--;
                }
                break;
            case PLAY_MODEL_SINGLE:
                if (i <= this.cNR) {
                    this.cNR--;
                }
                break;
        }
        this.cNU--;
    }

    public enum a {
        PLAY_MODEL_SINGLE,
        PLAY_MODEL_SINGLE_LOOP,
        PLAY_MODEL_LIST,
        PLAY_MODEL_LIST_LOOP,
        PLAY_MODEL_RANDOM;

        public static a mz(int i) {
            if (i == PLAY_MODEL_SINGLE.ordinal()) {
                return PLAY_MODEL_SINGLE;
            }
            if (i == PLAY_MODEL_SINGLE_LOOP.ordinal()) {
                return PLAY_MODEL_SINGLE_LOOP;
            }
            if (i == PLAY_MODEL_LIST.ordinal()) {
                return PLAY_MODEL_LIST;
            }
            if (i == PLAY_MODEL_LIST_LOOP.ordinal()) {
                return PLAY_MODEL_LIST_LOOP;
            }
            if (i == PLAY_MODEL_RANDOM.ordinal()) {
                return PLAY_MODEL_RANDOM;
            }
            return PLAY_MODEL_LIST;
        }
    }
}
