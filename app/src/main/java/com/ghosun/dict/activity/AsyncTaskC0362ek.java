package com.ghosun.dict.activity;

import android.content.Context;
import android.media.MediaPlayer;
import com.android.p016c.AbstractAsyncTaskC0210a;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ek */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0362ek extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardSpellWordActivity f1767m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0362ek(WordCardSpellWordActivity wordCardSpellWordActivity, Context context, boolean z) {
        super(context, z);
        this.f1767m = wordCardSpellWordActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            return;
        }
        if (this.f1767m.f1388f == null) {
            this.f1767m.f1388f = new MediaPlayer();
        } else {
            this.f1767m.f1388f.reset();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f1767m.f1382F);
            this.f1767m.f1388f.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
            this.f1767m.f1388f.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1767m.f1388f.start();
    }
}
