package com.ximalaya.ting.android.host.manager.t;

import android.content.Context;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.n;
import com.ximalaya.ting.android.player.s;
import com.ximalaya.ting.android.player.u;
import com.ximalaya.ting.android.player.x;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static s bOb;
    private static String cfi;

    public static void a(Context context, Track track) {
        if (track == null) {
            return;
        }
        a aVar = new a(track, context);
        if (aVar.getFile().exists()) {
            return;
        }
        com.ximalaya.ting.android.host.manager.v.c.XT().a(aVar, false);
    }

    public static void a(Context context, Track track, u.c cVar, u.d dVar) {
        if (track == null) {
            return;
        }
        a aVar = new a(track, context);
        if (!aVar.getFile().exists()) {
            a(context, track);
            a(context, track.templateUrl, cVar, dVar);
        } else {
            a(context, aVar.getFile().getPath(), cVar, dVar);
        }
    }

    private static void a(final Context context, final String str, final u.c cVar, final u.d dVar) throws Throwable {
        s sVar = bOb;
        if (sVar == null || !sVar.isPlaying() || str == null || !str.equals(cfi)) {
            bOb = new s();
            bOb.reset();
            bOb.setDataSource(str);
            bOb.prepareAsync();
            bOb.a(new u.h() { // from class: com.ximalaya.ting.android.host.manager.t.d.1
                @Override // com.ximalaya.ting.android.player.u.h
                public void a(x xVar) throws Throwable {
                    String unused = d.cfi = str;
                    if (d.bOb != null) {
                        d.bOb.start();
                        com.ximalaya.ting.android.opensdk.player.a.eS(context).bd(d.bOb.getDuration());
                    }
                }
            });
            bOb.a(new u.c() { // from class: com.ximalaya.ting.android.host.manager.t.d.2
                @Override // com.ximalaya.ting.android.player.u.c
                public void b(x xVar) throws Throwable {
                    String unused = d.cfi = null;
                    if (d.bOb != null) {
                        d.bOb.stop();
                        d.bOb.release();
                    }
                    s unused2 = d.bOb = null;
                    u.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.b(xVar);
                    }
                }
            });
            bOb.a(new u.d() { // from class: com.ximalaya.ting.android.host.manager.t.d.3
                @Override // com.ximalaya.ting.android.player.u.d
                public boolean a(x xVar, int i, int i2, String str2) throws Throwable {
                    String unused = d.cfi = null;
                    if (d.bOb != null) {
                        d.bOb.stop();
                        d.bOb.release();
                    }
                    s unused2 = d.bOb = null;
                    u.d dVar2 = dVar;
                    if (dVar2 == null) {
                        return true;
                    }
                    dVar2.a(xVar, i, i2, str2);
                    return true;
                }
            });
        }
    }

    public static void stop() {
        s sVar = bOb;
        if (sVar == null || !sVar.isPlaying()) {
            return;
        }
        cfi = null;
        bOb.stop();
        bOb.release();
        bOb = null;
    }

    private static class a extends com.ximalaya.ting.android.host.manager.v.a {
        Track cfl;
        Context context;

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public boolean XI() {
            return false;
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public void XJ() {
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public void XK() {
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public void a(Exception exc, int i, int i2) {
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public void h(long j, long j2) {
        }

        a(Track track, Context context) {
            this.cfl = track;
            this.context = context;
        }

        public File getFile() {
            return new File(XH() + File.separator + getLocalName());
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public String getDownloadUrl() {
            return this.cfl.templateUrl;
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public String XH() {
            return k.cv(this.context) + "/template";
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public String getLocalName() {
            if (this.cfl == null) {
                return "";
            }
            return this.cfl.templateId + n.jr(this.cfl.templateUrl);
        }

        @Override // com.ximalaya.ting.android.host.manager.v.b
        public void XL() {
            m.fr(this.context).aQ("spDownloadedSoundPieces", getLocalName());
        }
    }
}
