package com.ximalaya.ting.android.host.util;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.util.Log;
import com.ximalaya.ting.android.host.MainApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static i cmi;
    private HashMap<String, com.ximalaya.ting.android.host.model.m.a> cmj = new HashMap<>();
    private HashMap<String, String> cmk = new HashMap<>();
    private Context mContext;

    private i(Context context) {
        this.mContext = context;
    }

    public static i dZ(Context context) {
        if (context == null) {
            context = MainApplication.getMyApplicationContext();
        }
        if (cmi == null) {
            synchronized (i.class) {
                cmi = new i(context);
            }
        }
        return cmi;
    }

    public List<com.ximalaya.ting.android.host.model.m.a> Zs() {
        this.cmj.clear();
        this.cmk.clear();
        Zt();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.ximalaya.ting.android.host.model.m.a>> it = this.cmj.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        Collections.sort(arrayList, new Comparator<com.ximalaya.ting.android.host.model.m.a>() { // from class: com.ximalaya.ting.android.host.util.i.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(com.ximalaya.ting.android.host.model.m.a aVar, com.ximalaya.ting.android.host.model.m.a aVar2) {
                if (aVar == null || aVar2 == null) {
                    return 0;
                }
                return Long.valueOf(aVar2.getUpdatedTime()).compareTo(Long.valueOf(aVar.getUpdatedTime()));
            }
        });
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void Zt() {
        Cursor cursorQuery = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Zu();
            cursorQuery = this.mContext.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "bucket_id", "_data", "bucket_display_name", "date_modified"}, null, null, "date_modified");
            if (cursorQuery != null) {
                com.ximalaya.ting.android.host.model.m.a aVar = new com.ximalaya.ting.android.host.model.m.a();
                this.cmj.put(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, aVar);
                aVar.setImageList(new ArrayList());
                aVar.setBucketName("所有图片");
                aVar.setCount(cursorQuery.getCount());
                if (cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("date_modified");
                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("bucket_display_name");
                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("bucket_id");
                    while (true) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        String string2 = cursorQuery.getString(columnIndexOrThrow2);
                        long j = cursorQuery.getLong(columnIndexOrThrow3);
                        String string3 = cursorQuery.getString(columnIndexOrThrow4);
                        String string4 = cursorQuery.getString(columnIndexOrThrow5);
                        int i = columnIndexOrThrow;
                        com.ximalaya.ting.android.host.model.m.a aVar2 = this.cmj.get(string4);
                        if (aVar2 == null) {
                            aVar2 = new com.ximalaya.ting.android.host.model.m.a();
                            this.cmj.put(string4, aVar2);
                            aVar2.setImageList(new ArrayList());
                            aVar2.setBucketName(string3);
                        }
                        aVar2.setCount(aVar2.getCount() + 1);
                        if (aVar2.getUpdatedTime() < j) {
                            aVar2.setUpdatedTime(j);
                        }
                        com.ximalaya.ting.android.host.model.m.b bVar = new com.ximalaya.ting.android.host.model.m.b();
                        bVar.setImageId(string);
                        bVar.setPath(string2);
                        bVar.setThumbPath(this.cmk.get(string));
                        aVar2.getImageList().add(0, bVar);
                        aVar.getImageList().add(0, bVar);
                        Log.e("ImageFecher", string + "___" + string2 + "===" + this.cmk.get(string) + "___相册__" + string3);
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        columnIndexOrThrow = i;
                        columnIndexOrThrow2 = columnIndexOrThrow2;
                    }
                    aVar.setUpdatedTime(System.currentTimeMillis());
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Log.d(i.class.getName(), "use time: " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    private void Zu() {
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mContext.getContentResolver().query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, new String[]{"image_id", "_data"}, null, null, null);
            i(cursorQuery);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    private void i(Cursor cursor) {
        if (cursor != null && cursor.moveToFirst()) {
            int columnIndex = cursor.getColumnIndex("image_id");
            int columnIndex2 = cursor.getColumnIndex("_data");
            do {
                int i = cursor.getInt(columnIndex);
                String string = cursor.getString(columnIndex2);
                this.cmk.put("" + i, string);
            } while (cursor.moveToNext());
        }
    }
}
