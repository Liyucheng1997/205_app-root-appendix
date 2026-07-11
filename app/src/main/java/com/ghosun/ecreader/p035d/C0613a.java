package com.ghosun.ecreader.p035d;

import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0566f;
import com.ghosun.dict.p031f.C0567g;
import com.ghosun.dict.p031f.C0568h;
import com.ghosun.dict.p031f.C0569i;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.apache.http.ProtocolVersion;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicHttpResponse;

/* JADX INFO: renamed from: com.ghosun.ecreader.d.a */
/* JADX INFO: loaded from: classes.dex */
public class C0613a {
    /* JADX WARN: Code duplicated, block: B:65:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static boolean m1514a(C0564d c0564d) {
        try {
        Exception e = null;
        Throwable th = null;
        FileInputStream fileInputStream;
        int i;
        FileInputStream fileInputStream2 = null;
        try {
            if (c0564d.version != 1) {
                if (0 != 0) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException eZ) {
                    }
                }
                return false;
            }
            fileInputStream = new FileInputStream(c0564d.file);
            try {
                byte[] bArr = new byte[4];
                fileInputStream.read(bArr);
                c0564d.isTranslate = ByteBuffer.wrap(bArr).getInt();
                byte[] bArr2 = new byte[4];
                fileInputStream.read(bArr2);
                c0564d.chapterCount = ByteBuffer.wrap(bArr2).getInt();
                int i2 = 8;
                if (c0564d.isTranslate != 1) {
                    int i3 = 0;
                    while (i3 < c0564d.chapterCount) {
                        C0566f c0566f = new C0566f();
                        c0566f.chapterNum = i3;
                        byte[] bArr3 = new byte[4];
                        fileInputStream.read(bArr3);
                        c0566f.eLenght = ByteBuffer.wrap(bArr3).getInt();
                        c0564d.chapterList.add(c0566f);
                        i3++;
                        i2 += 4;
                    }
                    i = i2;
                } else {
                    int i4 = 0;
                    while (i4 < c0564d.chapterCount) {
                        C0566f c0566f2 = new C0566f();
                        c0566f2.chapterNum = i4;
                        byte[] bArr4 = new byte[4];
                        fileInputStream.read(bArr4);
                        c0566f2.setSectionCount(ByteBuffer.wrap(bArr4).getInt());
                        fileInputStream.read(bArr4);
                        c0566f2.eLenght = ByteBuffer.wrap(bArr4).getInt();
                        fileInputStream.read(bArr4);
                        c0566f2.cLenght = ByteBuffer.wrap(bArr4).getInt();
                        int i5 = fileInputStream.read();
                        byte[] bArr5 = new byte[i5];
                        fileInputStream.read(bArr5);
                        c0566f2.eTitle = new String(bArr5);
                        int i6 = i2 + 4 + 4 + 4 + 1 + i5;
                        int i7 = fileInputStream.read();
                        byte[] bArr6 = new byte[i7];
                        fileInputStream.read(bArr6);
                        c0566f2.cTitle = new String(bArr6);
                        c0564d.chapterList.add(c0566f2);
                        i4++;
                        i2 = i7 + i6 + 1;
                    }
                    i = i2;
                }
                int i8 = 0;
                while (i8 < c0564d.chapterCount) {
                    ((C0566f) c0564d.chapterList.get(i8)).setPos(i8 == 0 ? i : ((C0566f) c0564d.chapterList.get(i8 - 1)).cEnd);
                    i8++;
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                    }
                }
                return true;
            } catch (Exception e3) {
                e = e3;
                fileInputStream2 = fileInputStream;
            } catch (Throwable thL) {
                th = th;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            e.printStackTrace();
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e6) {
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = fileInputStream2;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
        } catch (Throwable _t) {
            _t.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static boolean m1515a(C0567g c0567g) {
        try {
        Exception e = null;
        Throwable th = null;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        boolean zBooleanValue;
        File file = new File(c0567g.f2239c);
        if (!file.exists()) {
            C0614b c0614b = new C0614b(file);
            try {
                zBooleanValue = ((Boolean) new DefaultHttpClient().execute(new HttpGet(c0567g.f2238b), c0614b)).booleanValue();
            } catch (Exception eL) {
                try {
                    BasicHttpResponse basicHttpResponse = new BasicHttpResponse(new ProtocolVersion("HTTP_ERROR", 1, 1), 500, "ERROR");
                    basicHttpResponse.setReasonPhrase(e.getMessage());
                    c0614b.handleResponse(basicHttpResponse);
                    zBooleanValue = false;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    zBooleanValue = false;
                }
            }
            if (!zBooleanValue) {
                return false;
            }
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4];
                fileInputStream.read(bArr);
                c0567g.f2240d = ByteBuffer.wrap(bArr).getInt();
                byte[] bArr2 = new byte[4];
                fileInputStream.read(bArr2);
                c0567g.f2241e = ByteBuffer.wrap(bArr2).getInt();
                for (int i = 0; i < c0567g.f2241e; i++) {
                    c0567g.getClass();
                    C0568h c0568h = new C0568h(c0567g);
                    byte[] bArr3 = new byte[4];
                    fileInputStream.read(bArr3);
                    c0568h.f2243a = ByteBuffer.wrap(bArr3).getInt();
                    c0567g.f2242f.add(c0568h);
                }
                for (int i2 = 0; i2 < c0567g.f2241e; i2++) {
                    C0568h c0568h2 = (C0568h) c0567g.f2242f.get(i2);
                    for (int i3 = 0; i3 < c0568h2.f2243a; i3++) {
                        c0568h2.getClass();
                        C0569i c0569i = new C0569i(c0568h2);
                        byte[] bArr4 = new byte[4];
                        fileInputStream.read(bArr4);
                        c0569i.f2247a = ByteBuffer.wrap(bArr4).getInt();
                        byte[] bArr5 = new byte[4];
                        fileInputStream.read(bArr5);
                        c0569i.f2248b = ByteBuffer.wrap(bArr5).getInt();
                        byte[] bArr6 = new byte[4];
                        fileInputStream.read(bArr6);
                        c0569i.f2249c = ByteBuffer.wrap(bArr6).getInt();
                        c0568h2.f2245c.add(c0569i);
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                    }
                }
                return true;
            } catch (Exception e4) {
                e = e4;
                fileInputStream2 = fileInputStream;
                try {
                    e.printStackTrace();
                    file.delete();
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e5) {
                        }
                    }
                    return false;
                } catch (Throwable thL) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e6) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            fileInputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        } catch (Throwable _t) {
            _t.printStackTrace();
        }
        return false;
    }
}
