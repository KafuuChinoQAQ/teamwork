package com.ximalaya.ting.android.host.model.u;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private String captchaId;
    private String captchaInfo;
    private List<String> mFileList;
    private String[] mFiles;
    private String msg;
    private String version;
    private int ret = -1;
    private List<Long> uploadIdList = new ArrayList();
    private Map<String, Long> mIds = new LinkedHashMap();
    private HashMap<String, String> mPicAddresses = new HashMap<>();
    private HashMap<String, String> mPicDfsIds = new HashMap<>();

    public b(String[] strArr) {
        this.mFiles = strArr;
    }

    public b(List<String> list) {
        this.mFileList = list;
    }

    public void parseResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.ret = jSONObject.optInt("ret");
            if (this.ret == 50001) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("data"));
                this.version = jSONObject2.optString(com.ximalaya.ting.android.hybridview.e.a.cHK);
                this.captchaId = jSONObject2.optString("captchaId");
                this.captchaInfo = jSONObject2.optString("captchaInfo");
            }
            this.msg = jSONObject.optString("msg");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            int i = 0;
            if (this.mFileList != null) {
                this.uploadIdList.clear();
                while (i < Math.min(this.mFileList.size(), jSONArrayOptJSONArray.length())) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        this.mIds.put(this.mFileList.get(i), Long.valueOf(jSONObjectOptJSONObject.optJSONObject("uploadTrack").getLong("id")));
                        this.mPicAddresses.put(this.mFileList.get(i), jSONObjectOptJSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                        if (jSONObjectOptJSONObject.has("dfsId")) {
                            this.mPicDfsIds.put(this.mFileList.get(i), jSONObjectOptJSONObject.optString("dfsId"));
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("processResult");
                        if (jSONObjectOptJSONObject2 != null) {
                            this.uploadIdList.add(Long.valueOf(jSONObjectOptJSONObject2.optLong("uploadId")));
                        }
                    }
                    i++;
                }
                return;
            }
            if (this.mFiles == null || jSONArrayOptJSONArray == null) {
                return;
            }
            this.uploadIdList.clear();
            while (i < Math.min(this.mFiles.length, jSONArrayOptJSONArray.length())) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 != null) {
                    this.mIds.put(this.mFiles[i], Long.valueOf(jSONObjectOptJSONObject3.optJSONObject("uploadTrack").getLong("id")));
                    this.mPicAddresses.put(this.mFiles[i], jSONObjectOptJSONObject3.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                    if (jSONObjectOptJSONObject3.has("dfsId")) {
                        this.mPicDfsIds.put(this.mFiles[i], jSONObjectOptJSONObject3.optString("dfsId"));
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("processResult");
                    if (jSONObjectOptJSONObject4 != null) {
                        this.uploadIdList.add(Long.valueOf(jSONObjectOptJSONObject4.optLong("uploadId")));
                    }
                }
                i++;
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (TextUtils.isEmpty(this.msg)) {
                this.msg = e.getMessage();
            }
        }
    }

    void setResultMessage(String str) {
        this.msg = str;
    }

    public long getResultId() {
        if (this.mIds.size() > 0) {
            return this.mIds.get(this.mFiles[0]).longValue();
        }
        return 0L;
    }

    public Map<String, String> getAddresses() {
        return this.mPicAddresses;
    }

    public Map<String, String> getDfsIds() {
        return this.mPicDfsIds;
    }

    public long getResultId(String str) {
        return this.mIds.get(str).longValue();
    }

    public int getResultCode() {
        return this.ret;
    }

    public String getResultMessage() {
        return this.msg;
    }

    public Map<String, Long> getImageIds() {
        return this.mIds;
    }

    public String getCaptchaInfo() {
        return this.captchaInfo;
    }

    public String getVersion() {
        return this.version;
    }

    public String getCaptchaId() {
        return this.captchaId;
    }

    public List<Long> getUploadIdList() {
        return this.uploadIdList;
    }
}
