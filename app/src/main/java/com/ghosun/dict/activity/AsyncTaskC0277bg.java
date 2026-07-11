package com.ghosun.dict.activity;

import android.os.AsyncTask;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0582v;
import com.p013a.C0205f;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bg */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0277bg extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ NetBookLibDownActivity f1635a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0582v f1636b;

    AsyncTaskC0277bg(NetBookLibDownActivity netBookLibDownActivity, C0582v c0582v) {
        this.f1635a = netBookLibDownActivity;
        this.f1636b = c0582v;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        return Boolean.valueOf(C0205f.m670a(String.valueOf(MyApplication.f552h) + FilePathGenerator.ANDROID_DIR_SEP + this.f1636b.b_code + ".zip", MyApplication.f552h));
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        super.onPostExecute(obj);
        if (!((Boolean) obj).booleanValue()) {
            new File(String.valueOf(MyApplication.f552h) + FilePathGenerator.ANDROID_DIR_SEP + this.f1636b.b_code + ".zip").delete();
            Toast.makeText(this.f1635a.f879b, "解压失败", 0).show();
            return;
        }
        C0224a c0224a = new C0224a(this.f1635a.f879b);
        C0564d c0564d = new C0564d();
        c0564d.netBookId = this.f1636b.b_code;
        c0564d.setPath(String.valueOf(MyApplication.f552h) + FilePathGenerator.ANDROID_DIR_SEP + this.f1636b.b_code);
        c0564d.imgPath = this.f1636b.b_image;
        c0564d.readtime = System.currentTimeMillis();
        c0564d.isTranslate = this.f1636b.has_translate;
        c0564d.version = this.f1636b.b_version;
        c0564d.name = this.f1636b.b_chname;
        c0564d.author = this.f1636b.auth_chname;
        c0224a.m784a(c0564d);
        Toast.makeText(this.f1635a.f879b, "解压成功", 0).show();
    }
}
