package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ev */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0373ev extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ C0371et f1787m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0373ev(C0371et c0371et, Context context, boolean z) {
        super(context, z);
        this.f1787m = c0371et;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1787m.f1785a.f1466b == null) {
            this.f1787m.f1785a.f1466b = new MediaPlayer();
        } else {
            this.f1787m.f1785a.f1466b.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1787m.f1785a.f1486v);
            this.f1787m.f1785a.f1466b.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1787m.f1785a.f1466b.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1787m.f1785a.f1466b.start();
    }
}
