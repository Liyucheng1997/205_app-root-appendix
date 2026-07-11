package com.ghosun.dict.wxapi;

import android.app.Activity;
import android.os.Bundle;
import com.android.p017d.p018a.C0214b;
import com.ghosun.dict.MyApplication;
import com.p013a.C0201b;
import com.tencent.p037mm.sdk.openapi.BaseReq;
import com.tencent.p037mm.sdk.openapi.BaseResp;
import com.tencent.p037mm.sdk.openapi.IWXAPIEventHandler;

/* JADX INFO: loaded from: classes.dex */
public class WXEntryActivity extends Activity implements IWXAPIEventHandler {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        C0214b.m717a(this).f575a.handleIntent(getIntent(), this);
        super.onCreate(bundle);
    }

    @Override // com.tencent.p037mm.sdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    @Override // com.tencent.p037mm.sdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        switch (baseResp.errCode) {
            case 0:
                if (baseResp.transaction.indexOf("down_book_share") == 0) {
                    MyApplication.f546b.edit().putBoolean(baseResp.transaction.substring("down_book_share".length()), true).commit();
                }
                MyApplication.f546b.edit().putLong("ETYMA_USED_DAYS_DATE", new C0201b().m656a(30).m660b()).commit();
                break;
        }
        finish();
    }
}
