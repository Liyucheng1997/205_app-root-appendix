package com.tencent.p037mm.sdk.openapi;

import android.content.Intent;

/** Stub replacing decompiled WeChat SDK. */
public interface IWXAPI {
    boolean registerApp(String appId);
    int getWXAppSupportAPI();
    boolean sendReq(BaseReq req);
    boolean handleIntent(Intent intent, IWXAPIEventHandler handler);
}
