package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ay */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0268ay extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainWordDictActivity f1618m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0268ay(MainWordDictActivity mainWordDictActivity, Context context, boolean z) {
        super(context, z);
        this.f1618m = mainWordDictActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (this.f1618m.f838d == null) {
            this.f1618m.f838d = new MediaPlayer();
        } else {
            this.f1618m.f838d.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1618m.f850p);
            this.f1618m.f838d.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1618m.f838d.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1618m.f838d.start();
    }
}
