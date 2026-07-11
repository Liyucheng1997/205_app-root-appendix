package com.android.p017d.p018a;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.android.d.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0213a {
    /* JADX INFO: renamed from: a */
    public static byte[] m716a(Bitmap bitmap, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        if (z) {
            bitmap.recycle();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArray;
    }
}
