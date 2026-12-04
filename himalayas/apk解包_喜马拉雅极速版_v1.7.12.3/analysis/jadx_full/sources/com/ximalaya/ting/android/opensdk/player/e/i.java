package com.ximalaya.ting.android.opensdk.player.e;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.statistic.RecordModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i {
    private static volatile i cRB;
    private static byte[] cfI = new byte[0];
    private d cRC;
    private d cRD;
    private e cRE;
    private boolean cRH;
    public String cRI;
    public Map<String, String> cRJ;
    private long cRL;
    private long cRM;
    private boolean cRN;
    private Track cRO;
    private boolean cRP;
    private int cRQ;
    private Context mContext;
    public String xmUploadPlayResource;
    private RecordModel cRF = null;
    private boolean cRG = false;
    private int cRK = 0;
    private long cRR = 0;

    private i() {
        init();
    }

    private void init() {
        com.ximalaya.ting.android.opensdk.player.service.i.anG();
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public static i apu() {
        if (cRB == null) {
            synchronized (cfI) {
                if (cRB == null) {
                    cRB = new i();
                }
            }
        }
        return cRB;
    }

    public void a(e eVar) {
        this.cRE = eVar;
    }

    public boolean cv(int i, int i2) {
        int i3 = i - this.cRK;
        this.cRK = i;
        if (Math.abs(i3) > 1200) {
            this.cRH = true;
        } else {
            this.cRH = false;
        }
        return this.cRH;
    }

    public void y(int i, int i2, int i3) {
        int i4 = i != 0 ? (i * i2) / 100 : 0;
        if (i3 <= 15000 || i3 >= i2 - 15000 || i <= 5) {
            return;
        }
        if (i3 >= i4) {
            this.cRN = true;
            if (this.cRH) {
                return;
            }
            this.cRL = System.currentTimeMillis();
            return;
        }
        if (i3 >= i4 + 3000 || !this.cRN) {
            return;
        }
        this.cRM = System.currentTimeMillis();
        long j = this.cRL;
        if (j != 0) {
            long j2 = this.cRM - j;
            d dVar = this.cRC;
            if (dVar != null) {
                dVar.j(14, Long.valueOf(j2));
            }
            this.cRN = false;
        }
    }

    public void a(Track track, int i, int i2) {
        Track track2 = this.cRO;
        if (track2 != null && track2.getDataId() == track.getDataId()) {
            this.cRQ += i2;
            return;
        }
        d dVarG = f.apk().g(1, track);
        if (dVarG != null) {
            dVarG.j(7, Integer.valueOf(i));
            dVarG.j(8, Integer.valueOf(i2));
            dVarG.apg();
        }
    }

    public void mt(int i) {
        d dVar = this.cRC;
        if (dVar != null) {
            dVar.j(28, Integer.valueOf(i));
        }
    }

    public Map<String, String> ana() {
        d dVar = this.cRD;
        if (dVar != null) {
            return dVar.getParams();
        }
        return null;
    }

    public void mu(int i) {
        d dVar = this.cRC;
        if (dVar != null) {
            dVar.j(29, Integer.valueOf(i));
        }
    }

    public void a(Track track, boolean z, int i, String str, int i2) {
        d dVarG;
        if (track == null) {
            return;
        }
        this.cRG = true;
        if (this.cRO == null || this.cRC == null || track.getDataId() != this.cRO.getDataId() || (track.getDataId() == this.cRO.getDataId() && XmPlayerService.anZ() != null && XmPlayerService.anZ().aoq() == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_SINGLE_LOOP)) {
            this.cRO = track;
            this.cRP = false;
            this.cRN = false;
            this.cRL = 0L;
            this.cRM = 0L;
            com.ximalaya.ting.android.opensdk.player.service.i.anG();
            if (PlayableModel.KIND_SCHEDULE.equals(track.getKind()) || PlayableModel.KIND_RADIO.equals(track.getKind())) {
                if (track.getExtra()) {
                    this.cRC = f.apk().g(5, track);
                } else {
                    if (com.ximalaya.ting.android.opensdk.util.c.lE(track.getStartTime() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + track.getEndTime()) != 0) {
                        this.cRP = true;
                        this.cRC = f.apk().g(1, track);
                    } else {
                        this.cRC = f.apk().g(3, track);
                    }
                }
            } else if ("track".equals(track.getKind()) || PlayableModel.KIND_TTS.equals(track.getKind())) {
                this.cRP = true;
                this.cRC = f.apk().g(1, track);
            } else if (PlayableModel.KIND_LIVE_FLV.equals(track.getKind())) {
                this.cRP = true;
                this.cRC = f.apk().g(11, track);
            }
            try {
                if (this.cRC != null) {
                    this.cRC.j(9, Integer.valueOf(z ? 0 : 1));
                    this.cRC.j(12, Long.valueOf(System.currentTimeMillis()));
                    if (!TextUtils.isEmpty(str)) {
                        this.cRC.j(11, str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            d dVar = this.cRC;
            if (dVar != null) {
                if (i2 == 0) {
                    i2 = 4;
                }
                dVar.j(37, Integer.valueOf(i2));
            }
            if (M(track)) {
                d dVarG2 = f.apk().g(0, track);
                if (dVarG2 != null) {
                    dVarG2.apg();
                }
            } else if (N(track)) {
                d dVarG3 = f.apk().g(2, track);
                if (dVarG3 != null) {
                    dVarG3.apg();
                }
            } else if (O(track) && (dVarG = f.apk().g(4, track)) != null) {
                dVarG.apg();
            }
        }
        if (!this.cRP) {
            com.ximalaya.ting.android.opensdk.player.service.i.cOJ = System.currentTimeMillis();
        } else {
            com.ximalaya.ting.android.opensdk.player.service.i.cOJ = i;
        }
    }

    public void a(long j, float f) {
        d dVar = this.cRC;
        if (dVar != null) {
            try {
                dVar.j(8, Integer.valueOf((int) (j / 1000)));
                this.cRC.j(32, Integer.valueOf((int) (f / 1000.0f)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(Track track, int i) {
        long time;
        long jCurrentTimeMillis;
        if (track == null || this.cRC == null || !this.cRG) {
            return;
        }
        int duration = 0;
        this.cRG = false;
        if (this.cRP) {
            time = 0;
            jCurrentTimeMillis = 0;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy:MM:dd:HH:mm", Locale.getDefault());
            if (TextUtils.isEmpty(track.getStartTime()) || TextUtils.isEmpty(track.getEndTime())) {
                time = 0;
                jCurrentTimeMillis = 0;
            } else {
                try {
                    time = simpleDateFormat.parse(track.getStartTime()).getTime();
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } catch (ParseException e) {
                        e = e;
                        e.printStackTrace();
                        jCurrentTimeMillis = 0;
                    }
                } catch (ParseException e2) {
                    e = e2;
                    time = 0;
                }
            }
            this.cRC.j(17, Long.valueOf(track.getProgramId()));
            this.cRC.j(18, Long.valueOf(track.getScheduleId()));
        }
        int i2 = (int) com.ximalaya.ting.android.opensdk.player.service.i.cjd;
        long j = i2;
        this.cRR += j;
        this.mContext.getSharedPreferences("total_play_sec", 4).edit().putLong("opensdk_key_total_play_millisec", this.cRR).apply();
        this.cRC.j(5, Long.valueOf((j / 1000) + ((long) this.cRQ)));
        this.cRQ = 0;
        if (jCurrentTimeMillis == 0) {
            try {
                jCurrentTimeMillis = new SimpleDateFormat("yy:MM:dd:HH:mm", Locale.getDefault()).parse(track.getEndTime()).getTime();
            } catch (Exception unused) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        this.cRC.j(19, Long.valueOf(jCurrentTimeMillis));
        if (!this.cRP) {
            long j2 = jCurrentTimeMillis - time;
            if (j2 != 0) {
                duration = (int) (j / j2);
            }
        } else if (track.getDuration() != 0) {
            duration = i2 / track.getDuration();
        }
        this.cRC.j(20, Long.valueOf((((long) duration) * track.getDownloadSize()) / 1000));
        if (!TextUtils.isEmpty(track.getRecSrc())) {
            this.cRC.j(21, track.getRecSrc());
            this.cRC.j(22, track.getRecTrack());
        } else if (track.getAlbum() != null) {
            this.cRC.j(21, track.getAlbum().getRecSrc());
            this.cRC.j(22, track.getAlbum().getRecTrack());
        }
        this.cRC.j(10, Integer.valueOf(track.getPlaySource()));
        RecordModel recordModel = this.cRF;
        if (recordModel != null) {
            this.cRC.j(23, Integer.valueOf(recordModel.getType()));
            this.cRC.j(24, Integer.valueOf(this.cRF.getDevice()));
            this.cRC.j(25, this.cRF.getDeviceName());
        }
        if (TextUtils.isEmpty(this.xmUploadPlayResource)) {
            this.xmUploadPlayResource = this.cRI;
        }
        this.cRC.j(26, this.xmUploadPlayResource);
        this.cRC.j(7, Integer.valueOf(i / 1000));
        Ny();
        if (this.cRC != null) {
            if (track.getType() == 4) {
                this.cRD = this.cRC;
                f.apk().b(this.cRD);
            } else {
                this.cRC.apg();
            }
            this.cRC = null;
        }
        apv();
        com.ximalaya.ting.android.opensdk.player.service.i.anG();
    }

    private void apv() {
        if (TextUtils.equals(this.cRI, this.xmUploadPlayResource) || TextUtils.isEmpty(this.cRI)) {
            return;
        }
        this.xmUploadPlayResource = this.cRI;
    }

    private void Ny() {
        Map<String, String> map = this.cRJ;
        if (map == null || this.cRC == null || !map.containsKey("tid")) {
            return;
        }
        this.cRC.j(27, this.cRJ.get("tid"));
    }

    public void release() {
        synchronized (cfI) {
            com.ximalaya.ting.android.opensdk.player.service.i.anG();
            com.ximalaya.ting.android.opensdk.player.service.i.cOJ = 0L;
            if (this.cRE != null) {
                this.cRE.release();
            }
        }
    }

    public void a(RecordModel recordModel) {
        this.cRF = recordModel;
    }

    private boolean M(Track track) {
        if (track != null) {
            return "track".equals(track.getKind()) || PlayableModel.KIND_TTS.equals(track.getKind());
        }
        return false;
    }

    private boolean N(Track track) {
        return track != null && PlayableModel.KIND_SCHEDULE.equals(track.getKind());
    }

    private boolean O(Track track) {
        return track != null && PlayableModel.KIND_RADIO.equals(track.getKind()) && track.getExtra();
    }

    public void kE(int i) {
        e eVar = this.cRE;
        if (eVar != null) {
            eVar.kE(i);
        }
    }

    public void w(int i, boolean z) {
        e eVar = this.cRE;
        if (eVar != null) {
            eVar.w(i, z);
        }
    }

    public void f(int i, int i2, boolean z) {
        e eVar = this.cRE;
        if (eVar != null) {
            eVar.f(i, i2, z);
        }
    }

    public void Yq() {
        e eVar = this.cRE;
        if (eVar != null) {
            eVar.Yq();
        }
    }

    public void Kj() {
        e eVar = this.cRE;
        if (eVar != null) {
            eVar.Kj();
        }
    }
}
