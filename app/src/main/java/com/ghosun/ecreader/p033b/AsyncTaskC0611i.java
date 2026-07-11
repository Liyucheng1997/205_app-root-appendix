package com.ghosun.ecreader.p033b;

import android.os.AsyncTask;
import com.ghosun.dict.p023a.C0227d;
import com.ghosun.dict.p031f.C0568h;
import com.ghosun.dict.p031f.C0569i;
import com.ghosun.dict.p031f.C0570j;
import com.p013a.C0201b;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.i */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0611i extends AsyncTask<Integer, Object, String[]> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogC0607e f2446a;

    AsyncTaskC0611i(DialogC0607e dialogC0607e) {
        this.f2446a = dialogC0607e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:36:0x012e  */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String[] strArr){
        Exception e = null;
        Throwable th = null;
        C0227d c0227d;
        super.onPostExecute(strArr);
        C0227d c0227d2 = null;
        try {
            if (strArr != null) {
                this.f2446a.f2434q = strArr[0];
                this.f2446a.f2426i.setText(this.f2446a.f2434q);
                this.f2446a.f2427j.setText(String.valueOf(strArr[1]) + this.f2446a.f2427j.getText().toString());
                this.f2446a.f2441x = Integer.parseInt(strArr[2]);
            } else {
                this.f2446a.f2426i.setText(this.f2446a.f2434q);
            }
            c0227d = new C0227d(this.f2446a.f2420c);
            try {
                C0568h c0568h = (C0568h) this.f2446a.f2421d.f2271q.f2242f.get(this.f2446a.f2421d.f2265k.readedChapter);
                int i = this.f2446a.f2433p;
                int length = this.f2446a.f2435r.getBytes("utf-8").length + this.f2446a.f2433p;
                for (int i2 = 0; i2 < c0568h.f2243a; i2++) {
                    C0569i c0569i = (C0569i) c0568h.f2245c.get(i2);
                    int i3 = c0569i.f2247a;
                    int i4 = c0569i.f2247a + c0569i.f2248b;
                    if (i3 <= i && i4 >= length) {
                        C0570j c0570jM797b = c0227d.m797b(c0569i.f2249c);
                        if (c0570jM797b != null) {
                            this.f2446a.f2427j.append(SpecilApiUtil.LINE_SEP + c0570jM797b.character_chname + SpecilApiUtil.LINE_SEP + c0570jM797b.character_meaning);
                        }
                        if (c0570jM797b != null && c0570jM797b.updatedate >= new C0201b().m656a(-1).m660b()) {
                            break;
                        }
                        this.f2446a.m1497b(c0569i.f2249c);
                        break;
                    }
                }
                if (c0227d != null) {
                    c0227d.close();
                }
            } catch (Exception eL) {
                e = e;
                c0227d2 = c0227d;
                try {
                    e.printStackTrace();
                    if (c0227d2 != null) {
                        c0227d2.close();
                    }
                } catch (Throwable thL) {
                    th = th;
                    c0227d = c0227d2;
                    if (c0227d != null) {
                        c0227d.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (c0227d != null) {
                    c0227d.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            c0227d = null;
        }
        this.f2446a.f2429l.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String[] doInBackground(Integer... numArr) {
        return this.f2446a.f2420c.f2327a.m760d().m1303a(this.f2446a.f2434q);
    }
}
