package com.ghosun.ecreader.p035d;

import com.tencent.p037mm.sdk.platformtools.Util;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: renamed from: com.ghosun.ecreader.d.b */
/* JADX INFO: loaded from: classes.dex */
class C0614b implements ResponseHandler {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ File f2448a;

    C0614b(File file) {
        this.f2448a = file;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // org.apache.http.client.ResponseHandler
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean handleResponse(HttpResponse httpResponse){
        Exception e = null;
        Throwable th = null;
        HttpEntity entity;
        InputStream content;
        InputStream inputStream;
        FileOutputStream fileOutputStream = null;
        if (httpResponse.getStatusLine().getStatusCode() == 200 && (entity = httpResponse.getEntity()) != null) {
            try {
                if (this.f2448a.exists()) {
                    this.f2448a.delete();
                }
                content = entity.getContent();
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(this.f2448a);
                    try {
                        byte[] bArr = new byte[Util.BYTE_OF_KB];
                        while (true) {
                            int i = content.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                        fileOutputStream2.flush();
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException eZ) {
                                e.printStackTrace();
                            }
                        }
                        if (content == null) {
                            return true;
                        }
                        try {
                            content.close();
                            return true;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return true;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        inputStream = content;
                        try {
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (inputStream == null) {
                                return false;
                            }
                            try {
                                inputStream.close();
                                return false;
                            } catch (IOException e5) {
                                e5.printStackTrace();
                                return false;
                            }
                        } catch (Throwable thL) {
                            th = th;
                            content = inputStream;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            if (content != null) {
                                try {
                                    content.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (content != null) {
                            content.close();
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    inputStream = content;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e9) {
                e = e9;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                content = null;
            }
        }
        return false;
    }
}
