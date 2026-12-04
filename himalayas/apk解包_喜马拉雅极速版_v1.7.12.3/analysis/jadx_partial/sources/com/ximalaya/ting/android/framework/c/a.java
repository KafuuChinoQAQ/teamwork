package com.ximalaya.ting.android.framework.c;

import android.content.Context;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private List<Album> bsJ;
    private Context bsK;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.c.a$a, reason: collision with other inner class name */
    private static class C0189a {
        private static final a bsM = new a();
    }

    private a() {
        this.bsJ = null;
        this.bsK = BaseApplication.mAppInstance;
        Jl();
    }

    public static a bY(Context context) {
        return C0189a.bsM;
    }

    public void clearAll() {
        List<Album> list = this.bsJ;
        if (list == null) {
            return;
        }
        list.clear();
        Jm();
    }

    public void a(Album album) {
        List<Album> list = this.bsJ;
        if (list == null || album == null || list.size() == 0) {
            return;
        }
        Iterator<Album> it = this.bsJ.iterator();
        while (it.hasNext()) {
            Album next = it.next();
            if (next != null && next.getId() == album.getId()) {
                it.remove();
                break;
            }
        }
        Jm();
    }

    public Album ar(long j) {
        List<Album> list = this.bsJ;
        if (list == null || list.size() == 0) {
            return null;
        }
        for (Album album : this.bsJ) {
            if (album.getId() == j) {
                return album;
            }
        }
        return null;
    }

    public List<Album> getAlbumList() {
        List<Album> list = this.bsJ;
        if (list == null || list.size() == 0) {
            Jl();
        }
        return this.bsJ;
    }

    public void b(Album album) {
        List<Album> list = this.bsJ;
        if (list == null || album == null) {
            return;
        }
        Iterator<Album> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == album.getId()) {
                return;
            }
        }
        this.bsJ.add(0, album);
        Jm();
    }

    public boolean c(Album album) {
        List<Album> list = this.bsJ;
        if (list == null || album == null) {
            return false;
        }
        Iterator<Album> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == album.getId()) {
                return true;
            }
        }
        return false;
    }

    private void Jl() {
        Context context = this.bsK;
        if (context == null) {
            return;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("COLLECT_ALLBUM");
        com.ximalaya.ting.android.xmutil.d.e("COLLECT_ALLBUM", string);
        if (string != null && !string.equals("")) {
            try {
                this.bsJ = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<Album>>() { // from class: com.ximalaya.ting.android.framework.c.a.1
                }.getType());
            } catch (Exception unused) {
            }
        }
        if (this.bsJ == null) {
            this.bsJ = new LinkedList();
        }
    }

    private void Jm() {
        try {
            com.ximalaya.ting.android.opensdk.util.m.fr(this.bsK).av("COLLECT_ALLBUM", new com.google.gson.f().yT().yU().toJson(this.bsJ));
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e("AlbumCollectManager", com.ximalaya.ting.android.player.a.d.r(e));
        }
    }
}
