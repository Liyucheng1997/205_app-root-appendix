package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p031f.C0582v;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bf */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0276bf extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NetBookLibDownActivity f1633m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ C0582v f1634n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0276bf(NetBookLibDownActivity netBookLibDownActivity, Context context, boolean z, C0582v c0582v) {
        super(context, z);
        this.f1633m = netBookLibDownActivity;
        this.f1634n = c0582v;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (!new File(this.f567k).exists()) {
            Toast.makeText(this.f1633m.f879b, "下载失败.", 0).show();
        } else {
            this.f1633m.m968c(this.f1634n);
            Toast.makeText(this.f1633m.f879b, "下载成功,正在解压", 1).show();
        }
    }
}
