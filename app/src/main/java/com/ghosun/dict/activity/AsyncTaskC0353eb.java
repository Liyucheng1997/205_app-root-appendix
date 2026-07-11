package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.eb */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0353eb extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardRememberActivity f1754m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0353eb(WordCardRememberActivity wordCardRememberActivity, Context context, boolean z) {
        super(context, z);
        this.f1754m = wordCardRememberActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1754m.f1296i == null) {
            this.f1754m.f1296i = new MediaPlayer();
        } else {
            this.f1754m.f1296i.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1754m.f1287U);
            this.f1754m.f1296i.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1754m.f1296i.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1754m.f1296i.start();
    }
}
