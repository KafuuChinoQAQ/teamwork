package com.ximalaya.ting.httpclient.internal;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.File;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private int Lj;
    private ContentResolver coQ;
    private File dcO;
    private ReentrantReadWriteLock dcP = new ReentrantReadWriteLock();
    private ReentrantReadWriteLock.ReadLock dcQ = this.dcP.readLock();
    private ReentrantReadWriteLock.WriteLock dcR = this.dcP.writeLock();

    public b(Context context, int i) {
        this.coQ = context.getContentResolver();
        this.dcO = context.getDatabasePath("http_client_cache");
        this.Lj = i;
    }

    public com.ximalaya.ting.httpclient.internal.a.a mY(String str) {
        this.dcQ.lock();
        try {
            com.ximalaya.ting.httpclient.internal.a.a aVarK = com.ximalaya.ting.httpclient.internal.a.a.k(this.coQ.query(Provider.dcX, null, "url = ? ", new String[]{str}, null));
            if (aVarK != null) {
                aVarK.U(com.ximalaya.ting.httpclient.internal.a.c.l(this.coQ.query(Provider.dcY, null, "request_id = ? ", new String[]{String.valueOf(aVarK.getId())}, null)));
                aVarK.V(com.ximalaya.ting.httpclient.internal.a.b.l(this.coQ.query(Provider.dcZ, null, "request_id = ? ", new String[]{String.valueOf(aVarK.getId())}, null)));
                return aVarK;
            }
            return null;
        } finally {
            this.dcQ.unlock();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(com.ximalaya.ting.httpclient.internal.a.a aVar) {
        long id;
        this.dcR.lock();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, aVar.getUrl());
            contentValues.put("response_code", Integer.valueOf(aVar.getResponseCode()));
            contentValues.put("response_body", aVar.atB());
            contentValues.put("update_time", Long.valueOf(aVar.atC()));
            contentValues.put("response_headers", new JSONObject(aVar.getResponseHeaders()).toString());
            Cursor cursorQuery = this.coQ.query(Provider.dcX, null, "url = ? ", new String[]{aVar.getUrl()}, null);
            if (cursorQuery.moveToFirst()) {
                id = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                this.coQ.delete(Provider.dcY, "request_id = ?", new String[]{String.valueOf(id)});
                this.coQ.delete(Provider.dcZ, "request_id = ?", new String[]{String.valueOf(id)});
                this.coQ.update(Provider.dcX, contentValues, "id = ?", new String[]{String.valueOf(id)});
            } else {
                id = ContentUris.parseId(this.coQ.insert(Provider.dcX, contentValues));
            }
            Map<String, String> requestParams = aVar.getRequestParams();
            if (requestParams != null) {
                for (Map.Entry<String, String> entry : requestParams.entrySet()) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("request_id", Long.valueOf(id));
                    contentValues2.put("name", entry.getKey());
                    contentValues2.put("value", entry.getValue());
                    this.coQ.insert(Provider.dcY, contentValues2);
                }
            }
            Map<String, String> requestHeaders = aVar.getRequestHeaders();
            if (requestHeaders != null) {
                for (Map.Entry<String, String> entry2 : requestHeaders.entrySet()) {
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("request_id", Long.valueOf(id));
                    contentValues3.put("name", entry2.getKey());
                    contentValues3.put("value", entry2.getValue());
                    this.coQ.insert(Provider.dcZ, contentValues3);
                }
            }
            trimToSize();
        } finally {
            this.dcR.unlock();
        }
    }

    public void nt(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
        this.coQ.update(Provider.dcX, contentValues, "id = ?", new String[]{String.valueOf(i)});
    }

    public void trimToSize() {
        while (this.dcO.length() > this.Lj) {
            Cursor cursorQuery = this.coQ.query(Provider.dcX, null, null, null, "update_time");
            if (cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                this.coQ.delete(Provider.dcX, "id = ?", new String[]{String.valueOf(i)});
                this.coQ.delete(Provider.dcY, "request_id = ?", new String[]{String.valueOf(i)});
                this.coQ.delete(Provider.dcZ, "request_id = ?", new String[]{String.valueOf(i)});
            }
        }
    }
}
