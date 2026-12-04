package com.vivo.push;

import android.text.TextUtils;
import com.vivo.push.model.SubscribeAppInfo;
import com.vivo.push.model.UnvarnishedMessage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnvarnishedMessage f4325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager.LocalMessageCallback f4326b;
    final /* synthetic */ LocalAliasTagsManager c;

    j(LocalAliasTagsManager localAliasTagsManager, UnvarnishedMessage unvarnishedMessage, LocalAliasTagsManager.LocalMessageCallback localMessageCallback) {
        this.c = localAliasTagsManager;
        this.f4325a = unvarnishedMessage;
        this.f4326b = localMessageCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int targetType = this.f4325a.getTargetType();
        String tragetContent = this.f4325a.getTragetContent();
        if (!TextUtils.isEmpty(tragetContent) && targetType != 0) {
            switch (targetType) {
                case 3:
                    SubscribeAppInfo subscribeAppInfo = this.c.mSubscribeAppAliasManager.getSubscribeAppInfo();
                    if (subscribeAppInfo == null || subscribeAppInfo.getTargetStatus() != 1 || !subscribeAppInfo.getName().equals(tragetContent)) {
                        p.a().b(LocalAliasTagsManager.DEFAULT_LOCAL_REQUEST_ID, tragetContent);
                        com.vivo.push.util.o.a(LocalAliasTagsManager.TAG, tragetContent + " has ignored ; current Alias is " + subscribeAppInfo);
                        return;
                    }
                    break;
                case 4:
                    List<String> subscribeTags = this.c.mSubscribeAppTagManager.getSubscribeTags();
                    if (subscribeTags == null || !subscribeTags.contains(tragetContent)) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        arrayList.add(tragetContent);
                        p.a().b(LocalAliasTagsManager.DEFAULT_LOCAL_REQUEST_ID, arrayList);
                        com.vivo.push.util.o.a(LocalAliasTagsManager.TAG, tragetContent + " has ignored ; current tags is " + subscribeTags);
                        return;
                    }
                    break;
            }
        }
        this.c.mHandler.post(new k(this));
    }
}
