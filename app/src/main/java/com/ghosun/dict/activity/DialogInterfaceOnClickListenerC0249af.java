package com.ghosun.dict.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Environment;
import com.ghosun.dict.MyApplication;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.ghosun.dict.activity.af */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0249af implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainSettingActivity f1596a;

    DialogInterfaceOnClickListenerC0249af(MainSettingActivity mainSettingActivity) {
        this.f1596a = mainSettingActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        try {
            FileInputStream fileInputStream = new FileInputStream(String.valueOf(String.valueOf(Environment.getExternalStorageDirectory().getAbsolutePath()) + "/ghosundict/") + "dict");
            FileOutputStream fileOutputStream = new FileOutputStream(MyApplication.f555k);
            byte[] bArr = new byte[8192];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    fileInputStream.close();
                    fileOutputStream.close();
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.f1596a.f786c);
                    builder.setCancelable(true);
                    builder.setTitle("提示");
                    builder.setMessage("已完成数据迁移，点击确定后重新启动APP。");
                    builder.setPositiveButton("确定", new DialogInterfaceOnClickListenerC0250ag(this));
                    builder.show();
                    return;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
