package com.ximalaya.ting.android.host.util.database;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends j<Void, Void, Void> {
    private Context mContext;

    public a(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        List<Album> albumList = com.ximalaya.ting.android.framework.c.a.bY(this.mContext).getAlbumList();
        if (albumList == null || albumList.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        StringBuffer stringBuffer = new StringBuffer();
        for (Album album : albumList) {
            if (!TextUtils.isEmpty(stringBuffer)) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            stringBuffer.append(album.getId());
        }
        map.put("albumIds", stringBuffer.toString());
        try {
            String strAkU = new com.ximalaya.ting.android.opensdk.httputil.c(CommonRequestM.postCollectAlbums(map)).akU();
            if (new JSONObject(strAkU).optInt(strAkU, -1) != 0) {
                return null;
            }
            com.ximalaya.ting.android.framework.c.a.bY(this.mContext).clearAll();
            m.fr(this.mContext).j("allow_local_album_collect", false);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
