package com.ghosun.dict.activity.p024a;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.a.b */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0241b extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DialogC0240a f1587m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0241b(DialogC0240a dialogC0240a, Context context, boolean z) {
        super(context, z);
        this.f1587m = dialogC0240a;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1587m.f1573f == null) {
            this.f1587m.f1573f = new MediaPlayer();
        } else {
            this.f1587m.f1573f.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1587m.f1572e);
            this.f1587m.f1573f.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1587m.f1573f.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1587m.f1573f.start();
    }
}
