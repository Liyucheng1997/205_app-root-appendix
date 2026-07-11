package com.android.p016c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.view.View;
import com.android.p019e.C0217a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpResponse;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: renamed from: com.android.c.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAsyncTaskC0210a extends AsyncTask<Object, Object, Integer> {

    /* JADX INFO: renamed from: a */
    boolean f557a;

    /* JADX INFO: renamed from: b */
    public View f558b;

    /* JADX INFO: renamed from: c */
    public boolean f559c = true;

    /* JADX INFO: renamed from: d */
    public boolean f560d = true;

    /* JADX INFO: renamed from: e */
    public boolean f561e = true;

    /* JADX INFO: renamed from: f */
    public boolean f562f = false;

    /* JADX INFO: renamed from: g */
    public String f563g = null;

    /* JADX INFO: renamed from: h */
    public boolean f564h = false;

    /* JADX INFO: renamed from: i */
    public String f565i;

    /* JADX INFO: renamed from: j */
    public List f566j;

    /* JADX INFO: renamed from: k */
    public String f567k;

    /* JADX INFO: renamed from: l */
    public Object f568l;

    /* JADX INFO: renamed from: m */
    private Context f569m;

    /* JADX INFO: renamed from: n */
    private DialogC0211b f570n;

    public AbstractAsyncTaskC0210a(Context context, boolean z) {
        this.f570n = null;
        this.f557a = false;
        this.f569m = context;
        this.f557a = C0217a.m728a(context);
        if (z) {
            this.f570n = new DialogC0211b(this, context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final Object m702a(String str, List list, boolean z, boolean z2, boolean z3, String str2) throws Throwable {
        Exception e = null;
        Throwable th = null;
        InputStream inputStream = null;
        InputStream inputStream2 = null;
        InputStream inputStream3 = null;
        try {
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
            defaultHttpClient.getParams().setIntParameter("http.connection.timeout", 20000);
            defaultHttpClient.getParams().setIntParameter("http.socket.timeout", 20000);
            HttpResponse httpResponseExecute = defaultHttpClient.execute(z ? m704a(str, list) : m703a(str));
            if (httpResponseExecute.getStatusLine().getStatusCode() != 200) {
                if (0 != 0) {
                    try {
                        inputStream3.close();
                    } catch (IOException eZ) {
                        e.printStackTrace();
                    }
                }
                return null;
            }
            InputStream content = httpResponseExecute.getEntity().getContent();
            try {
                byte[] bArrM705a = m705a(content);
                if (z3) {
                    bArrM705a = m706a(str2, bArrM705a);
                }
                Object str3 = z2 ? new String(bArrM705a, "utf-8") : bArrM705a;
                if (content == null) {
                    return str3;
                }
                try {
                    content.close();
                    return str3;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return str3;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = content;
            } catch (Throwable thL) {
                th = th;
                inputStream2 = content;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            e.printStackTrace();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static final HttpUriRequest m703a(String str) {
        return new HttpGet(str);
    }

    /* JADX INFO: renamed from: a */
    private static final HttpUriRequest m704a(String str, List list) throws java.io.UnsupportedEncodingException {
        HttpPost httpPost = new HttpPost(str);
        if (list != null) {
            httpPost.setEntity(new UrlEncodedFormEntity(list, "UTF-8"));
        }
        return httpPost;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: a */
    public static final byte[] m705a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            while (true) {
                int i = inputStream.read();
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(i);
            }
            byteArrayOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } finally {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final byte[] m706a(String str, byte[] bArr) throws Throwable {
        Exception e = null;
        FileOutputStream fileOutputStream = null;
        Throwable th;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(str));
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.flush();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception eL) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                        }
                    }
                    bArr = null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e4) {
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    private void m707b() {
        if (this.f558b != null) {
            this.f558b.setClickable(true);
        }
        if (this.f570n != null) {
            this.f570n.dismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractAsyncTaskC0210a m708a(String str, String str2) {
        if (this.f566j == null) {
            this.f566j = new ArrayList();
        }
        this.f566j.add(new BasicNameValuePair(str, str2));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer doInBackground(Object... objArr) {
        if (!this.f557a) {
            return -2;
        }
        try {
            this.f568l = m702a(this.f565i, this.f566j, this.f560d, this.f561e, this.f562f, this.f567k);
        } catch (Throwable t) {
            return -1;
        }
        return this.f568l != null ? 1 : -1;
    }

    /* JADX INFO: renamed from: a */
    public void m710a() {
        m712a(this.f564h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Integer num) {
        super.onPostExecute(num);
        m707b();
        mo713b(num);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void m712a(boolean z) {
        this.f564h = z;
        executeOnExecutor(this.f564h ? AsyncTask.THREAD_POOL_EXECUTOR : AsyncTask.SERIAL_EXECUTOR, 0);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo713b(Integer num);

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        m707b();
        mo713b(-3);
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        if (this.f558b != null) {
            this.f558b.setClickable(false);
        }
        if (this.f570n == null) {
            return;
        }
        this.f570n.m715a(this.f559c);
        this.f570n.show();
    }
}
