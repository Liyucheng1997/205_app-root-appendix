package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.android.p017d.p018a.C0214b;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p027d.p028a.C0488l;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class WordCardWebActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1409a;

    /* JADX INFO: renamed from: b */
    String f1410b;

    /* JADX INFO: renamed from: c */
    String f1411c;

    /* JADX INFO: renamed from: d */
    String f1412d;

    /* JADX INFO: renamed from: e */
    String f1413e;

    /* JADX INFO: renamed from: f */
    String f1414f;

    /* JADX INFO: renamed from: h */
    private Context f1416h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f1417i;

    /* JADX INFO: renamed from: j */
    private RelativeLayout f1418j;

    /* JADX INFO: renamed from: k */
    private TextView f1419k;

    /* JADX INFO: renamed from: l */
    private ImageButton f1420l;

    /* JADX INFO: renamed from: m */
    private ImageButton f1421m;

    /* JADX INFO: renamed from: n */
    private WebView f1422n;

    /* JADX INFO: renamed from: o */
    ProgressBar f1423o;

    /* JADX INFO: renamed from: s */
    private String f1427s;

    /* JADX INFO: renamed from: t */
    private String f1428t;

    /* JADX INFO: renamed from: u */
    private String f1429u;

    /* JADX INFO: renamed from: v */
    private C0476a f1430v;

    /* JADX INFO: renamed from: w */
    private C0488l f1431w;

    /* JADX INFO: renamed from: x */
    String f1432x;

    /* JADX INFO: renamed from: p */
    private int f1424p = 1;

    /* JADX INFO: renamed from: q */
    private int f1425q = 1;

    /* JADX INFO: renamed from: r */
    private String f1426r = "xxx";

    /* JADX INFO: renamed from: g */
    MediaPlayer f1415g = null;

    /* JADX INFO: renamed from: a */
    private void m1165a() {
        this.f1410b = ConstantsUI.PREF_FILE_PATH;
        this.f1411c = ConstantsUI.PREF_FILE_PATH;
        this.f1412d = ConstantsUI.PREF_FILE_PATH;
        this.f1413e = ConstantsUI.PREF_FILE_PATH;
    }

    /* JADX INFO: renamed from: a */
    private void m1166a(String str) throws Throwable {
        if (C0204e.m665a(this.f1410b, str)) {
            return;
        }
        m1165a();
        if (C0204e.m666a(str)) {
            return;
        }
        this.f1414f = String.valueOf(new C0201b().m660b());
        this.f1410b = str;
        m1168b(this.f1410b);
        String[] strArrM1303a = this.f1430v.m1303a(this.f1410b);
        if (strArrM1303a != null) {
            this.f1412d = strArrM1303a[1].trim();
            int iIndexOf = this.f1412d.indexOf("]") + 1;
            if (iIndexOf > 0) {
                this.f1411c = this.f1412d.substring(0, iIndexOf);
                this.f1412d = this.f1412d.substring(iIndexOf);
            }
            int length = this.f1412d.length() - 1;
            if (this.f1412d.lastIndexOf(SpecilApiUtil.LINE_SEP) == length) {
                this.f1412d = this.f1412d.substring(0, length);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: b */
    private void m1168b(String str) throws Throwable {
        Exception e = null;
        Throwable th = null;
        FileInputStream fileInputStream;
        byte[] bArrM705a = null;
        int iA = this.f1431w.m1338a(str.getBytes());
        if (iA < 0) {
            return;
        }
        try {
            String[] strArrSplit = new String(this.f1431w.m1346c(iA), "utf-8").split(",");
            if (strArrSplit != null) {
                String str2 = "http://pic.dicts.cn" + strArrSplit[0];
                String str3 = ConstantsUI.PREF_FILE_PATH;
                try {
                    str3 = String.valueOf(MyApplication.f550f) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
                } catch (Exception eL) {
                    e.printStackTrace();
                }
                File file = new File(str3);
                boolean exists = file.exists();
                FileInputStream fisClose = null;
                try {
                    if (!exists) {
                        AsyncTaskC0364em asyncTaskC0364em = new AsyncTaskC0364em(this, this.f1416h, false, str);
                        asyncTaskC0364em.f560d = false;
                        asyncTaskC0364em.f563g = this.f1414f;
                        asyncTaskC0364em.f561e = false;
                        asyncTaskC0364em.f562f = true;
                        asyncTaskC0364em.f567k = str3;
                        asyncTaskC0364em.f565i = str2;
                        asyncTaskC0364em.m712a(true);
                        return;
                    }
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            bArrM705a = AbstractAsyncTaskC0210a.m705a(fileInputStream);
                            fisClose = fileInputStream;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                    fisClose = fileInputStream;
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    fisClose = fileInputStream;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                    bArrM705a = null;
                                    fisClose = fileInputStream;
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    bArrM705a = null;
                                    fisClose = fileInputStream;
                                }
                            } else {
                                bArrM705a = null;
                                fisClose = fileInputStream;
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        fileInputStream = null;
                    } catch (Throwable thL) {
                        th = th;
                        fisClose = null;
                    }
                    m1170a(bArrM705a, this.f1414f, str);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
                if (fisClose != null) {
                    try {
                        fisClose.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m1169c(String str) {
        if (str != null) {
            String lowerCase = str.substring(0, 1).toLowerCase();
            String strReplaceAll = ("http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3").replaceAll(" ", "%20");
            try {
                this.f1432x = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(strReplaceAll.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                this.f1432x = ConstantsUI.PREF_FILE_PATH;
            }
            if (C0204e.m666a(this.f1432x)) {
                Toast.makeText(getBaseContext(), "未知错误", 0).show();
            } else {
                boolean zExists = new File(this.f1432x).exists();
                if (!zExists) {
                    strReplaceAll = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
                    try {
                        this.f1432x = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(strReplaceAll.getBytes());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.f1432x = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (C0204e.m666a(this.f1432x)) {
                        Toast.makeText(getBaseContext(), "未知错误", 0).show();
                    } else {
                        zExists = new File(this.f1432x).exists();
                    }
                }
                if (zExists) {
                    if (this.f1415g == null) {
                        this.f1415g = new MediaPlayer();
                    } else {
                        this.f1415g.reset();
                    }
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f1432x);
                        this.f1415g.setDataSource(fileInputStream.getFD());
                        fileInputStream.close();
                        this.f1415g.prepare();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    this.f1415g.start();
                } else if (C0217a.m728a(this.f1416h)) {
                    AsyncTaskC0365en asyncTaskC0365en = new AsyncTaskC0365en(this, this.f1416h, false);
                    asyncTaskC0365en.f560d = false;
                    asyncTaskC0365en.f561e = false;
                    asyncTaskC0365en.f562f = true;
                    asyncTaskC0365en.f567k = this.f1432x;
                    asyncTaskC0365en.f565i = strReplaceAll;
                    asyncTaskC0365en.m710a();
                } else {
                    Toast.makeText(getBaseContext(), "无法连接到语音服务器.", 0).show();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1170a(byte[] bArr, String str, String str2) {
        if (bArr == null) {
            return;
        }
        this.f1413e = new StringBuffer().append("data:image/png;base64,").append(Base64.encodeToString(bArr, 2)).toString();
        if (C0204e.m665a(this.f1414f, str)) {
            this.f1422n.loadUrl("javascript:setimage('" + this.f1413e + "')");
        }
    }

    public void getInfomation(String str, String str2, String str3) throws Throwable {
        m1166a(str);
        if (!"0".equals(str2)) {
            this.f1422n.loadUrl("javascript:setphonetic('" + this.f1411c + "')");
        }
        if (!"0".equals(str3)) {
            this.f1422n.loadUrl("javascript:setmeaning('" + this.f1412d + "')");
        }
        m1169c(this.f1410b);
    }

    public void getMeaning(String str, String str2) throws Throwable {
        m1166a(str);
        if ("0".equals(str2)) {
            return;
        }
        this.f1422n.loadUrl("javascript:setmeaning('" + this.f1412d + "')");
    }

    public void getPhonetic(String str, String str2) throws Throwable {
        m1166a(str);
        if ("0".equals(str2)) {
            return;
        }
        this.f1422n.loadUrl("javascript:setphonetic('" + this.f1411c + "')");
    }

    public void getSound(String str) {
        if (C0204e.m666a(str)) {
            return;
        }
        m1169c(str);
    }

    public void getWordInfo(String str) {
        int iM1308c = this.f1409a.m760d().m1308c(str.getBytes());
        if (iM1308c < 0) {
            Toast.makeText(this.f1416h, "找不到该单词", 0).show();
            return;
        }
        Intent intent = new Intent(this.f1416h, (Class<?>) WordMeaning.class);
        intent.putExtra("wordId", iM1308c);
        intent.putExtra("insertIntoDao", false);
        intent.putExtra("meaningType", 5);
        startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_right /* 2131099909 */:
                share(ConstantsUI.PREF_FILE_PATH, String.valueOf(this.f1425q));
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1427s = getIntent().getStringExtra("url_type");
        this.f1424p = getIntent().getIntExtra("book", 1);
        this.f1426r = getIntent().getStringExtra("bookName");
        this.f1425q = getIntent().getIntExtra("lesson", 1) + 1;
        String strM662a = null;
        try {
            strM662a = C0203d.m662a((String.valueOf(this.f1425q) + "dict20160202").getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }
        String string = new StringBuffer().append("http://module.dicts.cn/textword/").append(this.f1424p).append(FilePathGenerator.ANDROID_DIR_SEP).append(strM662a).append(this.f1427s).toString();
        this.f1428t = String.valueOf(string) + ".html";
        this.f1429u = String.valueOf(string) + "wx.html";
        this.f1409a = (MyApplication) getApplication();
        this.f1416h = this;
        this.f1430v = this.f1409a.m760d();
        this.f1431w = this.f1409a.m777u();
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_webview_progressbar);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1417i = (LinearLayout) findViewById(R.id.background);
        this.f1417i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1418j = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1418j.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1419k = (TextView) findViewById(R.id.titlebar_center);
        this.f1419k.setText(this.f1426r);
        this.f1419k.setVisibility(0);
        this.f1420l = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1420l.setVisibility(0);
        this.f1420l.setOnClickListener(this);
        this.f1421m = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1421m.setImageResource(R.drawable.bt_wx);
        this.f1421m.setVisibility(0);
        this.f1421m.setOnClickListener(this);
        this.f1423o = (ProgressBar) findViewById(R.id.pgWebLoad);
        this.f1422n = (WebView) findViewById(R.id.WVContent);
        this.f1422n.getSettings().setSupportZoom(true);
        this.f1422n.getSettings().setBuiltInZoomControls(true);
        this.f1422n.getSettings().setJavaScriptEnabled(true);
        this.f1422n.setWebChromeClient(new C0363el(this));
        this.f1422n.addJavascriptInterface(this, "android_dict_wxdict");
        this.f1422n.loadUrl(this.f1428t);
    }

    public void share(String str, String str2) {
        C0214b.m717a(this.f1416h).m725a(this.f1429u, new StringBuffer().append(this.f1426r).append("第").append(String.valueOf(str2) + 1).append("课的生词").toString(), (Bitmap) null, "词根词缀记忆字典", true, (String) null);
    }
}
