package android.support.v4.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    private static final String[] f244a = {"_display_name", "_size"};

    /* JADX INFO: renamed from: b */
    private static final File f245b = new File(FilePathGenerator.ANDROID_DIR_SEP);

    /* JADX INFO: renamed from: c */
    private static HashMap f246c = new HashMap();

    /* JADX INFO: renamed from: d */
    private InterfaceC0064c f247d;

    /* JADX INFO: renamed from: a */
    private static int m235a(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC0064c m236a(Context context, String str) {
        InterfaceC0064c interfaceC0064cM240b;
        synchronized (f246c) {
            interfaceC0064cM240b = (InterfaceC0064c) f246c.get(str);
            if (interfaceC0064cM240b == null) {
                try {
                    try {
                        interfaceC0064cM240b = m240b(context, str);
                        f246c.put(str, interfaceC0064cM240b);
                    } catch (IOException e) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    }
                } catch (XmlPullParserException e2) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                }
            }
        }
        return interfaceC0064cM240b;
    }

    /* JADX INFO: renamed from: a */
    private static File m237a(File file, String... strArr) {
        int length = strArr.length;
        int i = 0;
        File file2 = file;
        while (i < length) {
            String str = strArr[i];
            i++;
            file2 = str != null ? new File(file2, str) : file2;
        }
        return file2;
    }

    /* JADX INFO: renamed from: a */
    private static Object[] m238a(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    /* JADX INFO: renamed from: a */
    private static String[] m239a(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC0064c m240b(Context context, String str) throws IOException, XmlPullParserException {
        File fileM237a;
        C0065d c0065d = new C0065d(str);
        XmlResourceParser xmlResourceParserLoadXmlMetaData = context.getPackageManager().resolveContentProvider(str, 128).loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return c0065d;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    fileM237a = m237a(f245b, attributeValue2);
                } else if ("files-path".equals(name)) {
                    fileM237a = m237a(context.getFilesDir(), attributeValue2);
                } else if ("cache-path".equals(name)) {
                    fileM237a = m237a(context.getCacheDir(), attributeValue2);
                } else {
                    fileM237a = "external-path".equals(name) ? m237a(Environment.getExternalStorageDirectory(), attributeValue2) : null;
                }
                if (fileM237a != null) {
                    c0065d.m246a(attributeValue, fileM237a);
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.f247d = m236a(context, providerInfo.authority);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f247d.mo245a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo245a = this.f247d.mo245a(uri);
        int iLastIndexOf = fileMo245a.getName().lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo245a.getName().substring(iLastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws java.io.FileNotFoundException {
        return ParcelFileDescriptor.open(this.f247d.mo245a(uri), m235a(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        File fileMo245a = this.f247d.mo245a(uri);
        if (strArr == null) {
            strArr = f244a;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int length = strArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            String str3 = strArr[i2];
            if ("_display_name".equals(str3)) {
                strArr3[i3] = "_display_name";
                i = i3 + 1;
                objArr[i3] = fileMo245a.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i3] = "_size";
                i = i3 + 1;
                objArr[i3] = Long.valueOf(fileMo245a.length());
            } else {
                i = i3;
            }
            i2++;
            i3 = i;
        }
        String[] strArrM239a = m239a(strArr3, i3);
        Object[] objArrM238a = m238a(objArr, i3);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM239a, 1);
        matrixCursor.addRow(objArrM238a);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
