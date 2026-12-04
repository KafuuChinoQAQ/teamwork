package com.ximalaya.ting.android.host.contentProvider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.view.View;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class OppoSpeechControllerProvider extends ContentProvider {
    public static final Uri bGp = Uri.parse("content://com.ximalaya.ting.lite.oppospeechcontrollerprovider");
    private static UriMatcher bGm = new UriMatcher(-1);

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    static {
        bGm.addURI("com.ximalaya.ting.lite.oppospeechcontrollerprovider", "is_login", 1);
        bGm.addURI("com.ximalaya.ting.lite.oppospeechcontrollerprovider", "is_subed", 2);
        bGm.addURI("com.ximalaya.ting.lite.oppospeechcontrollerprovider", "sub", 3);
        bGm.addURI("com.ximalaya.ting.lite.oppospeechcontrollerprovider", "play_album", 4);
        bGm.addURI("com.ximalaya.ting.lite.oppospeechcontrollerprovider", "play_tracks", 5);
        bGm.addURI("com.ximalaya.ting.lite.oppospeechcontrollerprovider", "play_radio", 6);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, final String[] strArr2, String str2) {
        int iMatch = bGm.match(uri);
        int i = 1;
        if (iMatch == 1) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_value"});
            matrixCursor.addRow(new Object[]{Integer.valueOf(c.SI() ? 1 : 0)});
            return matrixCursor;
        }
        if (iMatch == 2) {
            try {
                MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"cursor_value"});
                if (strArr2 != null) {
                    Object[] objArr = new Object[1];
                    if (com.ximalaya.ting.android.framework.c.a.bY(getContext()).ar(Long.parseLong(strArr2[0])) == null) {
                        i = 0;
                    }
                    objArr[0] = Integer.valueOf(i);
                    matrixCursor2.addRow(objArr);
                }
                return matrixCursor2;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        if (iMatch == 3) {
            if (strArr2 == null) {
                return null;
            }
            try {
                final long j = Long.parseLong(strArr2[0]);
                HashMap map = new HashMap();
                map.put(b.ALBUMID, j + "");
                CommonRequestM.collectAlbumAddOrDel(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.contentProvider.OppoSpeechControllerProvider.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i2, String str3) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str3) {
                        HashMap map2 = new HashMap();
                        map2.put(b.ALBUMID, j + "");
                        CommonRequestM.getAlbumSimpleInfo(map2, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.android.host.contentProvider.OppoSpeechControllerProvider.1.1
                            @Override // com.ximalaya.ting.android.opensdk.b.c
                            public void onError(int i2, String str4) {
                            }

                            @Override // com.ximalaya.ting.android.opensdk.b.c
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public void onSuccess(AlbumM albumM) {
                                com.ximalaya.ting.android.framework.c.a.bY(OppoSpeechControllerProvider.this.getContext()).b(albumM);
                            }
                        }, true);
                    }
                }, false);
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        if (iMatch == 4) {
            if (strArr2 == null) {
                return null;
            }
            if (com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).isConnected()) {
                ge(strArr2[0]);
                return null;
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.android.host.contentProvider.OppoSpeechControllerProvider.2
                @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
                public void onConnected() {
                    OppoSpeechControllerProvider.this.ge(strArr2[0]);
                }
            });
            com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).init(true);
            return null;
        }
        if (iMatch == 5) {
            if (strArr2 == null) {
                return null;
            }
            if (com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).isConnected()) {
                gd(strArr2[0]);
                return null;
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.android.host.contentProvider.OppoSpeechControllerProvider.3
                @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
                public void onConnected() {
                    OppoSpeechControllerProvider.this.gd(strArr2[0]);
                }
            });
            com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).init(true);
            return null;
        }
        if (iMatch != 6 || strArr2 == null) {
            return null;
        }
        if (com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).isConnected()) {
            gc(strArr2[0]);
            return null;
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.android.host.contentProvider.OppoSpeechControllerProvider.4
            @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
            public void onConnected() {
                OppoSpeechControllerProvider.this.gc(strArr2[0]);
            }
        });
        com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).init(true);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gc(String str) {
        try {
            long j = Long.parseLong(str);
            Radio radio = new Radio();
            radio.setDataId(j);
            d.a(getContext(), radio, false, (View) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd(String str) {
        try {
            d.a(getContext(), Long.parseLong(str), (View) null, 99, false, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ge(String str) {
        try {
            long j = Long.parseLong(str);
            Track trackAs = ((com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class)).as(j);
            if (trackAs != null) {
                d.a(getContext(), true, trackAs, (d.a) null);
            } else {
                HashMap map = new HashMap();
                map.put("page", "1");
                map.put("pre_page", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                map.put("url_from", "tracklist");
                map.put("pageSize", "20");
                map.put(b.ALBUMID, j + "");
                map.put("isAsc", String.valueOf(true));
                map.put("device", "android");
                CommonRequestM.getAlbumInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.android.host.contentProvider.OppoSpeechControllerProvider.5
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str2) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(AlbumM albumM) {
                        if (albumM != null) {
                            d.b(OppoSpeechControllerProvider.this.getContext(), (com.ximalaya.ting.android.opensdk.model.track.a) albumM.getCommonTrackList(), 0, false, (View) null);
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
