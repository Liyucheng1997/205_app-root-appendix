package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.p024a.DialogC0240a;
import com.ghosun.dict.p025b.C0450d;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0573m;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import org.codehaus.jettison.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class WebReader extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1019a;

    /* JADX INFO: renamed from: b */
    public String f1020b;

    /* JADX INFO: renamed from: c */
    public String f1021c;

    /* JADX INFO: renamed from: d */
    public List f1022d;

    /* JADX INFO: renamed from: e */
    private Context f1023e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f1024f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f1025g;

    /* JADX INFO: renamed from: h */
    private TextView f1026h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1027i;

    /* JADX INFO: renamed from: j */
    private ImageButton f1028j;

    /* JADX INFO: renamed from: k */
    private WebView f1029k;

    /* JADX INFO: renamed from: l */
    private final WebViewClient f1030l = new C0292bv(this);

    /* JADX INFO: renamed from: m */
    private final WebChromeClient f1031m = new C0293bw(this);

    /* JADX INFO: renamed from: a */
    private String m998a(String str, List list) {
        String str2 = this.f1019a.m759c().m1385b() ? "#333333" : "#f0f0f0";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<!doctype html>");
        stringBuffer.append("<html>");
        stringBuffer.append("<head>");
        stringBuffer.append("<meta charset=\"utf-8\">");
        stringBuffer.append("<script type=\"text/javascript\" src=\"file:///android_asset/init.js\"> ");
        stringBuffer.append("</script>");
        if (this.f1019a.m759c().m1385b()) {
            stringBuffer.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/webreader_night.css\">");
        } else {
            stringBuffer.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/webreader.css\">");
        }
        stringBuffer.append("</head>");
        stringBuffer.append("<body onLoad=\"init()\"> ");
        stringBuffer.append("<div style=\"height: 20px;\"></div>");
        stringBuffer.append("<div class=\"am-container\" style=\"text-align: center;height: 60px;\">");
        stringBuffer.append("<h3 valign=\"top\">");
        stringBuffer.append(str);
        stringBuffer.append("</h3>");
        stringBuffer.append("<div style=\"width:100%;height:0px;border:none;border-bottom:1px solid #dfe0e3;\"></div>");
        stringBuffer.append("</div>");
        stringBuffer.append("<div class=\"am-container\">");
        stringBuffer.append("<div class=\"am-panel\"\tstyle=\"width: 99%; background-color: ").append(str2).append(";\">");
        stringBuffer.append("<div class=\"am-panel-bd\">");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            stringBuffer.append("<div class=\"div-en\" data-paragraph=\"");
            stringBuffer.append(i);
            stringBuffer.append("\"><p>");
            stringBuffer.append(((C0573m) list.get(i)).english_section);
            stringBuffer.append("</div>");
        }
        stringBuffer.append("</div>");
        stringBuffer.append("</div>");
        stringBuffer.append("</div>");
        stringBuffer.append("<hr>");
        stringBuffer.append("<div class=\"am-container\" style=\"text-align: center;\">");
        stringBuffer.append("词根词缀记忆字典 <br>");
        stringBuffer.append("</div>");
        stringBuffer.append("<br>");
        stringBuffer.append("</body>");
        stringBuffer.append("</html>");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m999a() {
        AsyncTaskC0294bx asyncTaskC0294bx = new AsyncTaskC0294bx(this, this.f1023e, false);
        asyncTaskC0294bx.f560d = false;
        asyncTaskC0294bx.f565i = this.f1020b;
        asyncTaskC0294bx.m710a();
    }

    /* JADX INFO: renamed from: a */
    public String m1000a(String str) throws Throwable {
        Exception e = null;
        Throwable th = null;
        FileInputStream fileInputStream;
        String str2 = null;
        File file = new File(str);
        try {
            if (file.exists()) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        String str3 = new String(bArr);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception eL) {
                            }
                        }
                        str2 = str3;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        file.delete();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                            }
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileInputStream = null;
                } catch (Throwable thL) {
                    fileInputStream = null;
                    th = th;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e5) {
                        }
                    }
                    throw th;
                }
            }
            return str2;
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public void m1001a(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str2.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1002a(String str, boolean z) throws JSONException {
        C0450d c0450d = new C0450d();
        c0450d.m1278a(str);
        if (c0450d.f1885b == null || c0450d.f1885b.size() <= 0) {
            return;
        }
        if (z) {
            try {
                m1001a(String.valueOf(MyApplication.f553i) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(this.f1020b.getBytes()), str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f1021c = c0450d.f1884a;
        this.f1022d = c0450d.f1885b;
        this.f1029k.loadDataWithBaseURL(null, m998a(this.f1021c, this.f1022d), "text/html", "utf-8", null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle){
        String strM1000a;
        super.onCreate(bundle);
        this.f1020b = getIntent().getExtras().getString("url");
        this.f1019a = (MyApplication) getApplication();
        this.f1023e = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_imgbtn_webview_progressbar);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1024f = (LinearLayout) findViewById(R.id.background);
        this.f1024f.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1025g = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1025g.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1026h = (TextView) findViewById(R.id.titlebar_center);
        this.f1026h.setText(" ");
        this.f1026h.setVisibility(0);
        this.f1027i = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1027i.setVisibility(0);
        this.f1027i.setOnClickListener(this);
        this.f1028j = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1028j.setImageResource(R.drawable.bt_next_1);
        this.f1028j.setVisibility(8);
        this.f1028j.setOnClickListener(this);
        this.f1029k = (WebView) findViewById(R.id.WVContent);
        this.f1029k.getSettings().setDefaultTextEncodingName("utf-8");
        this.f1029k.getSettings().setJavaScriptEnabled(true);
        this.f1029k.setWebViewClient(this.f1030l);
        this.f1029k.setWebChromeClient(this.f1031m);
        this.f1029k.addJavascriptInterface(this, "ghosun_click");
        this.f1025g.setBackgroundResource(myApplication.m759c().f2039b);
        try {
            strM1000a = m1000a(String.valueOf(MyApplication.f553i) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(this.f1020b.getBytes()));
        } catch (Throwable e) {
            e.printStackTrace();
            strM1000a = null;
        }
        if (!C0204e.m666a(strM1000a)) {
            try {
                m1002a(strM1000a, false);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        m999a();
        if (myApplication.m759c().m1385b()) {
            this.f1029k.setBackgroundColor(0);
            this.f1029k.setLayerType(1, null);
        }
    }

    public void showTrunslateDialog(String str, String str2) {
        DialogC0240a dialogC0240a = new DialogC0240a(this);
        dialogC0240a.f1570c = str;
        dialogC0240a.f1569b = Integer.parseInt(str2);
        dialogC0240a.show();
    }
}
