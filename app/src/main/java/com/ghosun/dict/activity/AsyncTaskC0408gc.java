package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gc */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0408gc extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordMeaning f1825m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0408gc(WordMeaning wordMeaning, Context context, boolean z) {
        super(context, z);
        this.f1825m = wordMeaning;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1825m.f1466b == null) {
            this.f1825m.f1466b = new MediaPlayer();
        } else {
            this.f1825m.f1466b.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1825m.f1486v);
            this.f1825m.f1466b.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1825m.f1466b.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1825m.f1466b.start();
    }
}
