package com.ghosun.dict.activity;

import android.os.AsyncTask;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0572l;
import com.p013a.C0205f;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.e */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0351e extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DownVoiceActivity f1750a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0572l f1751b;

    AsyncTaskC0351e(DownVoiceActivity downVoiceActivity, C0572l c0572l) {
        this.f1750a = downVoiceActivity;
        this.f1751b = c0572l;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        return Boolean.valueOf(C0205f.m670a(this.f1751b.path, MyApplication.f551g));
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        super.onPostExecute(obj);
        if (((Boolean) obj).booleanValue()) {
            this.f1751b.state = 4;
            MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1751b.num, this.f1751b.state).commit();
            Toast.makeText(this.f1750a.f689b, "解压成功", 0).show();
        } else {
            new File(this.f1751b.path).delete();
            this.f1751b.state = 0;
            MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1751b.num, this.f1751b.state).commit();
            Toast.makeText(this.f1750a.f689b, "解压失败", 0).show();
        }
        this.f1750a.f696i.notifyDataSetChanged();
    }
}
