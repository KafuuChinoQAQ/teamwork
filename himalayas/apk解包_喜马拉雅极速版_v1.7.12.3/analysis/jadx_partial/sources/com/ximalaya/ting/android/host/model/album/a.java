package com.ximalaya.ting.android.host.model.album;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private int album_comment_id;
    private String album_comment_tags;
    private float album_content_score;
    private long album_id;
    private float album_score;
    private long album_uid;
    private float album_user_score;
    private String content;
    private long created_at;
    private int id;
    public boolean isVip;
    private boolean liked;
    private long likes;
    private boolean lookAlled;
    private String nickname;
    private int parent_id;
    private String replyContent;
    private long replyCount;
    private long reply_at;
    private String smallHeader;
    private int to_uid;
    private long uid;
    public long vipExpireTime;

    public a() {
    }

    public a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        setAlbum_id(jSONObject.optLong("album_id", 0L));
        setAlbum_score((float) jSONObject.optDouble("album_score", -1.0d));
        setAlbum_user_score((float) jSONObject.optDouble("album_user_score", -1.0d));
        setAlbum_content_score((float) jSONObject.optDouble("album_content_score", -1.0d));
        setAlbum_id(jSONObject.optLong("album_id", -1L));
        setCreated_at(jSONObject.optLong("created_at", -1L));
        setId(jSONObject.optInt("id", -1));
        setUid(jSONObject.optLong(Oauth2AccessToken.KEY_UID, -1L));
        setNickname(jSONObject.optString("nickname", ""));
        setSmallHeader(jSONObject.optString("smallHeader", ""));
        setContent(jSONObject.optString("content", ""));
        setLikes(jSONObject.optLong("likes", -1L));
        setLiked(jSONObject.optBoolean("liked", false));
        setReplyCount(jSONObject.optLong("replyCount", -1L));
        setReplyContent(jSONObject.optString("replyContent"));
        setReply_at(jSONObject.optLong("reply_at", 0L));
        setAlbumCommentTags(jSONObject.optString("album_comment_tags"));
        setVip(jSONObject.optBoolean("isVip"));
    }

    public long getAlbum_uid() {
        return this.album_uid;
    }

    public void setAlbum_uid(long j) {
        this.album_uid = j;
    }

    public long getAlbum_id() {
        return this.album_id;
    }

    public void setAlbum_id(long j) {
        this.album_id = j;
    }

    public float getAlbum_score() {
        return this.album_score;
    }

    public void setAlbum_score(float f) {
        this.album_score = f;
    }

    public float getAlbum_user_score() {
        return this.album_user_score;
    }

    public void setAlbum_user_score(float f) {
        this.album_user_score = f;
    }

    public float getAlbum_content_score() {
        return this.album_content_score;
    }

    public void setAlbum_content_score(float f) {
        this.album_content_score = f;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public int getAlbum_comment_id() {
        return this.album_comment_id;
    }

    public void setAlbum_comment_id(int i) {
        this.album_comment_id = i;
    }

    public int getParent_id() {
        return this.parent_id;
    }

    public void setParent_id(int i) {
        this.parent_id = i;
    }

    public int getTo_uid() {
        return this.to_uid;
    }

    public void setTo_uid(int i) {
        this.to_uid = i;
    }

    public String getSmallHeader() {
        return this.smallHeader;
    }

    public void setSmallHeader(String str) {
        this.smallHeader = str;
    }

    public long getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(long j) {
        this.created_at = j;
    }

    public long getLikes() {
        return this.likes;
    }

    public void setLikes(long j) {
        this.likes = j;
    }

    public boolean isLiked() {
        return this.liked;
    }

    public void setLiked(boolean z) {
        this.liked = z;
    }

    public long getReplyCount() {
        return this.replyCount;
    }

    public void setReplyCount(long j) {
        this.replyCount = j;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getReplyContent() {
        return this.replyContent;
    }

    public void setReplyContent(String str) {
        this.replyContent = str;
    }

    public long getReply_at() {
        return this.reply_at;
    }

    public void setReply_at(long j) {
        this.reply_at = j;
    }

    public String getAlbumCommentTags() {
        return this.album_comment_tags;
    }

    public void setAlbumCommentTags(String str) {
        this.album_comment_tags = str;
    }

    public boolean isVip() {
        return this.isVip;
    }

    public void setVip(boolean z) {
        this.isVip = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.id == ((a) obj).id;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean isLookAlled() {
        return this.lookAlled;
    }

    public void setLookAlled(boolean z) {
        this.lookAlled = z;
    }
}
