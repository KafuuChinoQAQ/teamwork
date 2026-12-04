package com.huawei.hms.api;

import com.huawei.hms.api.Api.ApiOptions;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Api<O extends ApiOptions> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options<O> f2801b;

    public interface ApiOptions {

        public interface HasOptions extends ApiOptions {
        }

        public static final class NoOptions implements NotRequiredOptions {
        }

        public interface NotRequiredOptions extends ApiOptions {
        }

        public interface Optional extends HasOptions, NotRequiredOptions {
        }
    }

    public Api(String str) {
        this.f2800a = str;
        this.f2801b = null;
    }

    public Api(String str, Options<O> options) {
        this.f2800a = str;
        this.f2801b = options;
    }

    public String getApiName() {
        return this.f2800a;
    }

    public Options<O> getOptions() {
        return this.f2801b;
    }

    public static abstract class Options<O> {
        public List<Scope> getScopeList(O o) {
            return Collections.emptyList();
        }

        public List<PermissionInfo> getPermissionInfoList(O o) {
            return Collections.emptyList();
        }
    }
}
