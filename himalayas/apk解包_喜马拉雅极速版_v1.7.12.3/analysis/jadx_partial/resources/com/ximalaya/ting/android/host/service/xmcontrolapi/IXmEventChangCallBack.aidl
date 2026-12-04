// IXmEventChangCallBack.aidl
package com.ximalaya.ting.android.host.service.xmcontrolapi;

// Declare any non-default types here with import statements

interface IXmEventChangCallBack {
    oneway void onEvnet(String paramString, in Bundle result);
}
