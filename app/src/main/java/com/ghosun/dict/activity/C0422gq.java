package com.ghosun.dict.activity;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.ghosun.dict.p031f.C0558ao;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gq */
/* JADX INFO: loaded from: classes.dex */
class C0422gq implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNotePersonActivity f1841a;

    C0422gq(WordNotePersonActivity wordNotePersonActivity) {
        this.f1841a = wordNotePersonActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0558ao c0558ao = (C0558ao) this.f1841a.f1552t.getItem(i);
        if (c0558ao.nb_type == 3) {
            Intent intent = new Intent(this.f1841a.f1543k, (Class<?>) Browser.class);
            intent.putExtra("url", c0558ao.nb_url);
            intent.putExtra("title", ConstantsUI.PREF_FILE_PATH);
            intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
            this.f1841a.startActivity(intent);
        }
    }
}
