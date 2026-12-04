package com.ximalaya.ting.android.host.manager.q;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.util.a.g;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static volatile c ceF;
    private Map<String, Track> ceH;
    private Gson ceG = null;
    private long ceJ = -1;
    private l ceI = new l(BaseApplication.getMyApplicationContext(), "lite_one_key_listener_history");

    public interface a<T> {
        void bn(T t);
    }

    private c() {
    }

    public static c Xx() {
        if (ceF == null) {
            synchronized (c.class) {
                if (ceF == null) {
                    ceF = new c();
                }
            }
        }
        return ceF;
    }

    public void x(final Track track) {
        if (track.getPlaySource() != 31) {
            return;
        }
        final long channelId = track.getChannelId();
        if (channelId <= 0) {
            return;
        }
        b(new a<Map<String, Track>>() { // from class: com.ximalaya.ting.android.host.manager.q.c.1
            @Override // com.ximalaya.ting.android.host.manager.q.c.a
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public void bn(Map<String, Track> map) {
                if (c.this.ceH == null) {
                    c.this.ceH = new ConcurrentHashMap();
                }
                c.this.ceH.put(String.valueOf(channelId), track);
                c.this.ceJ = channelId;
                g.a(c.this.ceH, new g.a() { // from class: com.ximalaya.ting.android.host.manager.q.c.1.1
                    @Override // com.ximalaya.ting.android.host.util.a.g.a
                    public void hs(String str) {
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        c.this.ceI.av("sp_key_one_key_listener_play_history", str);
                    }
                });
            }
        });
    }

    public void a(final long j, final a<Track> aVar) {
        a(new a<Map<String, Track>>() { // from class: com.ximalaya.ting.android.host.manager.q.c.2
            @Override // com.ximalaya.ting.android.host.manager.q.c.a
            /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
            public void bn(Map<String, Track> map) {
                Track track = (map == null || map.size() == 0) ? null : map.get(String.valueOf(j));
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.bn(track);
                }
            }
        });
    }

    public long Xy() {
        return this.ceJ;
    }

    public Track aO(long j) {
        if (j <= 0) {
            return null;
        }
        Map<String, Track> map = this.ceH;
        if (map != null) {
            return map.get(String.valueOf(j));
        }
        String string = this.ceI.getString("sp_key_one_key_listener_play_history");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            this.ceH = (Map) Xz().fromJson(string, new com.google.gson.c.a<Map<String, Track>>() { // from class: com.ximalaya.ting.android.host.manager.q.c.3
            }.getType());
        } catch (Exception unused) {
        }
        return this.ceH.get(String.valueOf(j));
    }

    public void a(final a<Map<String, Track>> aVar) {
        Map<String, Track> map = this.ceH;
        if (map == null) {
            b(new a<Map<String, Track>>() { // from class: com.ximalaya.ting.android.host.manager.q.c.4
                @Override // com.ximalaya.ting.android.host.manager.q.c.a
                /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
                public void bn(Map<String, Track> map2) {
                    com.ximalaya.ting.android.host.manager.p.a.k(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.q.c.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (aVar == null) {
                                return;
                            }
                            if (c.this.ceH == null) {
                                c.this.ceH = new ConcurrentHashMap();
                            }
                            aVar.bn(c.this.ceH);
                        }
                    });
                }
            });
        } else if (aVar != null) {
            aVar.bn(map);
        }
    }

    private void b(final a<Map<String, Track>> aVar) {
        Map<String, Track> map = this.ceH;
        if (map == null) {
            j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.q.c.5
                @Override // java.lang.Runnable
                public void run() {
                    String string = c.this.ceI.getString("sp_key_one_key_listener_play_history");
                    if (TextUtils.isEmpty(string)) {
                        if (aVar != null) {
                            c.this.ceH = new ConcurrentHashMap();
                            aVar.bn(c.this.ceH);
                            return;
                        }
                        return;
                    }
                    try {
                        c.this.ceH = (Map) c.this.Xz().fromJson(string, new com.google.gson.c.a<Map<String, Track>>() { // from class: com.ximalaya.ting.android.host.manager.q.c.5.1
                        }.getType());
                    } catch (Exception unused) {
                        if (c.this.ceH == null) {
                            c.this.ceH = new ConcurrentHashMap();
                        }
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.bn(c.this.ceH);
                        }
                    }
                }
            });
        } else if (aVar != null) {
            aVar.bn(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Gson Xz() {
        if (this.ceG == null) {
            this.ceG = new Gson();
        }
        return this.ceG;
    }
}
