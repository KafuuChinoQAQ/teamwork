package com.ximalaya.ting.android.downloadservice.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static void a(SQLiteDatabase sQLiteDatabase, List<Track> list) {
        if (b("subordinatedalbum", sQLiteDatabase) && b("announcer", sQLiteDatabase)) {
            ContentValues contentValues = new ContentValues();
            sQLiteDatabase.beginTransaction();
            Cursor cursorRawQuery = null;
            try {
                com.ximalaya.ting.android.xmutil.d.logFuncRunTime("DatabaseUtils start_copy_db");
                cursorRawQuery = sQLiteDatabase.rawQuery("select * from track a left join subordinatedalbum b on a.id = b.track_id left join announcer c on a.id = c.track_id ", null);
                if (cursorRawQuery == null) {
                    if (cursorRawQuery != null) {
                        return;
                    } else {
                        return;
                    }
                }
                com.ximalaya.ting.android.xmutil.d.logFuncRunTime("DatabaseUtils end_copy_dbbb");
                while (cursorRawQuery.moveToNext()) {
                    int columnIndex = cursorRawQuery.getColumnIndex("dataid");
                    long j = (columnIndex == -1 || cursorRawQuery.isNull(columnIndex)) ? -1L : cursorRawQuery.getLong(columnIndex);
                    if (j != -1 && !c(list, j)) {
                        contentValues.clear();
                        Track track = new Track();
                        contentValues.put("dataid", Long.valueOf(j));
                        track.setDataId(j);
                        String strA = f.a(cursorRawQuery, contentValues, "tracktitle");
                        if (!TextUtils.isEmpty(strA)) {
                            track.setTrackTitle(strA);
                        }
                        String strA2 = f.a(cursorRawQuery, contentValues, "tracktags");
                        if (!TextUtils.isEmpty(strA2)) {
                            track.setTrackTags(strA2);
                        }
                        String strA3 = f.a(cursorRawQuery, contentValues, "trackintro");
                        if (!TextUtils.isEmpty(strA3)) {
                            track.setTrackIntro(strA3);
                        }
                        String strA4 = f.a(cursorRawQuery, contentValues, "starttime");
                        if (!TextUtils.isEmpty(strA4)) {
                            track.setStartTime(strA4);
                        }
                        String strA5 = f.a(cursorRawQuery, contentValues, "sequenceid");
                        if (!TextUtils.isEmpty(strA5)) {
                            track.setSequenceId(strA5);
                        }
                        String strA6 = f.a(cursorRawQuery, contentValues, "radiorate64tsurl");
                        if (!TextUtils.isEmpty(strA6)) {
                            track.setRadioRate64TsUrl(strA6);
                        }
                        boolean z = true;
                        String strA7 = f.a(cursorRawQuery, contentValues, "coverurllarge", true, 7);
                        if (!TextUtils.isEmpty(strA7)) {
                            track.setCoverUrlLarge(strA7);
                        }
                        String strA8 = f.a(cursorRawQuery, contentValues, "coverurlmiddle", true, 8);
                        if (!TextUtils.isEmpty(strA8)) {
                            track.setCoverUrlMiddle(strA8);
                        }
                        String strA9 = f.a(cursorRawQuery, contentValues, "coverurlsmall", true, 9);
                        if (!TextUtils.isEmpty(strA9)) {
                            track.setCoverUrlSmall(strA9);
                        }
                        String strA10 = f.a(cursorRawQuery, contentValues, "radiorate64aacurl");
                        if (!TextUtils.isEmpty(strA10)) {
                            track.setRadioRate64AacUrl(strA10);
                        }
                        String strA11 = f.a(cursorRawQuery, contentValues, "radiorate24tsurl");
                        if (!TextUtils.isEmpty(strA11)) {
                            track.setRadioRate24TsUrl(strA11);
                        }
                        String strA12 = f.a(cursorRawQuery, contentValues, "radiorate24aacurl");
                        if (!TextUtils.isEmpty(strA12)) {
                            track.setRadioRate24AacUrl(strA12);
                        }
                        String strA13 = f.a(cursorRawQuery, contentValues, "radioname");
                        if (!TextUtils.isEmpty(strA13)) {
                            track.setRadioName(strA13);
                        }
                        String strA14 = f.a(cursorRawQuery, contentValues, "playurl64m4a");
                        if (!TextUtils.isEmpty(strA14)) {
                            track.setPlayUrl64M4a(strA14);
                        }
                        String strA15 = f.a(cursorRawQuery, contentValues, "playurl64");
                        if (!TextUtils.isEmpty(strA15)) {
                            track.setPlayUrl64(strA15);
                        }
                        String strA16 = f.a(cursorRawQuery, contentValues, "playurl32");
                        if (!TextUtils.isEmpty(strA16)) {
                            track.setPlayUrl32(strA16);
                        }
                        String strA17 = f.a(cursorRawQuery, contentValues, "downloadurl");
                        if (!TextUtils.isEmpty(strA17)) {
                            track.setDownloadUrl(strA17);
                        }
                        String strA18 = f.a(cursorRawQuery, contentValues, "downloadedsavefilepath");
                        if (!TextUtils.isEmpty(strA18)) {
                            track.setDownloadedSaveFilePath(strA18);
                        }
                        String strA19 = f.a(cursorRawQuery, contentValues, "playurl24m4a");
                        if (!TextUtils.isEmpty(strA19)) {
                            track.setPlayUrl24M4a(strA19);
                        }
                        String strA20 = f.a(cursorRawQuery, contentValues, "playsize64m4a");
                        if (!TextUtils.isEmpty(strA20)) {
                            track.setPlaySize64m4a(strA20);
                        }
                        String strA21 = f.a(cursorRawQuery, contentValues, "endtime");
                        if (!TextUtils.isEmpty(strA21)) {
                            track.setEndTime(strA21);
                        }
                        String strA22 = f.a(cursorRawQuery, contentValues, "playsize24m4a");
                        if (!TextUtils.isEmpty(strA22)) {
                            track.setPlaySize24M4a(strA22);
                        }
                        String strA23 = f.a(cursorRawQuery, contentValues, "playpathhq");
                        if (!TextUtils.isEmpty(strA23)) {
                            track.setPlayPathHq(strA23);
                        }
                        long jB = f.b(cursorRawQuery, contentValues, "updatedat");
                        if (jB != Long.MAX_VALUE) {
                            track.setUpdatedAt(jB);
                        }
                        long jB2 = f.b(cursorRawQuery, contentValues, Oauth2AccessToken.KEY_UID);
                        if (jB2 != Long.MAX_VALUE) {
                            track.setUid(jB2);
                        }
                        long jB3 = f.b(cursorRawQuery, contentValues, "scheduleid");
                        if (jB3 != Long.MAX_VALUE) {
                            track.setScheduleId(jB3);
                        }
                        long jB4 = f.b(cursorRawQuery, contentValues, "createdat");
                        if (jB4 != Long.MAX_VALUE) {
                            track.setCreatedAt(jB4);
                        }
                        double d = f.d(cursorRawQuery, contentValues, "discountedprice");
                        if (d != Double.MAX_VALUE) {
                            track.setDiscountedPrice(d);
                        }
                        long jB5 = f.b(cursorRawQuery, contentValues, "downloadcreated");
                        if (jB5 != Long.MAX_VALUE) {
                            track.setDownloadCreated(jB5);
                        }
                        long jB6 = f.b(cursorRawQuery, contentValues, "radioid");
                        if (jB6 != Long.MAX_VALUE) {
                            track.setRadioId(jB6);
                        }
                        long jB7 = f.b(cursorRawQuery, contentValues, "programid");
                        if (jB7 != Long.MAX_VALUE) {
                            track.setProgramId(jB7);
                        }
                        double d2 = f.d(cursorRawQuery, contentValues, com.ximalaya.ting.android.host.xdcs.a.b.PRICE);
                        if (d2 != Double.MAX_VALUE) {
                            track.setPrice(d2);
                        }
                        long jB8 = f.b(cursorRawQuery, contentValues, "downloadsize");
                        if (jB8 != Long.MAX_VALUE) {
                            track.setDownloadSize(jB8);
                        }
                        long jB9 = f.b(cursorRawQuery, contentValues, "downloadtime");
                        if (jB9 != Long.MAX_VALUE) {
                            track.setDownloadTime(jB9);
                        }
                        long jB10 = f.b(cursorRawQuery, contentValues, "downloadedsize");
                        if (jB10 != Long.MAX_VALUE) {
                            track.setDownloadedSize(jB10);
                        }
                        int iC = f.c(cursorRawQuery, contentValues, "playsource");
                        if (iC != Integer.MAX_VALUE) {
                            track.setPlaySource(iC);
                        }
                        int iC2 = f.c(cursorRawQuery, contentValues, "downloadstatus");
                        if (iC2 != Integer.MAX_VALUE) {
                            track.setDownloadStatus(iC2);
                        }
                        int iC3 = f.c(cursorRawQuery, contentValues, "duration");
                        if (iC3 != Integer.MAX_VALUE) {
                            track.setDuration(iC3);
                        }
                        int iC4 = f.c(cursorRawQuery, contentValues, "playsize64");
                        if (iC4 != Integer.MAX_VALUE) {
                            track.setPlaySize64(iC4);
                        }
                        int iC5 = f.c(cursorRawQuery, contentValues, "pricetypeenum");
                        if (iC5 != Integer.MAX_VALUE) {
                            track.setPriceTypeEnum(iC5);
                        }
                        int iC6 = f.c(cursorRawQuery, contentValues, "playsize32");
                        if (iC6 != Integer.MAX_VALUE) {
                            track.setPlaySize32(iC6);
                        }
                        int iC7 = f.c(cursorRawQuery, contentValues, "protocolversion");
                        if (iC7 != Integer.MAX_VALUE) {
                            track.setProtocolVersion(iC7);
                        }
                        int iC8 = f.c(cursorRawQuery, contentValues, "favoritecount");
                        if (iC8 != Integer.MAX_VALUE) {
                            track.setFavoriteCount(iC8);
                        }
                        int iC9 = f.c(cursorRawQuery, contentValues, "free");
                        if (iC9 != Integer.MAX_VALUE) {
                            track.setFree(iC9 == 1);
                        }
                        int iC10 = f.c(cursorRawQuery, contentValues, "downloadcount");
                        if (iC10 != Integer.MAX_VALUE) {
                            track.setDownloadCount(iC10);
                        }
                        int iC11 = f.c(cursorRawQuery, contentValues, "playcount");
                        if (iC11 != Integer.MAX_VALUE) {
                            track.setPlayCount(iC11);
                        }
                        int iC12 = f.c(cursorRawQuery, contentValues, "orderpositon");
                        if (iC12 != Integer.MAX_VALUE) {
                            track.setOrderPositon(iC12);
                        }
                        int iC13 = f.c(cursorRawQuery, contentValues, "commentcount");
                        if (iC13 != Integer.MAX_VALUE) {
                            track.setCommentCount(iC13);
                        }
                        int iC14 = f.c(cursorRawQuery, contentValues, "ordernum");
                        if (iC14 != Integer.MAX_VALUE) {
                            track.setOrderNum(iC14);
                        }
                        int iC15 = f.c(cursorRawQuery, contentValues, "chargefilesize");
                        if (iC15 != Integer.MAX_VALUE) {
                            track.setChargeFileSize(iC15);
                        }
                        int iC16 = f.c(cursorRawQuery, contentValues, "source");
                        if (iC16 != Integer.MAX_VALUE) {
                            track.setSource(iC16);
                        }
                        int iC17 = f.c(cursorRawQuery, contentValues, "ispaid");
                        if (iC17 != Integer.MAX_VALUE) {
                            track.setPaid(iC17 == 1);
                        }
                        int iC18 = f.c(cursorRawQuery, contentValues, "blocknum");
                        if (iC18 != Integer.MAX_VALUE) {
                            track.setBlockNum(iC18);
                        }
                        int iC19 = f.c(cursorRawQuery, contentValues, "blockindex");
                        if (iC19 != Integer.MAX_VALUE) {
                            track.setBlockIndex(iC19);
                        }
                        int iC20 = f.c(cursorRawQuery, contentValues, "authorized");
                        if (iC20 != Integer.MAX_VALUE) {
                            track.setAuthorized(iC20 == 1);
                        }
                        int iC21 = f.c(cursorRawQuery, contentValues, "islike");
                        if (iC21 != Integer.MAX_VALUE) {
                            track.setLike(iC21 == 1);
                        }
                        int iC22 = f.c(cursorRawQuery, contentValues, "isautopaused");
                        if (iC22 != Integer.MAX_VALUE) {
                            track.setAutoPaused(iC22 == 1);
                        }
                        int iC23 = f.c(cursorRawQuery, contentValues, "lastplayedmills");
                        if (iC23 != Integer.MAX_VALUE) {
                            track.setLastPlayedMills(iC23);
                        }
                        Announcer announcer = new Announcer();
                        long jB11 = f.b(cursorRawQuery, contentValues, "announcerid");
                        if (jB11 != Long.MAX_VALUE) {
                            announcer.setAnnouncerId(jB11);
                            String strA24 = f.a(cursorRawQuery, contentValues, "avatarurl");
                            if (!TextUtils.isEmpty(strA24)) {
                                announcer.setAvatarUrl(strA24);
                            }
                            String strA25 = f.a(cursorRawQuery, contentValues, "nickname");
                            if (!TextUtils.isEmpty(strA25)) {
                                announcer.setNickname(strA25);
                            }
                            long jB12 = f.b(cursorRawQuery, contentValues, "followercount");
                            if (jB12 != Long.MAX_VALUE) {
                                announcer.setFollowerCount(jB12);
                            }
                            int iC24 = f.c(cursorRawQuery, contentValues, "verified");
                            if (iC24 != Integer.MAX_VALUE) {
                                if (iC24 != 1) {
                                    z = false;
                                }
                                announcer.setVerified(z);
                            }
                        } else {
                            track.setDownloadStatus(3);
                        }
                        track.setAnnouncer(announcer);
                        SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
                        long jB13 = f.b(cursorRawQuery, contentValues, "albumid");
                        if (jB13 != 2147483647L) {
                            subordinatedAlbum.setAlbumId(jB13);
                            String strA26 = f.a(cursorRawQuery, contentValues, "albumtitle");
                            if (!TextUtils.isEmpty(strA26)) {
                                subordinatedAlbum.setAlbumTitle(strA26);
                            }
                            String strA27 = f.a(cursorRawQuery, contentValues, "coverurllarge", false, 70);
                            if (!TextUtils.isEmpty(strA27)) {
                                subordinatedAlbum.setCoverUrlLarge(strA27);
                            }
                            String strA28 = f.a(cursorRawQuery, contentValues, "coverurlmiddle", false, 71);
                            if (!TextUtils.isEmpty(strA28)) {
                                subordinatedAlbum.setCoverUrlMiddle(strA28);
                            }
                            String strA29 = f.a(cursorRawQuery, contentValues, "coverurlsmall", false, 72);
                            if (!TextUtils.isEmpty(strA29)) {
                                subordinatedAlbum.setCoverUrlSmall(strA29);
                            }
                            long jB14 = f.b(cursorRawQuery, contentValues, "uptodatetime");
                            if (jB14 != Long.MAX_VALUE) {
                                subordinatedAlbum.setUptoDateTime(jB14);
                            }
                        } else {
                            track.setDownloadStatus(3);
                        }
                        track.setAlbum(subordinatedAlbum);
                        list.add(track);
                        a.g(sQLiteDatabase).c(contentValues);
                    }
                }
                sQLiteDatabase.execSQL("drop table if exists subordinatedalbum");
                sQLiteDatabase.execSQL("drop table if exists announcer");
                sQLiteDatabase.execSQL("drop table if exists track");
                sQLiteDatabase.setTransactionSuccessful();
                com.ximalaya.ting.android.xmutil.d.logFuncRunTime("DatabaseUtils end_copy_db");
            } catch (Exception e) {
                e.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.i("DatabaseUtils", "copyOldDbToNewDb" + e.toString());
                com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                if (bVar != null) {
                    bVar.O("DatabaseUtils", "copyOldDbToNewDb:" + e.toString());
                }
            } finally {
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
                if (0 != 0) {
                    cursorRawQuery.close();
                }
            }
        }
    }

    public static Track h(Cursor cursor) {
        Track track = new Track();
        track.setPlaySize32(cursor.getInt(cursor.getColumnIndex("playsize32")));
        track.setScheduleId(cursor.getLong(cursor.getColumnIndex("scheduleid")));
        track.setDownloadSize(cursor.getLong(cursor.getColumnIndex("downloadsize")));
        track.setDownloadUrl(cursor.getString(cursor.getColumnIndex("downloadurl")));
        track.setCoverUrlLarge(cursor.getString(cursor.getColumnIndex("trackcoverurllarge")));
        track.setCoverUrlMiddle(cursor.getString(cursor.getColumnIndex("trackcoverurlmiddle")));
        track.setPlayUrl32(cursor.getString(cursor.getColumnIndex("playurl32")));
        track.setEndTime(cursor.getString(cursor.getColumnIndex("endtime")));
        track.setDownloadedSaveFilePath(cursor.getString(cursor.getColumnIndex("downloadedsavefilepath")));
        track.setRadioRate24AacUrl(cursor.getString(cursor.getColumnIndex("radiorate24aacurl")));
        track.setDownloadStatus(cursor.getInt(cursor.getColumnIndex("downloadstatus")));
        track.setStartTime(cursor.getString(cursor.getColumnIndex("starttime")));
        track.setRadioId(cursor.getInt(cursor.getColumnIndex("radioid")));
        track.setTrackIntro(cursor.getString(cursor.getColumnIndex("trackintro")));
        track.setPlayUrl64(cursor.getString(cursor.getColumnIndex("playurl64")));
        track.setDownloadCount(cursor.getInt(cursor.getColumnIndex("downloadcount")));
        track.setPlayUrl64M4a(cursor.getString(cursor.getColumnIndex("playurl64m4a")));
        track.setOrderNum(cursor.getInt(cursor.getColumnIndex("ordernum")));
        track.setPlaySize64(cursor.getInt(cursor.getColumnIndex("playsize64")));
        track.setLastPlayedMills(cursor.getInt(cursor.getColumnIndex("lastplayedmills")));
        track.setAutoPaused(cursor.getInt(cursor.getColumnIndex("isautopaused")) == 1);
        track.setPlayCount(cursor.getInt(cursor.getColumnIndex("playcount")));
        track.setLike(cursor.getInt(cursor.getColumnIndex("islike")) == 1);
        track.setRadioName(cursor.getString(cursor.getColumnIndex("radioname")));
        track.setSequenceId(cursor.getString(cursor.getColumnIndex("sequenceid")));
        track.setRadioRate64TsUrl(cursor.getString(cursor.getColumnIndex("radiorate64tsurl")));
        track.setTrackTitle(cursor.getString(cursor.getColumnIndex("tracktitle")));
        track.setCoverUrlSmall(cursor.getString(cursor.getColumnIndex("trackcoverurlsmall")));
        track.setRadioRate64AacUrl(cursor.getString(cursor.getColumnIndex("radiorate64aacurl")));
        track.setRadioRate24TsUrl(cursor.getString(cursor.getColumnIndex("radiorate24tsurl")));
        track.setTrackTags(cursor.getString(cursor.getColumnIndex("tracktags")));
        track.setPlaySource(cursor.getInt(cursor.getColumnIndex("playsource")));
        track.setKind("track");
        track.setProgramId(cursor.getInt(cursor.getColumnIndex("programid")));
        track.setCreatedAt(cursor.getLong(cursor.getColumnIndex("createdat")));
        track.setDownloadTime(cursor.getLong(cursor.getColumnIndex("downloadtime")));
        track.setPlaySize64m4a(cursor.getString(cursor.getColumnIndex("playsize64m4a")));
        track.setDownloadedSize(cursor.getInt(cursor.getColumnIndex("downloadedsize")));
        track.setDataId(cursor.getLong(cursor.getColumnIndex("dataid")));
        track.setCommentCount(cursor.getInt(cursor.getColumnIndex("commentcount")));
        track.setUpdatedAt(cursor.getLong(cursor.getColumnIndex("updatedat")));
        track.setDuration(cursor.getInt(cursor.getColumnIndex("duration")));
        track.setPlayUrl24M4a(cursor.getString(cursor.getColumnIndex("playurl24m4a")));
        track.setSource(cursor.getInt(cursor.getColumnIndex("source")));
        track.setFavoriteCount(cursor.getInt(cursor.getColumnIndex("favoritecount")));
        track.setPlaySize24M4a(cursor.getString(cursor.getColumnIndex("playsize24m4a")));
        track.setUid(cursor.getLong(cursor.getColumnIndex(Oauth2AccessToken.KEY_UID)));
        track.setPrice(cursor.getDouble(cursor.getColumnIndex(com.ximalaya.ting.android.host.xdcs.a.b.PRICE)));
        track.setDiscountedPrice(cursor.getDouble(cursor.getColumnIndex("discountedprice")));
        track.setFree(cursor.getInt(cursor.getColumnIndex("free")) == 1);
        track.setAuthorized(cursor.getInt(cursor.getColumnIndex("authorized")) == 1);
        track.setPaid(cursor.getInt(cursor.getColumnIndex("ispaid")) == 1);
        track.setBlockIndex(cursor.getInt(cursor.getColumnIndex("blockindex")));
        track.setBlockNum(cursor.getInt(cursor.getColumnIndex("blocknum")));
        track.setProtocolVersion(cursor.getInt(cursor.getColumnIndex("protocolversion")));
        track.setChargeFileSize(cursor.getInt(cursor.getColumnIndex("chargefilesize")));
        track.setDownloadCreated(cursor.getLong(cursor.getColumnIndex("downloadcreated")));
        track.setPlayPathHq(cursor.getString(cursor.getColumnIndex("playpathhq")));
        track.setOrderPositon(cursor.getInt(cursor.getColumnIndex("orderpositon")));
        track.setOrderPositionInAlbum(cursor.getInt(cursor.getColumnIndex("orderpositioninalbum")));
        track.setTrackQualityLevel(cursor.getInt(cursor.getColumnIndex("track_quality_level")) - 1);
        track.setHighestQualityLevel(cursor.getInt(cursor.getColumnIndex("highest_quality_level")));
        track.setDownloadQualityLevel(cursor.getInt(cursor.getColumnIndex("download_quality_level")));
        track.setVideoDownloadUrl(cursor.getString(cursor.getColumnIndex("video_download_url")));
        track.setDownloadedVideoSaveFilePath(cursor.getString(cursor.getColumnIndex("video_downloaded_save_path")));
        track.setVideoDownloadSize(cursor.getLong(cursor.getColumnIndex("video_download_size")));
        track.setVideoDownloadedSize(cursor.getLong(cursor.getColumnIndex("video_downloaded_size")));
        track.setVideoDownloadStatus(cursor.getInt(cursor.getColumnIndex("video_download_status")) - 2);
        track.setAuthorizedType(cursor.getInt(cursor.getColumnIndex("authorized_type")));
        Announcer announcer = new Announcer();
        announcer.setNickname(cursor.getString(cursor.getColumnIndex("nickname")));
        announcer.setVerified(cursor.getInt(cursor.getColumnIndex("verified")) == 1);
        announcer.setAvatarUrl(cursor.getString(cursor.getColumnIndex("avatarurl")));
        announcer.setFollowerCount(cursor.getLong(cursor.getColumnIndex("followercount")));
        announcer.setAnnouncerId(cursor.getLong(cursor.getColumnIndex("announcerid")));
        track.setAnnouncer(announcer);
        SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
        subordinatedAlbum.setUptoDateTime(cursor.getLong(cursor.getColumnIndex("uptodatetime")));
        subordinatedAlbum.setCoverUrlLarge(cursor.getString(cursor.getColumnIndex("albumcoverurllarge")));
        subordinatedAlbum.setCoverUrlMiddle(cursor.getString(cursor.getColumnIndex("albumcoverurlmiddle")));
        subordinatedAlbum.setAlbumTitle(cursor.getString(cursor.getColumnIndex("albumtitle")));
        subordinatedAlbum.setCoverUrlSmall(cursor.getString(cursor.getColumnIndex("albumcoverurlsmall")));
        subordinatedAlbum.setAlbumId(cursor.getLong(cursor.getColumnIndex("albumid")));
        subordinatedAlbum.setSerializeStatus(cursor.getInt(cursor.getColumnIndex("serializestatus")));
        track.setAlbum(subordinatedAlbum);
        return track;
    }

    public static void b(Track track, ContentValues contentValues) {
        if (track == null || contentValues == null) {
            return;
        }
        contentValues.put("tracktitle", track.getTrackTitle());
        contentValues.put("tracktags", track.getTrackTags());
        contentValues.put("trackintro", track.getTrackIntro());
        contentValues.put("starttime", track.getStartTime());
        contentValues.put("sequenceid", track.getSequenceId());
        contentValues.put("radiorate64tsurl", track.getRadioRate64TsUrl());
        contentValues.put("trackcoverurllarge", track.getCoverUrlLarge());
        contentValues.put("trackcoverurlmiddle", track.getCoverUrlMiddle());
        contentValues.put("trackcoverurlsmall", track.getCoverUrlSmall());
        contentValues.put("radiorate64aacurl", track.getRadioRate64AacUrl());
        contentValues.put("radiorate24tsurl", track.getRadioRate24TsUrl());
        contentValues.put("radiorate24aacurl", track.getRadioRate64AacUrl());
        contentValues.put("radioname", track.getRadioName());
        contentValues.put("playurl64m4a", track.getPlayUrl64M4a());
        contentValues.put("playurl64", track.getPlayUrl64());
        contentValues.put("playurl32", track.getPlayUrl32());
        contentValues.put("downloadurl", track.getDownloadUrl());
        contentValues.put("downloadedsavefilepath", track.getDownloadedSaveFilePath());
        contentValues.put("playurl24m4a", track.getPlayUrl24M4a());
        contentValues.put("playsize64m4a", track.getPlaySize64m4a());
        contentValues.put("endtime", track.getEndTime());
        contentValues.put("playsize24m4a", track.getPlaySize24M4a());
        contentValues.put("playpathhq", track.getPlayPathHq());
        contentValues.put("updatedat", Long.valueOf(track.getUpdatedAt()));
        contentValues.put(Oauth2AccessToken.KEY_UID, Long.valueOf(track.getUid()));
        contentValues.put("scheduleid", Long.valueOf(track.getScheduleId()));
        contentValues.put("createdat", Long.valueOf(track.getCreatedAt()));
        contentValues.put("discountedprice", Double.valueOf(track.getDiscountedPrice()));
        contentValues.put("downloadcreated", Long.valueOf(track.getDownloadCreated()));
        contentValues.put("radioid", Long.valueOf(track.getRadioId()));
        contentValues.put("programid", Long.valueOf(track.getProgramId()));
        contentValues.put(com.ximalaya.ting.android.host.xdcs.a.b.PRICE, Double.valueOf(track.getPrice()));
        contentValues.put("downloadsize", Long.valueOf(track.getDownloadedSize()));
        contentValues.put("downloadtime", Long.valueOf(track.getDownloadTime()));
        contentValues.put("downloadedsize", Long.valueOf(track.getDownloadedSize()));
        contentValues.put("playsource", Integer.valueOf(track.getPlaySource()));
        contentValues.put("downloadstatus", Integer.valueOf(track.getDownloadStatus()));
        contentValues.put("duration", Integer.valueOf(track.getDuration()));
        contentValues.put("playsize64", Integer.valueOf(track.getPlaySize64()));
        contentValues.put("pricetypeenum", Integer.valueOf(track.getPriceTypeEnum()));
        contentValues.put("playsize32", Integer.valueOf(track.getPlaySize32()));
        contentValues.put("protocolversion", Integer.valueOf(track.getProtocolVersion()));
        contentValues.put("favoritecount", Integer.valueOf(track.getFavoriteCount()));
        contentValues.put("free", Boolean.valueOf(track.isFree()));
        contentValues.put("downloadcount", Integer.valueOf(track.getDownloadCount()));
        contentValues.put("playcount", Integer.valueOf(track.getPlayCount()));
        contentValues.put("orderpositon", Integer.valueOf(track.getOrderPositon()));
        contentValues.put("orderpositioninalbum", Integer.valueOf(track.getOrderPositionInAlbum()));
        contentValues.put("commentcount", Integer.valueOf(track.getCommentCount()));
        contentValues.put("ordernum", Integer.valueOf(track.getOrderNum()));
        contentValues.put("chargefilesize", Integer.valueOf(track.getChargeFileSize()));
        contentValues.put("source", Integer.valueOf(track.getSource()));
        contentValues.put("ispaid", Boolean.valueOf(track.isPaid()));
        contentValues.put("blocknum", Integer.valueOf(track.getBlockNum()));
        contentValues.put("blockindex", Integer.valueOf(track.getBlockIndex()));
        contentValues.put("authorized", Boolean.valueOf(track.isAuthorized()));
        contentValues.put("islike", Boolean.valueOf(track.isLike()));
        contentValues.put("isautopaused", Boolean.valueOf(track.isAutoPaused()));
        contentValues.put("lastplayedmills", Integer.valueOf(track.getLastPlayedMills()));
        contentValues.put("dataid", Long.valueOf(track.getDataId()));
        contentValues.put("track_quality_level", Integer.valueOf(track.getTrackQualityLevel() + 1));
        contentValues.put("highest_quality_level", Integer.valueOf(track.getHighestQualityLevel()));
        contentValues.put("download_quality_level", Integer.valueOf(track.getDownloadQualityLevel()));
        contentValues.put("video_download_url", track.getVideoDownloadUrl());
        contentValues.put("video_downloaded_save_path", track.getDownloadedVideoSaveFilePath());
        contentValues.put("video_download_size", Long.valueOf(track.getVideoDownloadSize()));
        contentValues.put("video_downloaded_size", Long.valueOf(track.getVideoDownloadedSize()));
        contentValues.put("video_download_status", Integer.valueOf(track.getVideoDownloadStatus() + 2));
        contentValues.put("authorized_type", Integer.valueOf(track.getAuthorizedType()));
        Announcer announcer = track.getAnnouncer();
        if (announcer != null) {
            contentValues.put("avatarurl", announcer.getAvatarUrl());
            contentValues.put("nickname", announcer.getNickname());
            contentValues.put("followercount", Long.valueOf(announcer.getFollowerCount()));
            contentValues.put("announcerid", Long.valueOf(announcer.getAnnouncerId()));
            contentValues.put("verified", Boolean.valueOf(announcer.isVerified()));
        }
        SubordinatedAlbum album = track.getAlbum();
        if (album != null) {
            contentValues.put("albumtitle", album.getAlbumTitle());
            contentValues.put("albumcoverurllarge", album.getCoverUrlLarge());
            contentValues.put("albumcoverurlmiddle", album.getCoverUrlMiddle());
            contentValues.put("albumcoverurlsmall", album.getCoverUrlSmall());
            contentValues.put("albumid", Long.valueOf(album.getAlbumId()));
            contentValues.put("uptodatetime", Long.valueOf(album.getUptoDateTime()));
            contentValues.put("serializestatus", Integer.valueOf(album.getSerializeStatus()));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean b(String str, SQLiteDatabase sQLiteDatabase) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master  where type ='table' and name ='" + str.trim() + "' ", null);
                if (cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0) {
                    z = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.i("DatabaseUtils", "tableIsExist " + str + e.toString());
                com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
                if (bVar != null) {
                    bVar.O("DatabaseUtils", "tableIsExist:" + e.toString());
                }
            }
            return z;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    public static boolean c(List<Track> list, long j) {
        for (Track track : list) {
            if (track != null && track.getDataId() == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0107 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h(android.database.sqlite.SQLiteDatabase r7) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ximalaya.ting.android.downloadservice.a.e.h(android.database.sqlite.SQLiteDatabase):void");
    }
}
