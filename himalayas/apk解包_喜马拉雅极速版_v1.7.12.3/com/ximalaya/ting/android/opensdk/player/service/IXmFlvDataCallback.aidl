// IXmFlvDataCallback.aidl
package com.ximalaya.ting.android.opensdk.player.service;

// Declare any non-default types here with import statements

interface IXmFlvDataCallback {
    void dataOutput(int type ,in byte[] bytes);
}
