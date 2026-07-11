package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.en */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0365en extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardWebActivity f1771m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0365en(WordCardWebActivity wordCardWebActivity, Context context, boolean z) {
        super(context, z);
        this.f1771m = wordCardWebActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1771m.f1415g == null) {
            this.f1771m.f1415g = new MediaPlayer();
        } else {
            this.f1771m.f1415g.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1771m.f1432x);
            this.f1771m.f1415g.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1771m.f1415g.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1771m.f1415g.start();
    }
}
