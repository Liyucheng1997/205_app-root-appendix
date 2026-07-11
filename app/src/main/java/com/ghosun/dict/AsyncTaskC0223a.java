package com.ghosun.dict;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.AsyncTask;
import com.ghosun.dict.activity.MainActivity;
import com.p013a.C0202c;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.ghosun.dict.a */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0223a extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Welcome f645a;

    AsyncTaskC0223a(Welcome welcome) {
        this.f645a = welcome;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        boolean z;
        try {
            if (new File(this.f645a.getFilesDir(), "dataversioninfo").exists()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f645a.openFileInput("dataversioninfo")));
                z = bufferedReader.read() != this.f645a.getResources().openRawResource(R.raw.info).read();
                bufferedReader.close();
            } else {
                z = true;
            }
            if (z) {
                FileOutputStream fileOutputStreamOpenFileOutput = this.f645a.openFileOutput("dataversioninfo", 0);
                InputStream inputStreamOpenRawResource = this.f645a.getResources().openRawResource(R.raw.info);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamOpenRawResource.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput.write(bArr, 0, i);
                }
                inputStreamOpenRawResource.close();
                fileOutputStreamOpenFileOutput.close();
            }
            File file = new File(this.f645a.getFilesDir(), "8F5C2078-E3A7-C47B-4C01-A425C8AD336D");
            if (z || (file.exists() && C0202c.m661a(file) < 100)) {
                file.delete();
            }
            if (!file.exists()) {
                InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/8F5C2078-E3A7-C47B-4C01-A425C8AD336D");
                FileOutputStream fileOutputStreamOpenFileOutput2 = this.f645a.openFileOutput("8F5C2078-E3A7-C47B-4C01-A425C8AD336D", 0);
                byte[] bArr2 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i2 = resourceAsStream.read(bArr2);
                    if (i2 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput2.write(bArr2, 0, i2);
                }
                fileOutputStreamOpenFileOutput2.flush();
                fileOutputStreamOpenFileOutput2.close();
                resourceAsStream.close();
            }
            File file2 = new File(this.f645a.getFilesDir(), "056454D3-1F43-518A-402E-CBCCBE9701B8");
            if (z || (file2.exists() && C0202c.m661a(file2) < 100)) {
                file2.delete();
            }
            if (!file2.exists()) {
                InputStream resourceAsStream2 = MyApplication.class.getResourceAsStream("/assets/056454D3-1F43-518A-402E-CBCCBE9701B8");
                FileOutputStream fileOutputStreamOpenFileOutput3 = this.f645a.openFileOutput("056454D3-1F43-518A-402E-CBCCBE9701B8", 0);
                byte[] bArr3 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i3 = resourceAsStream2.read(bArr3);
                    if (i3 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput3.write(bArr3, 0, i3);
                }
                fileOutputStreamOpenFileOutput3.flush();
                fileOutputStreamOpenFileOutput3.close();
                resourceAsStream2.close();
            }
            File file3 = new File(this.f645a.getFilesDir(), "BF9817EC-94A1-FA78-F9F3-EBF7892E95D1");
            if (z || (file3.exists() && C0202c.m661a(file3) < 100)) {
                file3.delete();
            }
            if (!file3.exists()) {
                InputStream resourceAsStream3 = MyApplication.class.getResourceAsStream("/assets/BF9817EC-94A1-FA78-F9F3-EBF7892E95D1");
                FileOutputStream fileOutputStreamOpenFileOutput4 = this.f645a.openFileOutput("BF9817EC-94A1-FA78-F9F3-EBF7892E95D1", 0);
                byte[] bArr4 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i4 = resourceAsStream3.read(bArr4);
                    if (i4 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput4.write(bArr4, 0, i4);
                }
                fileOutputStreamOpenFileOutput4.flush();
                fileOutputStreamOpenFileOutput4.close();
                resourceAsStream3.close();
            }
            File file4 = new File(this.f645a.getFilesDir(), "3CC2C276-9346-CDBB-8387-AA355D7B1B3A");
            if (z || (file4.exists() && C0202c.m661a(file4) < 100)) {
                file4.delete();
            }
            if (!file4.exists()) {
                InputStream resourceAsStream4 = MyApplication.class.getResourceAsStream("/assets/3CC2C276-9346-CDBB-8387-AA355D7B1B3A");
                FileOutputStream fileOutputStreamOpenFileOutput5 = this.f645a.openFileOutput("3CC2C276-9346-CDBB-8387-AA355D7B1B3A", 0);
                byte[] bArr5 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i5 = resourceAsStream4.read(bArr5);
                    if (i5 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput5.write(bArr5, 0, i5);
                }
                fileOutputStreamOpenFileOutput5.flush();
                fileOutputStreamOpenFileOutput5.close();
                resourceAsStream4.close();
            }
            File file5 = new File(this.f645a.getFilesDir(), "723AC2FA-8F81-E9DA-0DF5-3BE4C683324C");
            if (z || (file5.exists() && C0202c.m661a(file5) < 100)) {
                file5.delete();
            }
            if (!file5.exists()) {
                InputStream resourceAsStream5 = MyApplication.class.getResourceAsStream("/assets/723AC2FA-8F81-E9DA-0DF5-3BE4C683324C");
                FileOutputStream fileOutputStreamOpenFileOutput6 = this.f645a.openFileOutput("723AC2FA-8F81-E9DA-0DF5-3BE4C683324C", 0);
                byte[] bArr6 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i6 = resourceAsStream5.read(bArr6);
                    if (i6 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput6.write(bArr6, 0, i6);
                }
                fileOutputStreamOpenFileOutput6.flush();
                fileOutputStreamOpenFileOutput6.close();
                resourceAsStream5.close();
            }
            File file6 = new File(this.f645a.getFilesDir(), "7650CEC5-3175-0BD0-24F1-00EDD24FA7B6");
            if (z || (file6.exists() && C0202c.m661a(file6) < 100)) {
                file6.delete();
            }
            if (!file6.exists()) {
                InputStream resourceAsStream6 = MyApplication.class.getResourceAsStream("/assets/7650CEC5-3175-0BD0-24F1-00EDD24FA7B6");
                FileOutputStream fileOutputStreamOpenFileOutput7 = this.f645a.openFileOutput("7650CEC5-3175-0BD0-24F1-00EDD24FA7B6", 0);
                byte[] bArr7 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i7 = resourceAsStream6.read(bArr7);
                    if (i7 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput7.write(bArr7, 0, i7);
                }
                fileOutputStreamOpenFileOutput7.flush();
                fileOutputStreamOpenFileOutput7.close();
                resourceAsStream6.close();
            }
            File file7 = new File(this.f645a.getFilesDir(), "dictb");
            if (z || (file7.exists() && C0202c.m661a(file7) < 100)) {
                file7.delete();
            }
            if (!file7.exists()) {
                InputStream resourceAsStream7 = MyApplication.class.getResourceAsStream("/assets/b");
                FileOutputStream fileOutputStreamOpenFileOutput8 = this.f645a.openFileOutput("dictb", 0);
                byte[] bArr8 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i8 = resourceAsStream7.read(bArr8);
                    if (i8 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput8.write(bArr8, 0, i8);
                }
                fileOutputStreamOpenFileOutput8.flush();
                fileOutputStreamOpenFileOutput8.close();
                resourceAsStream7.close();
            }
            File file8 = new File(this.f645a.getFilesDir(), "E625532C-82E7-A7CE-FDE6-BE41372DCDC7");
            if (z || (file8.exists() && C0202c.m661a(file8) < 100)) {
                file8.delete();
            }
            if (!file8.exists()) {
                InputStream resourceAsStream8 = MyApplication.class.getResourceAsStream("/assets/E625532C-82E7-A7CE-FDE6-BE41372DCDC7");
                FileOutputStream fileOutputStreamOpenFileOutput9 = this.f645a.openFileOutput("E625532C-82E7-A7CE-FDE6-BE41372DCDC7", 0);
                byte[] bArr9 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i9 = resourceAsStream8.read(bArr9);
                    if (i9 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput9.write(bArr9, 0, i9);
                }
                fileOutputStreamOpenFileOutput9.flush();
                fileOutputStreamOpenFileOutput9.close();
                resourceAsStream8.close();
            }
            File file9 = new File(this.f645a.getFilesDir(), "6EAAA88D-96E6-E0B2-78ED-FEC134270C32");
            if (z || (file9.exists() && C0202c.m661a(file9) < 100)) {
                file9.delete();
            }
            if (!file9.exists()) {
                InputStream resourceAsStream9 = MyApplication.class.getResourceAsStream("/assets/6EAAA88D-96E6-E0B2-78ED-FEC134270C32");
                FileOutputStream fileOutputStreamOpenFileOutput10 = this.f645a.openFileOutput("6EAAA88D-96E6-E0B2-78ED-FEC134270C32", 0);
                byte[] bArr10 = new byte[Util.BYTE_OF_KB];
                while (true) {
                    int i10 = resourceAsStream9.read(bArr10);
                    if (i10 == -1) {
                        break;
                    }
                    fileOutputStreamOpenFileOutput10.write(bArr10, 0, i10);
                }
                fileOutputStreamOpenFileOutput10.flush();
                fileOutputStreamOpenFileOutput10.close();
                resourceAsStream9.close();
            }
            this.f645a.f643b.m760d();
            this.f645a.f643b.m761e();
            this.f645a.f643b.m772p();
            return 0;
        } catch (Throwable e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        super.onPostExecute(obj);
        if (((Integer) obj).intValue() != -1) {
            this.f645a.startActivity(new Intent(this.f645a, (Class<?>) MainActivity.class));
            this.f645a.finish();
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f645a.f644c);
        builder.setCancelable(true);
        builder.setTitle("提示");
        builder.setMessage("没有存储权限，请检查手机设置！。");
        builder.setPositiveButton("详细", new DialogInterfaceOnClickListenerC0446b(this));
        builder.setNegativeButton("退出", new DialogInterfaceOnClickListenerC0473c(this));
        builder.show();
    }
}
