package com.ghosun.dict.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.al */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0255al implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordBookActivity f1603a;

    DialogInterfaceOnClickListenerC0255al(MainWordBookActivity mainWordBookActivity) {
        this.f1603a = mainWordBookActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (i) {
            case 0:
                this.f1603a.startActivity(new Intent(this.f1603a.f801d, (Class<?>) WordBookOperationActivity.class));
                break;
            case 1:
                AlertDialog.Builder builder = new AlertDialog.Builder(this.f1603a.f801d);
                builder.setCancelable(true);
                builder.setTitle("确认备份？");
                builder.setNegativeButton("确认", new DialogInterfaceOnClickListenerC0256am(this));
                builder.setPositiveButton("取消", (DialogInterface.OnClickListener) null);
                builder.show();
                break;
            case 2:
                AlertDialog.Builder builder2 = new AlertDialog.Builder(this.f1603a.f801d);
                builder2.setCancelable(true);
                builder2.setTitle("确认恢复？");
                builder2.setNegativeButton("确认", new DialogInterfaceOnClickListenerC0257an(this));
                builder2.setPositiveButton("取消", (DialogInterface.OnClickListener) null);
                builder2.show();
                break;
            case 3:
                this.f1603a.openOptionsMenu();
                break;
        }
        dialogInterface.dismiss();
    }
}
