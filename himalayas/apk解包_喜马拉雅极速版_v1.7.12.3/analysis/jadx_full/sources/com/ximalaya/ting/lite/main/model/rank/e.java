package com.ximalaya.ting.lite.main.model.rank;

import android.text.TextUtils;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public List<Album> list;
    private long maxPageId;
    private long pageId;
    private int pageSize;
    public long totalCount;

    public static e create(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            e eVar = new e();
            eVar.pageId = jSONObject.optLong("pageId");
            eVar.pageSize = jSONObject.optInt("pageSize");
            eVar.totalCount = jSONObject.optLong("totalCount");
            eVar.maxPageId = jSONObject.optLong("maxPageId");
            String strOptString = jSONObject.optString("list");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONArray jSONArray = new JSONArray(strOptString);
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    AlbumM albumM = new AlbumM();
                    albumM.parseAlbum(jSONObject2);
                    arrayList.add(albumM);
                }
                eVar.list = arrayList;
            }
            return eVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
