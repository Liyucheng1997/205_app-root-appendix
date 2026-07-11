package com.ghosun.dict.activity;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.android.p019e.AbstractAsyncTaskC0218b;
import p000a.p001a.p005d.p006a.C0005a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.go */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0420go extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordNoteAddActivity f1837m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ Bitmap f1838n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0420go(WordNoteAddActivity wordNoteAddActivity, Context context, boolean z, Bitmap bitmap) {
        super(context, z);
        this.f1837m = wordNoteAddActivity;
        this.f1838n = bitmap;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0005a c0005a = new C0005a();
        c0005a.m1a((String) this.f568l);
        if (c0005a.f2d != 1) {
            Toast.makeText(this.f1837m.f1519b, c0005a.f3e, 0).show();
            return;
        }
        this.f1837m.f1530m = String.valueOf(c0005a.f4a) + c0005a.f5b;
        this.f1837m.f1525h.setBackgroundResource(this.f1837m.f1518a.m759c().m1380a());
        this.f1837m.f1525h.setImageBitmap(AbstractAsyncTaskC0218b.m733a(this.f1838n, 0, this.f1837m.f1526i));
    }
}
