package com.ximalaya.ting.android.downloadservice.a;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.g;
import com.ximalaya.ting.android.opensdk.util.j;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static AtomicBoolean bqe = new AtomicBoolean(false);

    public static synchronized long g(Track track) {
        long j = -1;
        if (track == null) {
            return -1L;
        }
        try {
            SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
            database.beginTransaction();
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    e.b(track, contentValues);
                    long jC = com.ximalaya.ting.android.downloadservice.a.a.g(database).c(contentValues);
                    database.setTransactionSuccessful();
                    if (database != null) {
                        database.endTransaction();
                    }
                    j = jC;
                } catch (Exception e) {
                    e.printStackTrace();
                    com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "saveTrack:" + e.toString());
                    com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                    if (bVar != null) {
                        bVar.O("DatabaseUtils", "saveTrack:" + e.toString());
                    }
                    if (database != null) {
                        database.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (database != null) {
                    database.endTransaction();
                }
                throw th;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "saveTrack:" + e2.toString());
            com.ximalaya.ting.android.routeservice.service.f.b bVar2 = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
            if (bVar2 != null) {
                bVar2.O("DatabaseUtils", "saveTrack:" + e2.toString());
            }
        }
        return j;
    }

    @SuppressLint({"StaticFieldLeak"})
    public static synchronized void a(final Track track, final g<Boolean> gVar) {
        new j<Void, Void, Boolean>() { // from class: com.ximalaya.ting.android.downloadservice.a.c.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Boolean doInBackground(Void... voidArr) {
                long jC;
                if (track == null) {
                    return false;
                }
                try {
                    SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
                    database.beginTransaction();
                    try {
                        try {
                            ContentValues contentValues = new ContentValues();
                            e.b(track, contentValues);
                            jC = com.ximalaya.ting.android.downloadservice.a.a.g(database).c(contentValues);
                            database.setTransactionSuccessful();
                            if (database != null) {
                                database.endTransaction();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "saveTrack:" + e.toString());
                            com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                            if (bVar != null) {
                                bVar.O("DatabaseUtils", "saveTrack:" + e.toString());
                            }
                            if (database != null) {
                                database.endTransaction();
                            }
                            jC = -1;
                        }
                        if (jC != -1) {
                            return true;
                        }
                    } catch (Throwable th) {
                        if (database != null) {
                            database.endTransaction();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "saveTrack:" + e2.toString());
                    com.ximalaya.ting.android.routeservice.service.f.b bVar2 = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                    if (bVar2 != null) {
                        bVar2.O("DatabaseUtils", "saveTrack:" + e2.toString());
                    }
                }
                return false;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Boolean bool) {
                g gVar2 = gVar;
                if (gVar2 == null) {
                    return;
                }
                gVar2.onResult(bool);
            }
        }.o(new Void[0]);
    }

    @SuppressLint({"StaticFieldLeak"})
    public static synchronized void a(final List<Track> list, final g<Boolean> gVar) {
        new j<Void, Void, Boolean>() { // from class: com.ximalaya.ting.android.downloadservice.a.c.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Boolean doInBackground(Void... voidArr) {
                List list2 = list;
                if (list2 == null || list2.size() == 0) {
                    return false;
                }
                ContentValues contentValues = new ContentValues();
                try {
                    SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
                    database.beginTransaction();
                    try {
                        try {
                            for (Track track : list) {
                                contentValues.clear();
                                e.b(track, contentValues);
                                com.ximalaya.ting.android.downloadservice.a.a.g(database).c(contentValues);
                            }
                            database.setTransactionSuccessful();
                            return true;
                        } catch (Exception e) {
                            e.printStackTrace();
                            com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "saveTrackList:" + e.toString());
                            com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                            if (bVar != null) {
                                bVar.O("DatabaseUtils", "saveTrackList:" + e.toString());
                            }
                            if (database != null) {
                                database.endTransaction();
                            }
                            return false;
                        }
                    } finally {
                        if (database != null) {
                            database.endTransaction();
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "saveTrackList:" + e2.toString());
                    com.ximalaya.ting.android.routeservice.service.f.b bVar2 = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                    if (bVar2 != null) {
                        bVar2.O("DatabaseUtils", "saveTrackList:" + e2.toString());
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Boolean bool) {
                g gVar2 = gVar;
                if (gVar2 == null) {
                    return;
                }
                gVar2.onResult(bool);
            }
        }.o(new Void[0]);
    }

    public static synchronized int h(Track track) {
        if (track == null) {
            return -1;
        }
        return d("dataid = ?", new String[]{String.valueOf(track.getDataId())});
    }

    public static synchronized int d(String str, String[] strArr) {
        int iDelete = -1;
        try {
            SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
            if (database == null) {
                return -1;
            }
            iDelete = database.delete("newtrack", str, strArr);
            return iDelete;
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "deleteAllTrack:" + e.toString());
            com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
            if (bVar != null) {
                bVar.O("DatabaseUtils", "deleteAllTrack:" + e.toString());
            }
        }
    }

    public static synchronized int d(long j, int i) {
        String[] strArr;
        int iDelete = -1;
        try {
            SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
            if (database == null) {
                return -1;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("albumid");
            sb.append(" = ? ");
            if (i != -1) {
                sb.append("and downloadstatus = ?");
                strArr = new String[]{String.valueOf(j), String.valueOf(i)};
            } else {
                strArr = new String[]{String.valueOf(j)};
            }
            iDelete = database.delete("newtrack", sb.toString(), strArr);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "deleteAlbum:" + e.toString());
            com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
            if (bVar != null) {
                bVar.O("DatabaseUtils", "deleteAlbum:" + e.toString());
            }
        }
        return iDelete;
    }

    @SuppressLint({"StaticFieldLeak"})
    public static synchronized void a(final g<List<Track>> gVar, final long j, final boolean z) {
        new j<Void, Void, List<Track>>() { // from class: com.ximalaya.ting.android.downloadservice.a.c.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(List<Track> list) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Code duplicated, block: B:37:0x00cf A[PHI: r0
              0x00cf: PHI (r0v2 android.database.Cursor) = (r0v5 android.database.Cursor), (r0v6 android.database.Cursor) binds: [B:45:0x0118, B:36:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public List<Track> doInBackground(Void... voidArr) throws Throwable {
                String str;
                String[] strArr;
                com.ximalaya.ting.android.xmutil.d.logFuncRunTime("DatabaseUtilsfindAllTrackStart");
                LinkedList linkedList = new LinkedList();
                Cursor cursor = null;
                try {
                    try {
                        SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
                        if (database != null) {
                            if (z) {
                                if (j == 0) {
                                    str = "uid = ?";
                                    strArr = new String[]{com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT};
                                } else {
                                    strArr = new String[]{com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, j + ""};
                                    str = "uid = ? or uid = ?";
                                }
                            } else {
                                if (j == 0) {
                                    return null;
                                }
                                str = "uid = ?";
                                strArr = new String[]{j + ""};
                            }
                            Cursor cursorQuery = database.query("newtrack", null, str, strArr, null, null, "id");
                            if (cursorQuery == null) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return null;
                            }
                            while (cursorQuery.moveToNext()) {
                                try {
                                    Track trackH = e.h(cursorQuery);
                                    if (trackH.getAlbum().getAlbumId() == 0 || trackH.getAnnouncer().getAnnouncerId() == 0) {
                                        trackH.setDownloadStatus(3);
                                        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                                        if (bVar != null) {
                                            bVar.O("download", "class:XiMaDataSupport:announcer or album is null");
                                        }
                                    }
                                    linkedList.add(trackH);
                                } catch (Exception e) {
                                    e = e;
                                    cursor = cursorQuery;
                                    com.ximalaya.ting.android.routeservice.service.f.b bVar2 = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                                    if (bVar2 != null) {
                                        bVar2.O("DatabaseUtils", "findAllTrack:" + e.toString());
                                    }
                                    com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "findAllTrack:" + e.toString());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = cursorQuery;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            }
                            e.a(database, linkedList);
                            cursor = cursorQuery;
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                g gVar2 = gVar;
                if (gVar2 != null) {
                    gVar2.onResult(linkedList);
                }
                com.ximalaya.ting.android.xmutil.d.logFuncRunTime("DatabaseUtilsfindAllTrackEnd");
                return linkedList;
            }
        }.o(new Void[0]);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[Catch: all -> 0x009d, TRY_ENTER, TryCatch #4 {all -> 0x009d, blocks: (B:16:0x0036, B:23:0x0040, B:34:0x0091, B:39:0x0099, B:40:0x009c), top: B:47:0x0008 }] */
    public static synchronized Track ao(long j) {
        Cursor cursorQuery;
        try {
            if (j < 0) {
                return null;
            }
            try {
                SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
                if (database != null) {
                    cursorQuery = database.query("newtrack", null, "dataid = ?", new String[]{String.valueOf(j)}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            try {
                                if (cursorQuery.moveToNext()) {
                                    Track trackH = e.h(cursorQuery);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return trackH;
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "findTrackById:" + e.toString());
                                com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                                if (bVar != null) {
                                    bVar.O("DatabaseUtils", "findTrackById:" + e.toString());
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            throw th;
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            } catch (Exception e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static synchronized int i(Track track) {
        if (track == null) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        e.b(track, contentValues);
        if (contentValues.size() == 0) {
            return -1;
        }
        return a(track, contentValues);
    }

    public static synchronized int a(ContentValues contentValues, String str, String[] strArr) {
        int iUpdate;
        iUpdate = -1;
        try {
            SQLiteDatabase database = com.ximalaya.ting.android.downloadservice.a.a.getDatabase();
            if (database != null) {
                iUpdate = database.update("newtrack", contentValues, str, strArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "updateTrack:" + e.toString());
            com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
            if (bVar != null) {
                bVar.O("DatabaseUtils", "updateTrack:" + e.toString());
            }
        }
        return iUpdate;
    }

    public static synchronized int a(Track track, ContentValues contentValues) {
        if (track == null || contentValues == null) {
            return -1;
        }
        return a(contentValues, "dataid = ? ", new String[]{String.valueOf(track.getDataId())});
    }

    public static int c(long j, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("authorized", Boolean.valueOf(z));
        return a(contentValues, Oauth2AccessToken.KEY_UID + " = ? and authorized_type = ?", new String[]{String.valueOf(j), String.valueOf(1)});
    }

    public static void d(long j, boolean z) {
        if (bqe.get()) {
            return;
        }
        bqe.set(true);
        new a(j, z).o(new Object[0]);
    }

    private static class a extends j<Object, Object, Object> {
        private long bqh;
        private boolean bqi;

        a(long j, boolean z) {
            this.bqh = j;
            this.bqi = z;
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            return Integer.valueOf(c.c(this.bqh, this.bqi));
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(Object obj) {
            c.bqe.set(false);
        }
    }
}
