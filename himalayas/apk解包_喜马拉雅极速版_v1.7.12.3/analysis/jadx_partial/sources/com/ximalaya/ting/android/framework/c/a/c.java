package com.ximalaya.ting.android.framework.c.a;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.player.service.f;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback;
import com.ximalaya.ting.android.routeservice.service.c.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.ximalaya.ting.android.routeservice.service.c.c {
    private m buX;
    private Context mContext;
    private CopyOnWriteArrayList<HistoryModel> buU = null;
    private int buV = 100;
    private List<IXmDataChangedCallback> buW = new CopyOnWriteArrayList();
    private List<d> buY = new ArrayList();
    private volatile int buZ = -2;

    private c() {
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.mContext = context;
        this.buX = new m(this.mContext, "ting_play_private_data", 0);
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.framework.c.a.c.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                c.this.Ka();
                return null;
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ka() {
        boolean zCommit;
        if (!this.buX.getBoolean("history_move_from_ting_data", false)) {
            if (m.fs(this.mContext).contains("history_radio_track_data")) {
                String string = m.fs(this.mContext).getString("history_radio_track_data");
                if (string != null) {
                    zCommit = this.buX.apx().edit().putString("history_radio_track_data", string).commit();
                    if (zCommit) {
                        m.fs(this.mContext).jW("history_radio_track_data");
                    }
                } else {
                    zCommit = true;
                }
                Kd();
            } else {
                if (!ck(this.mContext)) {
                    Kg();
                }
                zCommit = true;
            }
            if (zCommit) {
                this.buX.j("history_move_from_ting_data", true);
                return;
            }
            return;
        }
        Kd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kb() {
        boolean zCommit;
        boolean zCommit2;
        if (this.buX.getBoolean("play_list_move_from_ting_data", false)) {
            return;
        }
        if (m.fs(this.mContext).contains("history_play_index")) {
            zCommit = this.buX.apx().edit().putInt("history_play_index", m.fs(this.mContext).getInt("history_play_index", 0)).commit();
            if (zCommit) {
                m.fs(this.mContext).jW("history_play_index");
            }
        } else {
            zCommit = true;
        }
        if (m.fs(this.mContext).contains("history_play_list")) {
            zCommit2 = this.buX.apx().edit().putString("history_play_list", m.fs(this.mContext).getString("history_play_list")).commit();
            if (zCommit2) {
                m.fs(this.mContext).jW("history_play_list");
            }
        } else {
            zCommit2 = true;
        }
        if (zCommit && zCommit2) {
            this.buX.j("play_list_move_from_ting_data", true);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void JZ() {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.clear();
        Jm();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void cT(boolean z) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return;
        }
        for (HistoryModel historyModel : copyOnWriteArrayList) {
            if (!z || (z && historyModel.isRadio)) {
                historyModel.setDeleted(true);
                historyModel.setDeleteTime(System.currentTimeMillis());
            }
        }
        Jm();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void a(HistoryModel historyModel) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return;
        }
        for (HistoryModel historyModel2 : copyOnWriteArrayList) {
            if (historyModel2.isRadio && historyModel2.getRadio() != null && historyModel.getRadio() != null && historyModel2.getRadio().getDataId() == historyModel.getRadio().getDataId()) {
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "markHistoryDeleted " + historyModel2.getRadio().getRadioName());
                historyModel2.setDeleted(true);
                historyModel2.setDeleteTime(System.currentTimeMillis());
                historyModel.setDeleted(true);
                historyModel.setDeleteTime(historyModel2.getDeleteTime());
            }
            if (!historyModel2.isRadio && historyModel2.getTrack() != null && historyModel.getTrack() != null && historyModel2.getTrack().getDataId() == historyModel.getTrack().getDataId()) {
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "markHistoryDeleted " + historyModel2.getTrack().getTrackTitle());
                historyModel2.setDeleted(true);
                historyModel2.setDeleteTime(System.currentTimeMillis());
                historyModel.setDeleted(true);
                historyModel.setDeleteTime(historyModel2.getDeleteTime());
            }
        }
        Jm();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void a(Radio radio) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return;
        }
        try {
            for (HistoryModel historyModel : copyOnWriteArrayList) {
                if (historyModel.isRadio && historyModel.getRadio().getDataId() == radio.getDataId()) {
                    historyModel.setDeleted(true);
                    historyModel.setDeleteTime(System.currentTimeMillis());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Jm();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public Track as(long j) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        try {
            for (HistoryModel historyModel : copyOnWriteArrayList) {
                if (!historyModel.isRadio && historyModel.getTrack() != null && historyModel.getTrack().getAlbum() != null && historyModel.getTrack().getAlbum().getAlbumId() == j) {
                    return historyModel.getTrack();
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public Radio at(long j) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        try {
            for (HistoryModel historyModel : copyOnWriteArrayList) {
                if (historyModel.isRadio && historyModel.getRadio().getDataId() == j) {
                    return historyModel.getRadio();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public List<HistoryModel> getTrackList() {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            Kd();
        }
        return this.buU;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public int JW() {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return 0;
        }
        return this.buU.size();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public List<Radio> JX() {
        try {
            List<HistoryModel> trackList = getTrackList();
            ArrayList arrayList = new ArrayList();
            for (HistoryModel historyModel : trackList) {
                if (historyModel.isRadio && !historyModel.isDeleted()) {
                    arrayList.add(historyModel.getRadio());
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
            return null;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void b(Radio radio) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null || radio == null) {
            return;
        }
        try {
            for (HistoryModel historyModel : copyOnWriteArrayList) {
                Radio radio2 = historyModel.getRadio();
                if (radio2 != null && radio2.getDataId() == radio.getDataId()) {
                    this.buU.remove(historyModel);
                }
            }
            if (this.buU.size() >= this.buV) {
                this.buU.remove(this.buU.size() - 1);
            }
            HistoryModel historyModel2 = new HistoryModel(radio, false);
            historyModel2.setStartEndTime(System.currentTimeMillis(), System.currentTimeMillis() + 1);
            com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "putRadio " + radio.getRadioName());
            this.buU.add(0, historyModel2);
            Jm();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void e(long j, long j2) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return;
        }
        try {
            for (HistoryModel historyModel : copyOnWriteArrayList) {
                if (historyModel.isRadio && historyModel.getRadio() != null && historyModel.getRadio().getScheduleID() == j) {
                    historyModel.setEndedAt(j2);
                    historyModel.getRadio().setUpdateAt(j2);
                    com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "updateRadioEndTime " + j2);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "addPlayListLoadListener mPlayListLoadState = " + this.buZ);
        synchronized (this.buY) {
            if (this.buZ != -2) {
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "addPlayListLoadListener onLoadFinish mPlayListLoadState = " + this.buZ);
                dVar.ml(this.buZ);
                this.buY.remove(dVar);
            } else {
                this.buY.add(dVar);
            }
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void release() {
        this.buZ = -2;
        synchronized (this.buY) {
            this.buY.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void jo(int i) {
        this.buZ = i;
        com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "updatePlayListLoadState mPlayListLoadState = " + this.buZ);
        synchronized (this.buY) {
            if (this.buY != null && this.buY.size() != 0) {
                Iterator<d> it = this.buY.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "updatePlayListLoadState onLoadFinish mPlayListLoadState = " + this.buZ);
                    next.ml(i);
                    it.remove();
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void j(Track track) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null || track == null) {
            return;
        }
        try {
            for (HistoryModel historyModel : copyOnWriteArrayList) {
                Track track2 = historyModel.getTrack();
                if (track2 != null && track2.getAlbum() != null && track.getAlbum() != null && track2.getAlbum().getAlbumId() == track.getAlbum().getAlbumId() && track2.getAlbum().getAlbumId() > 0) {
                    this.buU.remove(historyModel);
                    break;
                }
            }
            if (this.buU.size() >= this.buV) {
                this.buU.remove(this.buU.size() - 1);
            }
            HistoryModel historyModel2 = new HistoryModel(track, false);
            historyModel2.setDirection(XmPlayerService.anZ().aoh().alc() ? 0 : 1);
            historyModel2.setStartEndTime(System.currentTimeMillis(), System.currentTimeMillis() + 1);
            com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "putSound " + track.getTrackTitle() + "endtime " + historyModel2.getEndedAt());
            this.buU.add(0, historyModel2);
            Jm();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void a(IXmDataChangedCallback iXmDataChangedCallback) {
        List<IXmDataChangedCallback> list = this.buW;
        if (list == null || iXmDataChangedCallback == null) {
            return;
        }
        list.add(iXmDataChangedCallback);
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void b(IXmDataChangedCallback iXmDataChangedCallback) {
        List<IXmDataChangedCallback> list = this.buW;
        if (list == null || iXmDataChangedCallback == null) {
            return;
        }
        list.remove(iXmDataChangedCallback);
    }

    private void Jm() {
        K(this.buU);
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public synchronized void K(List<HistoryModel> list) {
        if (this.buU == null || this.buU != list) {
            this.buU = new CopyOnWriteArrayList<>(list);
        }
        new com.ximalaya.ting.android.opensdk.util.a().a(this.buU, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.framework.c.a.c.2
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "saveDataByList size " + c.this.buU.size());
                c.this.buX.av("history_radio_track_data", str);
                c.this.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSetChanged() {
        com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "notifyDataSetChanged");
        for (IXmDataChangedCallback iXmDataChangedCallback : this.buW) {
            if (iXmDataChangedCallback != null) {
                iXmDataChangedCallback.onDataChanged();
            }
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public int au(long j) {
        List<HistoryModel> trackList = getTrackList();
        if (trackList == null || trackList.size() <= 0) {
            return 0;
        }
        for (HistoryModel historyModel : trackList) {
            if (historyModel.getAlbumId() == j) {
                return historyModel.getDirection();
            }
        }
        return 0;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void e(long j, int i) {
        List<HistoryModel> trackList = getTrackList();
        if (trackList == null || trackList.size() <= 0) {
            return;
        }
        for (HistoryModel historyModel : trackList) {
            if (historyModel.getAlbumId() == j) {
                historyModel.setDirection(i);
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", historyModel.getAlbumTitle() + "set " + i);
                historyModel.setSync(false);
                Jm();
                return;
            }
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void b(HistoryModel historyModel) {
        CopyOnWriteArrayList<HistoryModel> copyOnWriteArrayList = this.buU;
        if (copyOnWriteArrayList == null) {
            return;
        }
        for (HistoryModel historyModel2 : copyOnWriteArrayList) {
            if (historyModel2.isRadio && historyModel2.getRadio() != null && historyModel.getRadio() != null && historyModel2.getRadio().getDataId() > 0 && historyModel2.getRadio().getDataId() == historyModel.getRadio().getDataId()) {
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "deleteLocalHistory " + historyModel2.getRadio().getRadioName());
                this.buU.remove(historyModel2);
                break;
            }
            if (!historyModel2.isRadio && historyModel2.getTrack() != null && historyModel.getTrack() != null && historyModel2.getTrack().getDataId() > 0 && historyModel2.getTrack().getDataId() == historyModel.getTrack().getDataId()) {
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "deleteLocalHistory " + historyModel2.getTrack().getTrackTitle());
                this.buU.remove(historyModel2);
                break;
            }
        }
        Jm();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void Kc() {
        try {
            f fVarAoh = XmPlayerService.anZ().aoh();
            final com.ximalaya.ting.android.opensdk.model.track.a aVar = new com.ximalaya.ting.android.opensdk.model.track.a();
            aVar.setParams(fVarAoh.getParams());
            aVar.setTracks(fVarAoh.alo() != null ? new ArrayList(fVarAoh.alo()) : null);
            if (aVar.getTracks() != null && aVar.getTracks().size() != 0) {
                if (aVar.getParams() != null) {
                    aVar.getParams().put("local_is_asc", String.valueOf(fVarAoh.alc()));
                    com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "savePlayList : local_is_asc  = " + fVarAoh.alc());
                }
                Object obj = aVar.getTracks().get(0);
                if (obj != null && (obj instanceof Track) && PlayableModel.KIND_RADIO.equalsIgnoreCase(((Track) obj).getKind())) {
                    return;
                }
                final int iAmO = fVarAoh.amO();
                new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.framework.c.a.c.3
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Void doInBackground(Void... voidArr) {
                        com.ximalaya.ting.android.opensdk.model.track.a aVar2 = aVar;
                        int size = (aVar2 == null || aVar2.getTracks() == null) ? 0 : aVar.getTracks().size();
                        try {
                            c.this.buX.av("history_play_list", new Gson().toJson(aVar));
                            c.this.buX.m("history_play_index", iAmO);
                            return null;
                        } catch (Exception e) {
                            e.printStackTrace();
                            com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                            if (bVar == null) {
                                return null;
                            }
                            bVar.O("HistoryManager", "commonTrackList:" + size + "savePlayList" + e);
                            return null;
                        } catch (OutOfMemoryError e2) {
                            e2.printStackTrace();
                            com.ximalaya.ting.android.routeservice.service.f.b bVar2 = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                            if (bVar2 == null) {
                                return null;
                            }
                            bVar2.O("HistoryManager", "commonTrackList:" + size + "savePlayList OutOfMemoryError:" + e2);
                            return null;
                        }
                    }
                }.o(new Void[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.c
    public void cU(final boolean z) {
        new j<Void, Void, com.ximalaya.ting.android.opensdk.model.track.a<Track>>() { // from class: com.ximalaya.ting.android.framework.c.a.c.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.opensdk.model.track.a<Track> doInBackground(Void... voidArr) {
                c.this.Kb();
                String string = c.this.buX.getString("history_play_list");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                try {
                    return (com.ximalaya.ting.android.opensdk.model.track.a) new Gson().fromJson(string, new com.google.gson.c.a<com.ximalaya.ting.android.opensdk.model.track.a<Track>>() { // from class: com.ximalaya.ting.android.framework.c.a.c.4.1
                    }.getType());
                } catch (Exception e) {
                    e.printStackTrace();
                    com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                    if (bVar == null) {
                        return null;
                    }
                    bVar.O("HistoryManager", "setHistoryPlayListToPlayer" + e);
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar) {
                int i = c.this.buX.getInt("history_play_index", 0);
                XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
                if (xmPlayerServiceAnZ != null && xmPlayerServiceAnZ.alp() > 0) {
                    if (!z || xmPlayerServiceAnZ.isPlaying()) {
                        return;
                    }
                    xmPlayerServiceAnZ.amL();
                    return;
                }
                if (aVar == null) {
                    c.this.jo(-1);
                    return;
                }
                List<T> tracks = aVar.getTracks();
                if (tracks == 0 || tracks.size() == 0) {
                    c.this.jo(-1);
                    return;
                }
                if (i >= tracks.size() || i < 0) {
                    return;
                }
                XmPlayerService xmPlayerServiceAnZ2 = XmPlayerService.anZ();
                if (xmPlayerServiceAnZ2 == 0) {
                    c.this.jo(-1);
                    return;
                }
                com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", "setPlayListIndex :" + i);
                xmPlayerServiceAnZ2.a(aVar.getParams(), (List<Track>) aVar.getTracks());
                xmPlayerServiceAnZ2.z(i, z);
                c.this.jo(i);
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.b
    public void JY() {
        this.buX.jW("history_play_list");
        this.buX.jW("history_play_index");
    }

    private void Kd() {
        if (this.mContext == null) {
            return;
        }
        String string = this.buX.getString("history_radio_track_data");
        if (!TextUtils.isEmpty(string)) {
            try {
                List list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<HistoryModel>>() { // from class: com.ximalaya.ting.android.framework.c.a.c.5
                }.getType());
                if (list != null) {
                    this.buU = new CopyOnWriteArrayList<>(list);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.buU == null) {
            this.buU = new CopyOnWriteArrayList<>();
        }
    }

    private List<Track> Ke() {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        String string = m.fs(context).getString("history_listener_data");
        if (!TextUtils.isEmpty(string)) {
            try {
                List list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<Track>>() { // from class: com.ximalaya.ting.android.framework.c.a.c.6
                }.getType());
                if (list != null) {
                    return new CopyOnWriteArrayList(list);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private List<Radio> Kf() {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        String string = m.fs(context).getString("history_radio_data");
        if (!TextUtils.isEmpty(string)) {
            try {
                List list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<Radio>>() { // from class: com.ximalaya.ting.android.framework.c.a.c.7
                }.getType());
                if (list != null) {
                    return new CopyOnWriteArrayList(list);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private boolean ck(Context context) {
        if (m.fr(context).getBoolean("has_his_translated", false)) {
            return true;
        }
        m.fr(context).j("has_his_translated", true);
        return false;
    }

    private void Kg() {
        List<Radio> listKf = Kf();
        List<Track> listKe = Ke();
        ArrayList arrayList = new ArrayList();
        if (listKf != null) {
            Iterator<Radio> it = listKf.iterator();
            while (it.hasNext()) {
                arrayList.add(new HistoryModel(it.next(), false));
            }
        }
        if (listKe != null) {
            Iterator<Track> it2 = listKe.iterator();
            while (it2.hasNext()) {
                arrayList.add(new HistoryModel(it2.next(), false));
            }
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList, new Comparator<HistoryModel>() { // from class: com.ximalaya.ting.android.framework.c.a.c.8
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(HistoryModel historyModel, HistoryModel historyModel2) {
                    if (historyModel.getUpdateAt() < historyModel2.getUpdateAt()) {
                        return 1;
                    }
                    return historyModel.getUpdateAt() == historyModel2.getUpdateAt() ? 0 : -1;
                }
            });
            K(arrayList);
        } else if (this.buU == null) {
            this.buU = new CopyOnWriteArrayList<>();
        }
    }
}
