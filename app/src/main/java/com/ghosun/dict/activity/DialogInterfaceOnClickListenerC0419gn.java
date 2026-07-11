package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import com.ghosun.dict.MyApplication;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gn */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0419gn implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNoteAddActivity f1836a;

    DialogInterfaceOnClickListenerC0419gn(WordNoteAddActivity wordNoteAddActivity) {
        this.f1836a = wordNoteAddActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (i) {
            case 0:
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("output", Uri.fromFile(new File(String.valueOf(MyApplication.f549e) + "/photo.jpg")));
                this.f1836a.startActivityForResult(intent, 2);
                break;
            case 1:
                Intent intent2 = new Intent("android.intent.action.PICK", (Uri) null);
                intent2.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
                this.f1836a.startActivityForResult(intent2, 1);
                break;
        }
        dialogInterface.dismiss();
    }
}
