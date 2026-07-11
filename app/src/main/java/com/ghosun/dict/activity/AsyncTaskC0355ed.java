package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ed */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0355ed extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardSelectActivity f1756m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0355ed(WordCardSelectActivity wordCardSelectActivity, Context context, boolean z) {
        super(context, z);
        this.f1756m = wordCardSelectActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1756m.f1322f == null) {
            this.f1756m.f1322f = new MediaPlayer();
        } else {
            this.f1756m.f1322f.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1756m.f1316C);
            this.f1756m.f1322f.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1756m.f1322f.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1756m.f1322f.start();
    }
}
