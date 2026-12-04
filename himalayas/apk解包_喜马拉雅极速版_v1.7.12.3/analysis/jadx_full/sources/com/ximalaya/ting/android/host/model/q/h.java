package com.ximalaya.ting.android.host.model.q;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public List<AlbumM> list;
    private int ret;
    public String title;

    public static h create(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                h hVar = new h();
                hVar.ret = jSONObject.optInt("ret");
                if (hVar.ret != 0) {
                    return null;
                }
                hVar.title = jSONObject.optString(Message.TITLE);
                String strOptString = jSONObject.optString("items");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONArray jSONArray = new JSONArray(strOptString);
                    ArrayList arrayList = new ArrayList(jSONArray.length());
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        AlbumM albumM = new AlbumM();
                        albumM.parseAlbum(jSONObject2);
                        arrayList.add(albumM);
                    }
                    hVar.list = arrayList;
                }
                return hVar;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
