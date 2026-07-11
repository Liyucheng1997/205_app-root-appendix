package com.android.p017d.p018a;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.ghosun.dict.R;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.openapi.IWXAPI;
import com.tencent.p037mm.sdk.openapi.SendMessageToWX;
import com.tencent.p037mm.sdk.openapi.WXAPIFactory;
import com.tencent.p037mm.sdk.openapi.WXMediaMessage;
import com.tencent.p037mm.sdk.openapi.WXWebpageObject;

/* JADX INFO: renamed from: com.android.d.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C0214b {

    /* JADX INFO: renamed from: d */
    private static C0214b f574d = null;

    /* JADX INFO: renamed from: a */
    public IWXAPI f575a;

    /* JADX INFO: renamed from: b */
    private Context f576b;

    /* JADX INFO: renamed from: c */
    private boolean f577c;

    public C0214b(Context context) {
        this.f577c = false;
        this.f576b = context;
        this.f575a = WXAPIFactory.createWXAPI(context, "wxcc64bdbbf5acd3c7", true);
        this.f575a.registerApp("wxcc64bdbbf5acd3c7");
        this.f577c = m723a();
    }

    /* JADX INFO: renamed from: a */
    public static C0214b m717a(Context context) {
        if (f574d == null) {
            f574d = new C0214b(context);
        }
        return f574d;
    }

    /* JADX INFO: renamed from: a */
    private String m718a(String str) {
        return new StringBuffer().append(str).append("Transaction").append(System.currentTimeMillis()).toString();
    }

    /* JADX INFO: renamed from: a */
    public int m719a(boolean z) {
        return z && this.f577c ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public WXMediaMessage m720a(WXMediaMessage.IMediaObject iMediaObject, String str, byte[] bArr, String str2) {
        if (str2 == null) {
            str2 = String.valueOf(iMediaObject.getClass().getName()) + " description";
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(iMediaObject);
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.thumbData = bArr;
        return wXMediaMessage;
    }

    /* JADX INFO: renamed from: a */
    public void m721a(Context context, String str, String str2, Bitmap bitmap, String str3, String str4) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCancelable(true);
        builder.setTitle("微信分享");
        builder.setSingleChoiceItems(new String[]{"分享到朋友", "分享到朋友圈"}, 0, new DialogInterfaceOnClickListenerC0216d(this, str, str2, bitmap, str3, str4));
        builder.show();
    }

    /* JADX INFO: renamed from: a */
    public void m722a(Context context, String str, String[] strArr, Bitmap bitmap, String[] strArr2, String str2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCancelable(true);
        builder.setTitle("微信分享");
        builder.setSingleChoiceItems(new String[]{"分享到朋友", "分享到朋友圈"}, 0, new DialogInterfaceOnClickListenerC0215c(this, str, strArr, bitmap, strArr2, str2));
        builder.show();
    }

    /* JADX INFO: renamed from: a */
    public boolean m723a() {
        return this.f575a.getWXAppSupportAPI() >= 553779201;
    }

    /* JADX INFO: renamed from: a */
    public boolean m724a(WXMediaMessage wXMediaMessage, boolean z, String str) {
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.scene = m719a(z);
        if (C0204e.m666a(str)) {
            str = m718a(wXMediaMessage.mediaObject.getClass().getName());
        }
        req.transaction = str;
        req.message = wXMediaMessage;
        return this.f575a.sendReq(req);
    }

    /* JADX INFO: renamed from: a */
    public boolean m725a(String str, String str2, Bitmap bitmap, String str3, boolean z, String str4) {
        if (str3 == null) {
            str3 = str2;
        }
        if (bitmap == null) {
            bitmap = BitmapFactory.decodeResource(this.f576b.getResources(), R.drawable.icon);
        }
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = str;
        return m724a(m720a(wXWebpageObject, str2, C0213a.m716a(bitmap, true), str3), z, str4);
    }
}
