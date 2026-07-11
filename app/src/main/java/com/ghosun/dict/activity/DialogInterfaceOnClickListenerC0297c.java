package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0572l;

/* JADX INFO: renamed from: com.ghosun.dict.activity.c */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0297c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DownVoiceActivity f1663a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0572l f1664b;

    DialogInterfaceOnClickListenerC0297c(DownVoiceActivity downVoiceActivity, C0572l c0572l) {
        this.f1663a = downVoiceActivity;
        this.f1664b = c0572l;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (!C0217a.m728a(this.f1663a.f689b)) {
            this.f1664b.state = 0;
            MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1664b.num, this.f1664b.state).commit();
            this.f1663a.f696i.notifyDataSetChanged();
            Toast.makeText(this.f1663a.getBaseContext(), "无网络连接", 0).show();
            return;
        }
        this.f1664b.state = 1;
        MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1664b.num, this.f1664b.state).commit();
        this.f1663a.f696i.notifyDataSetChanged();
        AsyncTaskC0324d asyncTaskC0324d = new AsyncTaskC0324d(this, this.f1663a.f689b, false, this.f1664b);
        asyncTaskC0324d.f560d = false;
        asyncTaskC0324d.f561e = false;
        asyncTaskC0324d.f562f = true;
        asyncTaskC0324d.f567k = this.f1664b.path;
        asyncTaskC0324d.f565i = this.f1664b.url;
        asyncTaskC0324d.m712a(true);
    }
}
