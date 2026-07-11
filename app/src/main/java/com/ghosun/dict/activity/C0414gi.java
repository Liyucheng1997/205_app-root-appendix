package com.ghosun.dict.activity;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.ghosun.dict.p031f.C0558ao;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gi */
/* JADX INFO: loaded from: classes.dex */
class C0414gi implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNoteActivity f1831a;

    C0414gi(WordNoteActivity wordNoteActivity) {
        this.f1831a = wordNoteActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0558ao c0558ao = (C0558ao) this.f1831a.f1516y.getItem(i);
        if (c0558ao.nb_type == 3) {
            Intent intent = new Intent(this.f1831a.f1505n, (Class<?>) Browser.class);
            intent.putExtra("url", c0558ao.nb_url);
            intent.putExtra("title", ConstantsUI.PREF_FILE_PATH);
            intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
            this.f1831a.startActivity(intent);
        }
    }
}
