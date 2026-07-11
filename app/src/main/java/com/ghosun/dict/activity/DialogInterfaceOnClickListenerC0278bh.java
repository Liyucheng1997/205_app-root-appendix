package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.p031f.C0583w;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bh */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0278bh implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ NetLibActivity f1637a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0583w f1638b;

    DialogInterfaceOnClickListenerC0278bh(NetLibActivity netLibActivity, C0583w c0583w) {
        this.f1637a = netLibActivity;
        this.f1638b = c0583w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (!C0217a.m728a(this.f1637a.f893c)) {
            this.f1638b.state = 0;
            this.f1637a.f892b.m811a(this.f1638b.nd_id, this.f1638b.state);
            this.f1637a.f900j.notifyDataSetChanged();
            Toast.makeText(this.f1637a.getBaseContext(), "无网络连接", 0).show();
            return;
        }
        this.f1638b.state = 1;
        this.f1637a.f892b.m811a(this.f1638b.nd_id, this.f1638b.state);
        this.f1637a.f900j.notifyDataSetChanged();
        AsyncTaskC0279bi asyncTaskC0279bi = new AsyncTaskC0279bi(this, this.f1637a.f893c, false, this.f1638b);
        asyncTaskC0279bi.f560d = false;
        asyncTaskC0279bi.f561e = false;
        asyncTaskC0279bi.f562f = true;
        asyncTaskC0279bi.f567k = this.f1638b.filePath;
        asyncTaskC0279bi.f565i = this.f1638b.nd_addr;
        asyncTaskC0279bi.m712a(true);
    }
}
