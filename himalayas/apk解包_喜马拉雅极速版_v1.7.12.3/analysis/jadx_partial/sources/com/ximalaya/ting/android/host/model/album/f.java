package com.ximalaya.ting.android.host.model.album;

import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private String achieve;
    private String buyNotes;
    private String campServiceIntro;
    private String detailCoverPath;
    private com.ximalaya.ting.android.opensdk.model.track.a<Track> freeTrackList;
    private b hotComments;
    private String industryRecommend;
    private String introRich;
    private List<String> listenedUserLogos;
    private com.ximalaya.ting.android.opensdk.model.track.a<Track> newContents;
    private String other_content;
    private String other_title;
    private String personalDescription;
    private String staff;
    private String suitable;
    private q<Track> tracks;
    private com.ximalaya.ting.android.opensdk.model.track.a<Track> trailerTracks;

    public List<String> getListenedUserLogos() {
        return this.listenedUserLogos;
    }

    public void setListenedUserLogos(List<String> list) {
        this.listenedUserLogos = list;
    }

    public String getSuitable() {
        return this.suitable;
    }

    public void setSuitable(String str) {
        this.suitable = str;
    }

    public String getAchieve() {
        return this.achieve;
    }

    public void setAchieve(String str) {
        this.achieve = str;
    }

    public String getBuyNotes() {
        return this.buyNotes;
    }

    public void setBuyNotes(String str) {
        this.buyNotes = str;
    }

    public String getOther_title() {
        return this.other_title;
    }

    public void setOther_title(String str) {
        this.other_title = str;
    }

    public String getOther_content() {
        return this.other_content;
    }

    public void setOther_content(String str) {
        this.other_content = str;
    }

    public com.ximalaya.ting.android.opensdk.model.track.a<Track> getFreeTrackList() {
        return this.freeTrackList;
    }

    public void setFreeTrackList(com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar) {
        this.freeTrackList = aVar;
    }

    public b getHotComments() {
        return this.hotComments;
    }

    public void setHotComments(b bVar) {
        this.hotComments = bVar;
    }

    public com.ximalaya.ting.android.opensdk.model.track.a<Track> getNewContents() {
        return this.newContents;
    }

    public void setNewContents(com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar) {
        this.newContents = aVar;
    }

    public String getIntroRich() {
        return this.introRich;
    }

    public void setIntroRich(String str) {
        this.introRich = str;
    }

    public String getPersonalDescription() {
        return this.personalDescription;
    }

    public void setPersonalDescription(String str) {
        this.personalDescription = str;
    }

    public String getDetailCoverPath() {
        return this.detailCoverPath;
    }

    public void setDetailCoverPath(String str) {
        this.detailCoverPath = str;
    }

    public com.ximalaya.ting.android.opensdk.model.track.a<Track> getTrailerTracks() {
        return this.trailerTracks;
    }

    public void setTrailerTracks(com.ximalaya.ting.android.opensdk.model.track.a<Track> aVar) {
        this.trailerTracks = aVar;
    }

    public String getIndustryRecommend() {
        return this.industryRecommend;
    }

    public void setIndustryRecommend(String str) {
        this.industryRecommend = str;
    }

    public String getStaff() {
        return this.staff;
    }

    public void setStaff(String str) {
        this.staff = str;
    }

    public q<Track> getPageListTracks() {
        return this.tracks;
    }

    public void setPageListTracks(q<Track> qVar) {
        this.tracks = qVar;
    }

    public String getCampServiceIntro() {
        return this.campServiceIntro;
    }

    public void setCampServiceIntro(String str) {
        this.campServiceIntro = str;
    }
}
