package com.android.p019e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.AsyncTask;
import com.ghosun.dict.MyApplication;
import com.p013a.C0203d;
import com.p013a.C0204e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.android.e.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAsyncTaskC0218b extends AsyncTask<Object, Object, Integer> {

    /* JADX INFO: renamed from: b */
    public Context f593b;

    /* JADX INFO: renamed from: c */
    public Bitmap f594c;

    /* JADX INFO: renamed from: d */
    public String f595d;

    /* JADX INFO: renamed from: e */
    public boolean f596e;

    /* JADX INFO: renamed from: f */
    public boolean f597f;

    /* JADX INFO: renamed from: g */
    public boolean f598g;

    /* JADX INFO: renamed from: h */
    public boolean f599h;

    /* JADX INFO: renamed from: i */
    public String f600i;

    /* JADX INFO: renamed from: j */
    public String f601j;

    /* JADX INFO: renamed from: k */
    public int f602k;

    /* JADX INFO: renamed from: l */
    public int f603l;

    /* JADX INFO: renamed from: m */
    public int f604m;

    /* JADX INFO: renamed from: n */
    private static Map f591n = new HashMap();

    /* JADX INFO: renamed from: o */
    private static Map f592o = new HashMap();

    /* JADX INFO: renamed from: a */
    public static Map f590a = new HashMap();

    static {
        f591n.put("PUBLIC", f590a);
    }

    public AbstractAsyncTaskC0218b(Context context, String str, int i, int i2, int i3) {
        this(context, str, i, i2, i3, "PUBLIC");
    }

    public AbstractAsyncTaskC0218b(Context context, String str, int i, int i2, int i3, String str2) {
        this.f594c = null;
        this.f595d = null;
        this.f596e = true;
        this.f597f = true;
        this.f598g = true;
        this.f599h = false;
        this.f601j = MyApplication.f549e;
        this.f604m = 0;
        this.f593b = context;
        this.f600i = str;
        this.f602k = i;
        this.f603l = i2;
        this.f604m = i3;
        this.f595d = str2;
        m735a(str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m731a(BitmapFactory.Options options, int i, int i2) {
        int iM737b = m737b(options, i, i2);
        if (iM737b > 8) {
            return ((iM737b + 7) / 8) * 8;
        }
        int i3 = 1;
        while (i3 < iM737b) {
            i3 <<= 1;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m732a(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float width = bitmap.getWidth() / 2;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, width, width, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m733a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        if (i < 0 || i2 < 0) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i2) {
            return bitmap;
        }
        if (i == 0 && i2 == 0) {
            return bitmap;
        }
        if (i2 == 0) {
            i2 = (int) (((i * 1.0f) / width) * height);
        } else if (i == 0) {
            i = (int) (((i2 * 1.0f) / height) * width);
        }
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m734a(String str, int i, int i2) {
        int i3;
        int i4;
        try {
            URL url = new URL(str);
            InputStream inputStream = (InputStream) url.getContent();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStream, null, options);
            if (i2 == 0 && i == 0) {
                int i5 = options.outWidth;
                i3 = options.outHeight;
                i4 = i5;
            } else if (i2 == 0) {
                i3 = (int) (((i * 1.0f) / options.outWidth) * options.outHeight);
                i4 = i;
            } else if (i == 0) {
                i3 = i2;
                i4 = (int) (((i2 * 1.0f) / options.outHeight) * options.outWidth);
            } else {
                i3 = i2;
                i4 = i;
            }
            options.inSampleSize = m731a(options, i4 > i3 ? i4 : i3, i4 * i3);
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inPurgeable = true;
            options.inInputShareable = true;
            options.inJustDecodeBounds = false;
            inputStream.close();
            InputStream inputStream2 = (InputStream) url.getContent();
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream2, null, options);
            inputStream2.close();
            if (bitmapDecodeStream == null) {
                return null;
            }
            return bitmapDecodeStream;
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m735a(String str) {
        if (!C0204e.m666a(str) && !C0204e.m665a(str, "PUBLIC")) {
            if (f591n.get(str) != null) {
                f592o.put(str, Integer.valueOf(((Integer) f592o.get(str)).intValue() + 1));
            } else {
                f591n.put(str, new HashMap());
                f592o.put(str, 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m736a(String str, Bitmap bitmap, Bitmap.CompressFormat compressFormat) throws Throwable {
        Exception e = null;
        Throwable th = null;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            File file = new File(str);
            file.getParentFile().mkdirs();
            file.createNewFile();
            fileOutputStream = new FileOutputStream(file);
            if (compressFormat == null) {
                try {
                    try {
                        compressFormat = Bitmap.CompressFormat.PNG;
                    } catch (Exception eL) {
                        e = e;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                                return;
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable thL) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            bitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m737b(BitmapFactory.Options options, int i, int i2) {
        double d = options.outWidth;
        double d2 = options.outHeight;
        int iCeil = i2 == -1 ? 1 : (int) Math.ceil(Math.sqrt((d * d2) / ((double) i2)));
        int iMin = i == -1 ? 128 : (int) Math.min(Math.floor(d / ((double) i)), Math.floor(d2 / ((double) i)));
        if (iMin < iCeil) {
            return iCeil;
        }
        if (i2 == -1 && i == -1) {
            return 1;
        }
        return i != -1 ? iMin : iCeil;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m738a(String str, String str2) {
        Map map;
        if (C0204e.m666a(str2) || (map = (Map) f591n.get(str2)) == null) {
            map = f590a;
        }
        SoftReference softReference = (SoftReference) map.get(str);
        if (softReference == null) {
            return null;
        }
        return (Bitmap) softReference.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer doInBackground(Object... objArr){
        try {
            if (C0204e.m666a(this.f600i)) {
                return 0;
            }
            if (this.f602k < 0 || this.f603l < 0) {
                return 0;
            }
            String str = String.valueOf(C0203d.m662a(this.f600i.getBytes())) + this.f602k + "_" + this.f603l + "_" + this.f604m;
            this.f594c = m738a(str, this.f595d);
            if (this.f594c != null) {
                return 1;
            }
            this.f601j = String.valueOf(this.f601j) + str;
            if (!this.f599h) {
                if (new File(this.f601j).exists()) {
                    this.f594c = BitmapFactory.decodeFile(this.f601j);
                    if (this.f594c != null) {
                        if (this.f597f) {
                            m742a(str, this.f594c, this.f595d);
                        }
                        return 1;
                    }
                } else if (new File(this.f600i).exists()) {
                    this.f601j = this.f600i;
                    this.f594c = BitmapFactory.decodeFile(this.f601j);
                    if (this.f594c != null) {
                        if (this.f597f) {
                            m742a(str, this.f594c, this.f595d);
                        }
                        return 1;
                    }
                }
            }
            if (!C0217a.m730b(this.f593b)) {
                return -1;
            }
            this.f594c = m734a(this.f600i, this.f602k, this.f603l);
            if (this.f594c == null) {
                return 0;
            }
            this.f594c = m733a(this.f594c, this.f602k, this.f603l);
            switch (this.f604m) {
                case 1:
                    this.f594c = m732a(this.f594c);
                    break;
            }
            if (this.f597f) {
                m742a(str, this.f594c, this.f595d);
            }
            if (this.f598g && !C0204e.m666a(this.f601j)) {
                m736a(this.f601j, this.f594c, (Bitmap.CompressFormat) null);
            }
            return 1;
        } catch (Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m740a() {
        m743a(this.f596e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Integer num) {
        super.onPostExecute(num);
        mo744b();
    }

    /* JADX INFO: renamed from: a */
    public void m742a(String str, Bitmap bitmap, String str2) {
        Map map;
        if (C0204e.m666a(str2) || (map = (Map) f591n.get(str2)) == null) {
            map = f590a;
        }
        synchronized (map) {
            map.put(str, new SoftReference(bitmap));
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void m743a(boolean z) {
        this.f596e = z;
        executeOnExecutor(this.f596e ? AsyncTask.THREAD_POOL_EXECUTOR : AsyncTask.SERIAL_EXECUTOR, 0);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo744b();

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
    }
}
