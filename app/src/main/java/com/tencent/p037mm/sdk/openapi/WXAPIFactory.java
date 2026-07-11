package com.tencent.p037mm.sdk.openapi;

import android.content.Context;
import android.content.Intent;

/** Stub replacing decompiled WeChat SDK. WeChat features are no-ops. */
public final class WXAPIFactory {
    public static IWXAPI createWXAPI(Context context, String appId, boolean checkSignature) {
        return new IWXAPI() {
            @Override public boolean registerApp(String appId) { return false; }
            @Override public int getWXAppSupportAPI() { return 0; }
            @Override public boolean sendReq(BaseReq req) { return false; }
            @Override public boolean handleIntent(Intent intent, IWXAPIEventHandler handler) { return false; }
        };
    }
    private WXAPIFactory() {}
}
