package com.ximalaya.ting.android.loginservice;

/* JADX INFO: loaded from: classes2.dex */
public class LoginBpIdConstants {

    private static final class Holde {
        private static LoginBpIdConstants single = new LoginBpIdConstants();

        private Holde() {
        }
    }

    public static LoginBpIdConstants getInstance() {
        return Holde.single;
    }

    public long getSendSmsForLoginBpId() {
        return 1 == ConstantsForLogin.environmentId ? 139L : 143L;
    }

    public long getSendSmsForThirdCheckLoginBpId() {
        return 1 == ConstantsForLogin.environmentId ? 152L : 208L;
    }

    public long getSendSmsForBindBpId() {
        return 1 == ConstantsForLogin.environmentId ? 139L : 143L;
    }

    public long getLoginByPswBpId() {
        return 1 == ConstantsForLogin.environmentId ? 139L : 143L;
    }

    public long getSendSmsForCheckLoginBpId() {
        return 1 == ConstantsForLogin.environmentId ? 152L : 208L;
    }
}
