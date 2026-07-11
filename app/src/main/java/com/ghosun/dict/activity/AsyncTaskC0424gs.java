package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p019e.AbstractAsyncTaskC0218b;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gs */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0424gs extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordNotePersonActivity f1843n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0424gs(WordNotePersonActivity wordNotePersonActivity, Context context, String str, int i, int i2, int i3) {
        super(context, str, i, i2, i3);
        this.f1843n = wordNotePersonActivity;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        if (this.f594c == null) {
            this.f1843n.f1549q.setImageResource(R.drawable.default_photo);
        } else {
            this.f1843n.f1549q.setImageBitmap(this.f594c);
        }
    }
}
