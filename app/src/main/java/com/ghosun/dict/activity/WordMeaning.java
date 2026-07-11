package com.ghosun.dict.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.android.p017d.p018a.C0214b;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.p024a.DialogC0240a;
import com.ghosun.dict.p023a.C0233j;
import com.ghosun.dict.p023a.C0234k;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p023a.C0237n;
import com.ghosun.dict.p025b.C0472z;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p027d.p028a.C0477a;
import com.ghosun.dict.p027d.p028a.C0478b;
import com.ghosun.dict.p027d.p028a.C0479c;
import com.ghosun.dict.p027d.p028a.C0481e;
import com.ghosun.dict.p027d.p028a.C0483g;
import com.ghosun.dict.p027d.p028a.C0484h;
import com.ghosun.dict.p027d.p028a.C0487k;
import com.ghosun.dict.p027d.p028a.C0488l;
import com.ghosun.dict.p027d.p028a.C0489m;
import com.ghosun.dict.p027d.p028a.C0490n;
import com.ghosun.dict.p027d.p028a.C0491o;
import com.ghosun.dict.p027d.p028a.C0492p;
import com.ghosun.dict.p027d.p028a.C0493q;
import com.ghosun.dict.p027d.p028a.C0494r;
import com.ghosun.dict.p031f.C0551ah;
import com.ghosun.dict.p031f.C0556am;
import com.ghosun.dict.p031f.C0557an;
import com.ghosun.dict.p031f.C0558ao;
import com.ghosun.dict.p031f.C0559ap;
import com.ghosun.dict.p031f.C0575o;
import com.ghosun.dict.p031f.C0576p;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WordMeaning extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: B */
    String f1458B;

    /* JADX INFO: renamed from: C */
    String f1459C;

    /* JADX INFO: renamed from: D */
    private ArrayList f1460D;

    /* JADX INFO: renamed from: E */
    private C0476a f1461E;

    /* JADX INFO: renamed from: F */
    private C0488l f1462F;

    /* JADX INFO: renamed from: a */
    public MyApplication f1465a;

    /* JADX INFO: renamed from: d */
    String f1468d;

    /* JADX INFO: renamed from: e */
    String f1469e;

    /* JADX INFO: renamed from: f */
    String f1470f;

    /* JADX INFO: renamed from: g */
    String f1471g;

    /* JADX INFO: renamed from: h */
    Context f1472h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f1473i;

    /* JADX INFO: renamed from: j */
    private RelativeLayout f1474j;

    /* JADX INFO: renamed from: k */
    private TextView f1475k;

    /* JADX INFO: renamed from: l */
    private ImageButton f1476l;

    /* JADX INFO: renamed from: m */
    private ImageButton f1477m;

    /* JADX INFO: renamed from: n */
    private ImageButton f1478n;

    /* JADX INFO: renamed from: o */
    WebView f1479o;

    /* JADX INFO: renamed from: p */
    Button f1480p;

    /* JADX INFO: renamed from: q */
    Button f1481q;

    /* JADX INFO: renamed from: r */
    private Button f1482r;

    /* JADX INFO: renamed from: s */
    private Button f1483s;

    /* JADX INFO: renamed from: t */
    private Button f1484t;

    /* JADX INFO: renamed from: u */
    private Button f1485u;

    /* JADX INFO: renamed from: v */
    String f1486v;

    /* JADX INFO: renamed from: w */
    private C0214b f1487w;

    /* JADX INFO: renamed from: x */
    private int f1488x;

    /* JADX INFO: renamed from: z */
    private boolean f1490z;

    /* JADX INFO: renamed from: b */
    MediaPlayer f1466b = null;

    /* JADX INFO: renamed from: y */
    private int f1489y = -1;

    /* JADX INFO: renamed from: A */
    int f1457A = 0;

    /* JADX INFO: renamed from: c */
    boolean f1467c = false;

    /* JADX INFO: renamed from: G */
    private final WebViewClient f1463G = new C0371et(this);

    /* JADX INFO: renamed from: H */
    private final WebChromeClient f1464H = new C0385fg(this);

    /* JADX INFO: renamed from: a */
    public static Bitmap m1177a(String str) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new URL(str).openStream(), Util.BYTE_OF_KB);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream, Util.BYTE_OF_KB);
            m1182a(bufferedInputStream, bufferedOutputStream);
            bufferedOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1178a() {
        byte[] bArrM1314e;
        String str;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iIndexOf;
        int iIndexOf2;
        int iLastIndexOf;
        int iA11;
        String str2;
        C0492p c0492pM773q;
        int iA12;
        int iA13;
        int iIndexOf3;
        int iIndexOf4;
        switch (this.f1488x) {
            case 1:
                this.f1457A = this.f1461E.m1304b(this.f1489y);
                break;
            case 2:
                if (this.f1489y < 0) {
                    this.f1489y = 0;
                    return;
                } else {
                    if (this.f1489y >= C0495b.f1998r.size()) {
                        this.f1489y = C0495b.f1998r.size() - 1;
                        return;
                    }
                    this.f1457A = this.f1461E.m1308c(((C0576p) C0495b.f1998r.get(this.f1489y)).getWord());
                }
                break;
            case 3:
                if (this.f1489y < 0) {
                    this.f1489y = 0;
                    return;
                } else {
                    if (this.f1489y >= this.f1465a.m758b().f2066e.size()) {
                        this.f1489y = this.f1465a.m758b().f2066e.size() - 1;
                        return;
                    }
                    this.f1457A = this.f1461E.m1308c(((C0559ap) this.f1465a.m758b().f2066e.get(this.f1489y)).word.toLowerCase().getBytes());
                }
                break;
            case 4:
                if (this.f1489y < 0) {
                    this.f1489y = 0;
                    return;
                } else {
                    if (this.f1489y >= this.f1465a.m758b().f2067f.size()) {
                        this.f1489y = this.f1465a.m758b().f2067f.size() - 1;
                        return;
                    }
                    this.f1457A = this.f1461E.m1308c(((C0559ap) this.f1465a.m758b().f2067f.get(this.f1489y)).word.toLowerCase().getBytes());
                }
                break;
            case 5:
                this.f1457A = this.f1489y;
                this.f1482r.setVisibility(8);
                this.f1483s.setVisibility(8);
                break;
            case 6:
                if (this.f1489y < 0) {
                    this.f1489y = 0;
                    return;
                } else {
                    if (this.f1489y >= this.f1460D.size()) {
                        this.f1489y = this.f1460D.size() - 1;
                        return;
                    }
                    this.f1457A = ((Integer) this.f1460D.get(this.f1489y)).intValue();
                }
                break;
        }
        if (this.f1457A >= 0 && (bArrM1314e = this.f1461E.m1314e(this.f1457A)) != null) {
            this.f1458B = new String(bArrM1314e);
            this.f1475k.setText(this.f1458B);
            if (this.f1458B != null) {
                if (new C0236m(this.f1472h).m862a(this.f1458B) > 0) {
                    this.f1478n.setImageResource(R.drawable.new_add_word1);
                } else {
                    this.f1478n.setImageResource(R.drawable.new_add_word);
                }
            }
            byte[] bArrM1316f = this.f1461E.m1316f(this.f1457A);
            short sM1318g = this.f1461E.m1318g(this.f1457A);
            if (this.f1465a.m759c().m1385b()) {
            }
            StringBuilder sb = new StringBuilder();
            sb.append("<!DOCTYPE html>");
            sb.append("<html lang=\"zh\">");
            sb.append("<head>");
            sb.append("<meta charset=\"UTF-8\">");
            sb.append("<meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge,chrome=1\"> ");
            sb.append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
            sb.append("<title></title>");
            sb.append("<script type=\"text/javascript\" src=\"file:///android_asset/init.js\"></script>");
            sb.append("<link rel=\"stylesheet\" type=\"text/css\" href=\"file:///android_asset/css/normalize.css\" />");
            sb.append("<link rel=\"stylesheet\" type=\"text/css\" href=\"file:///android_asset/css/htmleaf-demo.css\">");
            sb.append("<link type=\"text/css\" rel=\"stylesheet\" href=\"file:///android_asset/css/pt.css\">");
            int i = MyApplication.f546b.getInt("HTML_FONT_SIZE", 3);
            if (this.f1465a.m759c().m1385b()) {
                if (i == 1) {
                    sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style1_night.css\">");
                } else if (i == 2) {
                    sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style2_night.css\">");
                } else if (i == 4) {
                    sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style4_night.css\">");
                } else if (i == 5) {
                    sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style5_night.css\">");
                } else {
                    sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style3_night.css\">");
                }
            } else if (i == 1) {
                sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style1.css\">");
            } else if (i == 2) {
                sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style2.css\">");
            } else if (i == 4) {
                sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style4.css\">");
            } else if (i == 5) {
                sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style5.css\">");
            } else {
                sb.append("<link rel=\"stylesheet\"\thref=\"file:///android_asset/css/style3.css\">");
            }
            sb.append("</head>");
            sb.append("<body onLoad=\"init()\">");
            sb.append("<div class=\"htmleaf-container\">");
            sb.append("<div id=\"questions\">");
            sb.append("<ul>");
            StringBuilder sb2 = new StringBuilder();
            if ((sM1318g & 16) != 0) {
                sb2.append(", ");
                sb2.append("四级");
            }
            if ((sM1318g & 8) != 0) {
                sb2.append(", ");
                sb2.append("六级");
            }
            if ((sM1318g & 4) != 0) {
                sb2.append(", ");
                sb2.append("专四");
            }
            if ((sM1318g & 2) != 0) {
                sb2.append(", ");
                sb2.append("专八");
            }
            if ((sM1318g & 32) != 0) {
                sb2.append(", ");
                sb2.append("考研");
            }
            if ((sM1318g & 128) != 0) {
                sb2.append(", ");
                sb2.append("托福");
            }
            if ((sM1318g & 64) != 0) {
                sb2.append(", ");
                sb2.append("GRE");
            }
            if ((sM1318g & 256) != 0) {
                sb2.append(", ");
                sb2.append("雅思");
            }
            if ((sM1318g & 512) != 0) {
                sb2.append(", ");
                sb2.append("高考");
            }
            this.f1459C = new String(bArrM1316f);
            this.f1459C = this.f1459C.replaceAll(SpecilApiUtil.LINE_SEP, "<br>");
            String strSubstring = ConstantsUI.PREF_FILE_PATH;
            if (this.f1459C.startsWith("英[") && (iIndexOf4 = this.f1459C.indexOf("]") + 1) > 0) {
                strSubstring = this.f1459C.substring(0, iIndexOf4);
                this.f1459C = this.f1459C.substring(iIndexOf4);
            }
            String str3 = strSubstring;
            if (!this.f1459C.startsWith("美[") || (iIndexOf3 = this.f1459C.indexOf("]") + 1) <= 0) {
                str = ConstantsUI.PREF_FILE_PATH;
            } else {
                String strSubstring2 = this.f1459C.substring(0, iIndexOf3);
                this.f1459C = this.f1459C.substring(iIndexOf3);
                str = strSubstring2;
            }
            sb.append("<li class=\"clearfix\">");
            sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>基本释义：" + this.f1458B + "</h5></div>");
            sb.append("<div class=\"foldContent\">");
            sb.append("<p class=\"content\">");
            if (!C0204e.m666a(str3)) {
                sb.append(str3);
            }
            if (!C0204e.m666a(str)) {
                sb.append(str);
            }
            if (!C0204e.m666a(str3) || !C0204e.m666a(str)) {
                sb.append("<br>");
            }
            sb.append(this.f1459C);
            if (sb2.length() > 0) {
                if (this.f1465a.m759c().m1385b()) {
                    sb.append("<br><FONT style=\"font-style:italic;color:#a00303\">范围：");
                } else {
                    sb.append("<br><FONT style=\"font-style:italic;color:#800505\">范围：");
                }
                sb.append(sb2.substring(1));
                sb.append("</FONT>");
            }
            sb.append("</p>");
            sb.append("<p class=\"image\" align=\"center\">");
            sb.append("<img id=\"word_image\" src=\"\" style=\"display:none;max-width:80%;\" />");
            sb.append("</p>");
            sb.append("</div>");
            sb.append("</li>");
            StringBuffer stringBuffer = new StringBuffer();
            C0493q c0493qM774r = this.f1465a.m774r();
            if (c0493qM774r != null && (iA13 = c0493qM774r.m1338a(bArrM1314e)) >= 0) {
                stringBuffer.append("<li class=\"clearfix\">");
                stringBuffer.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>经典例句</h5></div>");
                stringBuffer.append("<div class=\"foldContent\">");
                stringBuffer.append("<p class=\"content\">");
                stringBuffer.append("<div class=\"div-en\" data-paragraph=\"1\">");
                try {
                    String strReplaceAll = new String(c0493qM774r.m1346c(iA13), "utf-8").replaceAll("\r", "</br>");
                    C0472z c0472z = new C0472z();
                    try {
                        c0472z.m1285a(strReplaceAll);
                        if (c0472z.f1913c != null && c0472z.f1913c.size() > 0) {
                            for (int i2 = 0; i2 < c0472z.f1913c.size(); i2++) {
                                C0551ah c0551ah = (C0551ah) c0472z.f1913c.get(i2);
                                if (this.f1465a.m759c().m1385b()) {
                                    stringBuffer.append("<span style=\"color:#bbbbbb;\">");
                                } else {
                                    stringBuffer.append("<span style=\"color:#000000;\">");
                                }
                                String strSubstring3 = c0551ah.f2188e.substring(0, c0551ah.f2191s);
                                String strSubstring4 = c0551ah.f2188e.substring(c0551ah.f2191s, c0551ah.f2191s + c0551ah.f2189l);
                                String strSubstring5 = c0551ah.f2188e.substring(c0551ah.f2191s + c0551ah.f2189l);
                                stringBuffer.append(strSubstring3);
                                stringBuffer.append("<span style=\"color:green;\">");
                                stringBuffer.append(strSubstring4);
                                stringBuffer.append("</span>");
                                stringBuffer.append(strSubstring5);
                                stringBuffer.append("</span>");
                                stringBuffer.append("</br>");
                                stringBuffer.append("<span style=\"color:gray;\">");
                                if (c0551ah.f2192sc >= 0) {
                                    String strSubstring6 = c0551ah.f2187c.substring(0, c0551ah.f2192sc);
                                    String strSubstring7 = c0551ah.f2187c.substring(c0551ah.f2192sc, c0551ah.f2192sc + c0551ah.f2190lc);
                                    String strSubstring8 = c0551ah.f2187c.substring(c0551ah.f2190lc + c0551ah.f2192sc);
                                    stringBuffer.append(strSubstring6);
                                    stringBuffer.append("<span style=\"color:green;\">");
                                    stringBuffer.append(strSubstring7);
                                    stringBuffer.append("</span>");
                                    stringBuffer.append(strSubstring8);
                                } else {
                                    stringBuffer.append(c0551ah.f2192sc);
                                }
                                stringBuffer.append("</span>");
                                stringBuffer.append("</br></br>");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                stringBuffer.append("<a href=\"jdljmore:").append(this.f1458B).append("\">").append("更多...").append("</a>");
                stringBuffer.append("</div>");
                stringBuffer.append("</p>");
                stringBuffer.append("</div>");
                stringBuffer.append("</li>");
            }
            if (stringBuffer.length() <= 0 && (c0492pM773q = this.f1465a.m773q()) != null && (iA12 = c0492pM773q.m1338a(bArrM1314e)) >= 0) {
                stringBuffer.append("<li class=\"clearfix\">");
                stringBuffer.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>经典例句</h5></div>");
                stringBuffer.append("<div class=\"foldContent\">");
                stringBuffer.append("<p class=\"content\">");
                try {
                    String strReplaceAll2 = new String(c0492pM773q.m1346c(iA12), "utf-8").replaceAll("\r", "</br>");
                    C0472z c0472z2 = new C0472z();
                    try {
                        c0472z2.m1285a(strReplaceAll2);
                        if (c0472z2.f1913c != null && c0472z2.f1913c.size() > 0) {
                            for (int i3 = 0; i3 < c0472z2.f1913c.size(); i3++) {
                                C0551ah c0551ah2 = (C0551ah) c0472z2.f1913c.get(i3);
                                if (this.f1465a.m759c().m1385b()) {
                                    stringBuffer.append("<span style=\"color:#bbbbbb;\">");
                                } else {
                                    stringBuffer.append("<span style=\"color:#000000;\">");
                                }
                                String strSubstring9 = c0551ah2.f2188e.substring(0, c0551ah2.f2191s);
                                String strSubstring10 = c0551ah2.f2188e.substring(c0551ah2.f2191s, c0551ah2.f2191s + c0551ah2.f2189l);
                                String strSubstring11 = c0551ah2.f2188e.substring(c0551ah2.f2191s + c0551ah2.f2189l);
                                stringBuffer.append(strSubstring9);
                                stringBuffer.append("<span style=\"color:green;\">");
                                stringBuffer.append(strSubstring10);
                                stringBuffer.append("</span>");
                                stringBuffer.append(strSubstring11);
                                stringBuffer.append("</span>");
                                stringBuffer.append("</br>");
                                stringBuffer.append("<span style=\"color:gray;\">");
                                if (c0551ah2.f2192sc >= 0) {
                                    String strSubstring12 = c0551ah2.f2187c.substring(0, c0551ah2.f2192sc);
                                    String strSubstring13 = c0551ah2.f2187c.substring(c0551ah2.f2192sc, c0551ah2.f2192sc + c0551ah2.f2190lc);
                                    String strSubstring14 = c0551ah2.f2187c.substring(c0551ah2.f2190lc + c0551ah2.f2192sc);
                                    stringBuffer.append(strSubstring12);
                                    stringBuffer.append("<span style=\"color:green;\">");
                                    stringBuffer.append(strSubstring13);
                                    stringBuffer.append("</span>");
                                    stringBuffer.append(strSubstring14);
                                } else {
                                    stringBuffer.append(c0551ah2.f2192sc);
                                }
                                stringBuffer.append("</span>");
                                stringBuffer.append("</br></br>");
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                stringBuffer.append("<a href=\"jdljmore:").append(this.f1458B).append("\">").append("更多...").append("</a>");
                sb.append("</p>");
                stringBuffer.append("</div>");
                stringBuffer.append("</li>");
            }
            String str4 = null;
            C0491o c0491oM771o = this.f1465a.m771o();
            if (c0491oM771o != null && (iA11 = c0491oM771o.m1338a(bArrM1314e)) >= 0) {
                try {
                    str2 = new String(c0491oM771o.m1346c(iA11), "utf-8");
                } catch (UnsupportedEncodingException e5) {
                    e5.printStackTrace();
                    str2 = ConstantsUI.PREF_FILE_PATH;
                }
                String strReplaceAll3 = str2.replaceAll("\r", "</br>");
                C0472z c0472z3 = new C0472z();
                try {
                    c0472z3.m1285a(strReplaceAll3);
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
                str4 = c0472z3.f1911a;
            }
            sb.append("<li class=\"clearfix\">");
            sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>单词笔记</h5>");
            sb.append("<a class=\"h6\" href=\"addnote:\">添加</a></div>");
            sb.append("<div class=\"foldContent\">");
            sb.append("<p class=\"content\">");
            C0558ao c0558aoM823a = new C0233j(this.f1472h).m823a(this.f1458B);
            if (c0558aoM823a != null && c0558aoM823a.nb_id > 0) {
                sb.append("<div id=\"notediv\">").append(c0558aoM823a.nb_title).append("&nbsp;<a href=\"deletenote:").append(c0558aoM823a.nb_id).append("\">删除</a>").append("</div>");
            } else if (str4 == null || str4.length() <= 0) {
                sb.append("<div id=\"notediv\"></div>");
            } else {
                sb.append("<div id=\"notediv\">推荐：").append(str4).append("</div>");
            }
            sb.append("</p>");
            sb.append("</div>");
            sb.append("</li>");
            sb.append("<li class=\"clearfix\">");
            sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>词根分解</h5>");
            sb.append("<a class=\"h6\" href=\"etymatree:\">词源树</a></div>");
            sb.append("<div class=\"foldContent\">");
            sb.append("<p class=\"content\">");
            ArrayList<C0575o> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            sb.append("<div id=\"etyma_word\">");
            int iM1354a = this.f1465a.m761e().m1354a(this.f1458B.toLowerCase());
            if (iM1354a != -1) {
                String str5 = new String(this.f1465a.m761e().m1368f(iM1354a).getMeaning());
                this.f1465a.m761e().m1357a(iM1354a);
                arrayList2.addAll(C0495b.f1997q);
                int i4 = 0;
                while (true) {
                    int i5 = i4;
                    if (i5 < arrayList2.size()) {
                        C0575o c0575o = (C0575o) arrayList2.get(i5);
                        if (c0575o.getEtymaId() > 10000) {
                            int etymaId = c0575o.getEtymaId() - 12589;
                            c0575o.setWord(this.f1461E.m1314e(etymaId));
                            String str6 = new String(this.f1461E.m1316f(etymaId));
                            if (str6.endsWith("】") && (iLastIndexOf = str6.lastIndexOf("【")) > 0) {
                                str6 = str6.substring(0, iLastIndexOf);
                            }
                            if (str6.startsWith("英[") && (iIndexOf2 = str6.indexOf("]") + 1) > 0) {
                                str6 = str6.substring(iIndexOf2);
                            }
                            if (str6.startsWith("美[") && (iIndexOf = str6.indexOf("]") + 1) > 0) {
                                str6 = str6.substring(iIndexOf);
                            }
                            c0575o.setMeaning(str6.getBytes());
                            if (m1216a(c0575o.getWord(), arrayList) == -1) {
                                arrayList.add(c0575o);
                            }
                        } else {
                            arrayList.add(c0575o);
                        }
                        sb.append("&nbsp;");
                        if (this.f1488x != 2) {
                            sb.append("<a href=\"etyma:").append(c0575o.getEtymaId()).append("\">");
                        }
                        if (str5 == null || c0575o.getEtymaId() >= 10000) {
                            sb.append(new String(c0575o.getWord()));
                        } else {
                            String[] strArrSplit = str5.split("\\.");
                            int subpos = c0575o.getSubpos() - 11;
                            if (subpos < 0 || subpos >= strArrSplit.length) {
                                sb.append(new String(c0575o.getWord()));
                            } else if (c0575o.getType() == 1) {
                                sb.append("-").append(strArrSplit[subpos]);
                            } else {
                                sb.append(strArrSplit[subpos]).append("-");
                            }
                        }
                        if (this.f1488x != 2) {
                            sb.append("</a>");
                        }
                        sb.append("<br>");
                        sb.append("&nbsp;&nbsp;&nbsp;&nbsp;").append(new String(c0575o.getMeaning()));
                        sb.append("<br>");
                        i4 = i5 + 1;
                    }
                }
            }
            sb.append("</div>");
            sb.append("<div id=\"etyma_detail\" style=\"display:none;\">");
            for (C0575o c0575o2 : arrayList) {
                if (this.f1488x != 2) {
                    sb.append("<a href=\"etyma:").append(c0575o2.getEtymaId()).append("\">");
                }
                sb.append(new String(c0575o2.getWord()));
                if (this.f1488x != 2) {
                    sb.append("</a>");
                }
                sb.append("<br>");
                sb.append("&nbsp;&nbsp;&nbsp;&nbsp;").append(new String(c0575o2.getMeaning()));
                sb.append("<br>");
            }
            sb.append("</div>");
            if (arrayList2.size() != arrayList.size()) {
                sb.append("<div class=\"am-panel-bd\"><a href=\"javascript:changeetymatype()\" >切换</a>词根显示方式</div>");
            }
            sb.append("</p>");
            sb.append("</div>");
            sb.append("</li>");
            C0490n c0490nM768l = this.f1465a.m768l();
            if (c0490nM768l != null && (iA10 = c0490nM768l.m1338a(bArrM1314e)) >= 0) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>词源故事</h5>");
                sb.append("<a class=\"h6\" href=\"author:2\">钱磊</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                sb.append("<div class=\"div-en\" data-paragraph=\"1\">");
                try {
                    sb.append(new String(c0490nM768l.m1346c(iA10), "utf-8"));
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                sb.append("</div>");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0479c c0479cM766j = this.f1465a.m766j();
            if (c0479cM766j != null && (iA9 = c0479cM766j.m1338a(bArrM1314e)) >= 0) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>词源说明</h5>");
                sb.append("<a class=\"h6\" href=\"author:1\">童哥</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                sb.append("<div class=\"div-en\" data-paragraph=\"1\">");
                try {
                    sb.append(new String(c0479cM766j.m1346c(iA9), "utf-8"));
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                sb.append("</div>");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0489m c0489mM767k = this.f1465a.m767k();
            if (c0489mM767k != null && (iA8 = c0489mM767k.m1338a(bArrM1314e)) >= 0) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>摩西英语</h5>");
                sb.append("<a class=\"h6\" href=\"author:3\">摩西</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                sb.append("<div class=\"div-en\" data-paragraph=\"1\">");
                try {
                    sb.append(new String(c0489mM767k.m1346c(iA8), "utf-8"));
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                sb.append("</div>");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0483g c0483gM770n = this.f1465a.m770n();
            if (c0483gM770n != null && (iA7 = c0483gM770n.m1338a(bArrM1314e)) >= 0) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>英英释义</h5></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                sb.append("<div class=\"div-en\" data-paragraph=\"1\">");
                try {
                    sb.append(new String(c0483gM770n.m1346c(iA7), "utf-8"));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                sb.append("</div>");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0481e c0481eM775s = this.f1465a.m775s();
            if (c0481eM775s != null && (iA6 = c0481eM775s.m1338a(bArrM1314e)) >= 0) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>双语解释</h5>");
                sb.append("<a class=\"h6\" href=\"closediglossia:\">关闭</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                sb.append("<div class=\"div-en\" data-paragraph=\"1\">");
                try {
                    sb.append(new String(c0481eM775s.m1346c(iA6), "utf-8").replaceAll("#1", ConstantsUI.PREF_FILE_PATH).replaceAll("#4", "<FONT style=\"font-style:italic;color:#050505\">").replaceAll("#94", "</FONT>").replaceAll("#2", "&nbsp;&nbsp;&nbsp;&nbsp;●").replaceAll("#3", "&nbsp;&nbsp;&nbsp;&nbsp;<font color=#050580>").replaceAll("#93", "</FONT>"));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                sb.append("</div>");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0494r c0494rM765i = this.f1465a.m765i();
            if (c0494rM765i != null && (iA5 = c0494rM765i.m1338a(bArrM1314e)) >= 0) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>同义词</h5>");
                sb.append("<a class=\"h6\" href=\"closesynonym:\">关闭</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                try {
                    String str7 = new String(c0494rM765i.m1346c(iA5), "utf-8");
                    for (String str8 : str7.split(";")) {
                        String[] strArrSplit2 = str8.split(",");
                        for (int i6 = 0; i6 < strArrSplit2.length; i6++) {
                            sb.append("<a href=\"selectsynonym:").append(String.valueOf(str7) + FilePathGenerator.ANDROID_DIR_SEP + this.f1458B).append("\">");
                            sb.append(strArrSplit2[i6]);
                            sb.append("</a>");
                            if (i6 < strArrSplit2.length - 1) {
                                sb.append(" , ");
                            }
                        }
                        sb.append("; <br>");
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0484h c0484hM772p = this.f1465a.m772p();
            if (c0484hM772p != null && (iA4 = c0484hM772p.m1338a(bArrM1314e)) != -1) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>不拘一格背单词</h5>");
                sb.append("<a class=\"h6\" href=\"closeetymonline:\">关闭</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                boolean z = true;
                int i7 = iA4;
                while (true) {
                    try {
                        sb.append(new String(c0484hM772p.m1346c(i7), "utf-8").replaceAll("\r", "</br>"));
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                    i7 = z ? i7 + 1 : i7 - 1;
                    if (!c0484hM772p.m1340a(i7, bArrM1314e)) {
                        if (z) {
                            z = false;
                            i7 = iA4 - 1;
                            if (!c0484hM772p.m1340a(i7, bArrM1314e)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                sb.append("<br><br><font color=#050580>更多内容请点击[单词笔记]查看。</font>");
                sb.append("<br>");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0487k c0487kM764h = this.f1465a.m764h();
            if (c0487kM764h != null && (iA3 = c0487kM764h.m1338a(bArrM1314e)) != -1) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>考研词频</h5>");
                sb.append("<a class=\"h6\" href=\"closege:\">关闭</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                try {
                    sb.append(new String(c0487kM764h.m1346c(iA3), "utf-8").replaceAll("\r", "</br>"));
                    sb.append("<a href=\"gedetail:" + this.f1458B).append("\">详细...></a>");
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0477a c0477aM762f = this.f1465a.m762f();
            if (c0477aM762f != null && (iA2 = c0477aM762f.m1338a(bArrM1314e)) != -1) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>四级词频</h5>");
                sb.append("<a class=\"h6\" href=\"closecet4:\">关闭</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                try {
                    sb.append(new String(c0477aM762f.m1346c(iA2), "utf-8").replaceAll("\r", "</br>"));
                    sb.append("<a href=\"cet4detail:" + this.f1458B).append("\">详细...></a>");
                } catch (Exception e15) {
                    e15.printStackTrace();
                }
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            C0478b c0478bM763g = this.f1465a.m763g();
            if (c0478bM763g != null && (iA = c0478bM763g.m1338a(bArrM1314e)) != -1) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>六级词频</h5>");
                sb.append("<a class=\"h6\" href=\"closecet6:\">关闭</a></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                try {
                    sb.append(new String(c0478bM763g.m1346c(iA), "utf-8").replaceAll("\r", "</br>"));
                    sb.append("<a href=\"cet6detail:" + this.f1458B).append("\">详细...></a>");
                } catch (Exception e16) {
                    e16.printStackTrace();
                }
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            if (stringBuffer != null) {
                sb.append(stringBuffer);
            }
            if (((int) (Math.random() * 5.0d)) == 2) {
                sb.append("<li class=\"clearfix\">");
                sb.append("<div class=\"foldContentHeader\"><h5><b class=\"UI-ask\"></b>说明</h5></div>");
                sb.append("<div class=\"foldContent\">");
                sb.append("<p class=\"content\">");
                sb.append("欢迎搜索关注微信订阅号【高山词根】。");
                sb.append("</p>");
                sb.append("</div>");
                sb.append("</li>");
            }
            sb.append("</ul>");
            sb.append("</div>");
            sb.append("<div class=\"related2\"><a href=\"donor:\">赞助</a>  |  <a href=\"web:\">www.dicts.cn</a><br></div>");
            sb.append("</div>");
            sb.append("</body>");
            sb.append("</html>");
            this.f1479o.loadDataWithBaseURL(null, sb.toString(), "text/html", "utf-8", null);
            if (this.f1490z) {
                C0559ap c0559ap = new C0559ap();
                c0559ap.word = this.f1458B;
                String str9 = new String(bArrM1316f);
                int iIndexOf5 = str9.indexOf("<hr>");
                if (iIndexOf5 > 0) {
                    str9 = str9.substring(0, iIndexOf5);
                }
                c0559ap.meaning = str9;
                c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                C0234k c0234k = new C0234k(this.f1472h);
                if (c0234k.m827a(c0559ap.word) > 0) {
                    c0234k.m831b(c0559ap.word);
                }
                c0559ap.f0id = c0234k.m826a(c0559ap);
                this.f1465a.m758b().f2067f.add(0, c0559ap);
                this.f1490z = false;
            }
            m1208k();
            this.f1459C = String.valueOf(str3) + str + this.f1459C;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x011f  */
    /* JADX INFO: renamed from: a */
    private void m1179a(int i) {
        String str;
        String str2;
        String[] strArrSplit = null;
        try {
            if (i != 1) {
                C0214b.m717a(this.f1472h).m722a(this.f1472h, "http://a.app.qq.com/o/simple.jsp?pkgname=com.ghosun.dict", new String[]{"原来单词可以这样记！", "词根词缀记忆字典-查询单词记忆法的字典"}, (Bitmap) null, new String[]{"词根词缀记忆字典－查询单词记忆法的字典", "词根词缀记忆字典"}, (String) null);
                return;
            }
            switch (new Random().nextInt(4)) {
                case 0:
                    str = "单词[" + this.f1458B + "]原来可以这样记";
                    break;
                case 1:
                    str = "今日单词：" + this.f1458B;
                    break;
                case 2:
                    str = "刷朋友圈，背单词：" + this.f1458B;
                    break;
                default:
                    str = "单词天天背：" + this.f1458B;
                    break;
            }
            this.f1487w = C0214b.m717a(this.f1472h);
            int i2 = this.f1457A + 1;
            String str3 = "http://www.dicts.cn/index1.html?" + this.f1458B + "---" + (i2 / 10000) + "---" + (i2 / 1000) + "---" + C0203d.m662a(("20161212@gwd123123" + i2).getBytes());
            C0488l c0488lM777u = this.f1465a.m777u();
            int iA = c0488lM777u.m1338a(this.f1458B.getBytes());
            if (iA >= 0) {
                try {
                    byte[] bArrC = c0488lM777u.m1346c(iA);
                    if (bArrC == null || (str2 = new String(bArrC, "utf-8")) == null || str2.length() <= 0) {
                        strArrSplit = null;
                    } else {
                        strArrSplit = str2.split(",");
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            } else {
                strArrSplit = null;
            }
            String str4 = (strArrSplit == null || strArrSplit.length <= 0) ? null : "http://pic.dicts.cn" + strArrSplit[0];
            this.f1487w.m721a(this.f1472h, str3, str, str4 != null ? Bitmap.createScaledBitmap(m1177a(str4), 100, 100, true) : null, "词根词缀记忆字典", (String) null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m1182a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[Util.BYTE_OF_KB];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1183b() {
        if (this.f1465a.m765i() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭同义词？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0409gd(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭同义词？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0410ge(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0411gf(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1186b(String str) {
        AsyncTaskC0401fw asyncTaskC0401fw = new AsyncTaskC0401fw(this, this.f1472h, false);
        asyncTaskC0401fw.m708a("nb_id", str);
        asyncTaskC0401fw.f565i = "http://dict.dicts.cn/dict/service/Dict/DeleteNote.svc";
        asyncTaskC0401fw.m710a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m1187c() {
        if (this.f1465a.m764h() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭考研词频？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0374ew(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭考研词频？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0375ex(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0376ey(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m1190c(String str) {
        String str2;
        String str3;
        try {
            str2 = "http://pic.dicts.cn/etymonytree/" + C0203d.m662a(("20181019gwd" + str).getBytes()) + ".png";
        } catch (Exception e) {
            e.printStackTrace();
            str2 = null;
        }
        if (str2 == null) {
            return;
        }
        try {
            str3 = String.valueOf(MyApplication.f550f) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
        } catch (Exception e2) {
            e2.printStackTrace();
            str3 = null;
        }
        if (str3 != null) {
            AsyncTaskC0403fy asyncTaskC0403fy = new AsyncTaskC0403fy(this, this.f1472h, false, str);
            asyncTaskC0403fy.f560d = false;
            asyncTaskC0403fy.f563g = this.f1469e;
            asyncTaskC0403fy.f561e = false;
            asyncTaskC0403fy.f562f = true;
            asyncTaskC0403fy.f567k = str3;
            asyncTaskC0403fy.f565i = str2;
            asyncTaskC0403fy.m712a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m1191d() {
        if (this.f1465a.m764h() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭四级词频？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0377ez(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭四级词频？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0379fa(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0380fb(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    /* JADX INFO: renamed from: d */
    public void m1194d(String str) throws Throwable {
        Exception e = null;
        Throwable th = null;
        FileInputStream fileInputStream;
        byte[] bArrM705a = null;
        int iA = this.f1462F.m1338a(str.getBytes());
        if (iA < 0) {
            return;
        }
        try {
            String[] strArrSplit = new String(this.f1462F.m1346c(iA), "utf-8").split(",");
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
                        AsyncTaskC0404fz asyncTaskC0404fz = new AsyncTaskC0404fz(this, this.f1472h, false, str);
                        asyncTaskC0404fz.f560d = false;
                        asyncTaskC0404fz.f563g = this.f1471g;
                        asyncTaskC0404fz.f561e = false;
                        asyncTaskC0404fz.f562f = true;
                        asyncTaskC0404fz.f567k = str3;
                        asyncTaskC0404fz.f565i = str2;
                        asyncTaskC0404fz.m712a(true);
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
                    m1218b(bArrM705a, this.f1471g, str);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m1195e() {
        if (this.f1465a.m764h() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭六级词频？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0381fc(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭六级词频？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0382fd(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0383fe(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m1197f() {
        if (this.f1465a.m766j() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭词源说明？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0384ff(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭词源说明？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0386fh(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0387fi(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m1199g() {
        if (this.f1465a.m776t() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭词源网？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0388fj(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭词源网？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0389fk(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0390fl(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m1201h() {
        if (this.f1465a.m772p() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭不拘一格背单词？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0391fm(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭不拘一格背单词？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0392fn(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0393fo(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m1203i() {
        if (this.f1465a.m773q() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭经典例句库？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0394fp(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭经典例句库？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0395fq(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0397fs(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m1206j() {
        if (this.f1465a.m775s() != null) {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭双语解释？").setMessage("关闭后可以在设置中重新打开！").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0398ft(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1472h).setTitle("确定关闭双语解释？").setPositiveButton("不再提示", new DialogInterfaceOnClickListenerC0399fu(this)).setNeutralButton("加载", new DialogInterfaceOnClickListenerC0400fv(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m1208k() {
        AsyncTaskC0402fx asyncTaskC0402fx = new AsyncTaskC0402fx(this, this.f1472h, false, new C0237n(this.f1472h));
        asyncTaskC0402fx.m708a("wordId", String.valueOf(this.f1457A));
        asyncTaskC0402fx.m708a("word", this.f1458B);
        if (MyApplication.f617n.gu_id > 0) {
            asyncTaskC0402fx.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        }
        asyncTaskC0402fx.m708a("platform", "3");
        try {
            asyncTaskC0402fx.m708a("app_version", C0217a.m727a((Activity) this));
        } catch (Exception e) {
            asyncTaskC0402fx.m708a("app_version", "0.0.0");
        }
        asyncTaskC0402fx.f565i = "http://dict.dicts.cn/dict/service/Dict/GetBooksCountByWord.svc";
        asyncTaskC0402fx.m710a();
    }

    /* JADX INFO: renamed from: a */
    int m1216a(byte[] bArr, List list) {
        int iIndexOf;
        int iIndexOf2;
        int iLastIndexOf;
        int iM1354a = this.f1465a.m761e().m1354a(new String(bArr));
        if (iM1354a == -1) {
            return -1;
        }
        String str = new String(this.f1465a.m761e().m1368f(iM1354a).getMeaning());
        this.f1465a.m761e().m1357a(iM1354a);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C0495b.f1997q);
        for (int i = 0; i < arrayList.size(); i++) {
            C0575o c0575o = (C0575o) arrayList.get(i);
            if (c0575o.getEtymaId() > 10000) {
                int etymaId = c0575o.getEtymaId() - 12589;
                c0575o.setWord(this.f1461E.m1314e(etymaId));
                String str2 = new String(this.f1461E.m1316f(etymaId));
                if (str2.endsWith("】") && (iLastIndexOf = str2.lastIndexOf("【")) > 0) {
                    str2 = str2.substring(0, iLastIndexOf);
                }
                if (str2.startsWith("英[") && (iIndexOf2 = str2.indexOf("]") + 1) > 0) {
                    str2 = str2.substring(iIndexOf2);
                }
                if (str2.startsWith("美[") && (iIndexOf = str2.indexOf("]") + 1) > 0) {
                    str2 = str2.substring(iIndexOf);
                }
                c0575o.setMeaning(str2.getBytes());
                if (m1216a(c0575o.getWord(), list) == -1) {
                    list.add(c0575o);
                }
            } else {
                if (str != null && c0575o.getEtymaId() < 10000) {
                    String[] strArrSplit = str.split("\\.");
                    int subpos = c0575o.getSubpos() - 11;
                    if (subpos >= 0 && subpos < strArrSplit.length) {
                        c0575o.setWord((c0575o.getType() == 1 ? "-" + strArrSplit[subpos] : String.valueOf(strArrSplit[subpos]) + "-").getBytes());
                    }
                }
                list.add(c0575o);
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public void m1217a(byte[] bArr, String str, String str2) {
        if (bArr == null) {
            return;
        }
        this.f1468d = new StringBuffer().append("data:image/png;base64,").append(Base64.encodeToString(bArr, 2)).toString();
        if (C0204e.m665a(this.f1469e, str)) {
            this.f1479o.loadUrl("javascript:setimageetymony('" + this.f1468d + "')");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1218b(byte[] bArr, String str, String str2) {
        if (bArr == null) {
            return;
        }
        this.f1470f = new StringBuffer().append("data:image/png;base64,").append(Base64.encodeToString(bArr, 2)).toString();
        if (C0204e.m665a(this.f1471g, str)) {
            this.f1479o.loadUrl("javascript:setimage('" + this.f1470f + "')");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIndexOf;
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                Intent intent = new Intent(this.f1472h, (Class<?>) WordNoteActivity.class);
                intent.putExtra("wordId", this.f1457A + 1);
                intent.putExtra("word", this.f1458B);
                startActivity(intent);
                break;
            case R.id.button2 /* 2131099741 */:
                Intent intent2 = new Intent(this.f1472h, (Class<?>) WordInBookSectionActivity.class);
                intent2.putExtra("wordId", this.f1457A);
                intent2.putExtra("word", this.f1458B);
                startActivity(intent2);
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.btFontPlus /* 2131099807 */:
                int i = MyApplication.f546b.getInt("HTML_FONT_SIZE", 3);
                if (i != 5) {
                    int i2 = i + 1;
                    MyApplication.f546b.edit().putInt("HTML_FONT_SIZE", i2 <= 5 ? i2 : 5).commit();
                    m1178a();
                }
                break;
            case R.id.btFontMinus /* 2131099808 */:
                int i3 = MyApplication.f546b.getInt("HTML_FONT_SIZE", 3);
                if (i3 != 1) {
                    int i4 = i3 - 1;
                    if (i4 < 1) {
                        i4 = 1;
                    }
                    MyApplication.f546b.edit().putInt("HTML_FONT_SIZE", i4).commit();
                    m1178a();
                }
                break;
            case R.id.buttonp /* 2131099811 */:
                this.f1489y--;
                m1178a();
                break;
            case R.id.buttonn /* 2131099812 */:
                this.f1489y++;
                m1178a();
                break;
            case R.id.titlebar_word /* 2131099813 */:
                if (this.f1458B != null) {
                    C0236m c0236m = new C0236m(this.f1472h);
                    if (c0236m.m862a(this.f1458B) <= 0) {
                        C0559ap c0559ap = new C0559ap();
                        c0559ap.word = this.f1458B;
                        String str = ConstantsUI.PREF_FILE_PATH;
                        if (this.f1459C != null && (iIndexOf = (str = new String(this.f1459C)).indexOf("<hr>")) > 0) {
                            str = str.substring(0, iIndexOf);
                        }
                        c0559ap.meaning = str;
                        c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                        if (this.f1465a.m758b().f2064a == 0) {
                            c0559ap.group_id = this.f1465a.m758b().f2065b == -1 ? 0 : this.f1465a.m758b().f2065b;
                        } else {
                            c0559ap.group_id = 0;
                        }
                        c0236m.m861a(c0559ap);
                        this.f1465a.m758b().f2066e.add(0, c0559ap);
                        int i5 = Integer.parseInt(this.f1465a.m760d().m1303a(c0559ap.word)[2]);
                        C0235l c0235l = new C0235l(this.f1472h);
                        if (c0235l.m834a(MyApplication.f617n.gu_id, i5) <= 0) {
                            C0556am c0556am = new C0556am();
                            c0556am.user_id = MyApplication.f617n.gu_id;
                            c0556am.word_pos = i5;
                            c0556am.remember_times = 0;
                            long jM660b = new C0201b().m660b();
                            c0556am.next_date = 0L;
                            c0556am.rem_date = jM660b;
                            c0556am.err_date = jM660b;
                            c0556am.wc_status = 2;
                            c0556am.t_count = 1;
                            c0556am.r_count = 0;
                            c0556am.e_count = 1;
                            c0235l.m839a(c0556am);
                        }
                        this.f1478n.setImageResource(R.drawable.new_add_word1);
                        Toast.makeText(this.f1472h, "已加入生词本", 0).show();
                    } else {
                        c0236m.m868b(this.f1458B);
                        for (int size = this.f1465a.m758b().f2066e.size() - 1; size >= 0; size--) {
                            if (((C0559ap) this.f1465a.m758b().f2066e.get(size)).word.equals(this.f1458B)) {
                                this.f1465a.m758b().f2066e.remove(size);
                            }
                        }
                        this.f1478n.setImageResource(R.drawable.new_add_word);
                        Toast.makeText(this.f1472h, "已删除单词" + this.f1458B, 0).show();
                    }
                }
                break;
            case R.id.titlebar_sound /* 2131099814 */:
                if (this.f1458B != null) {
                    String lowerCase = this.f1458B.substring(0, 1).toLowerCase();
                    String str2 = "http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + this.f1458B + ".mp3";
                    try {
                        this.f1486v = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.f1486v = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (C0204e.m666a(this.f1486v)) {
                        Toast.makeText(getBaseContext(), "未知错误", 0).show();
                    } else {
                        boolean zExists = new File(this.f1486v).exists();
                        if (!zExists) {
                            str2 = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + this.f1458B + ".mp3";
                            try {
                                this.f1486v = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                this.f1486v = ConstantsUI.PREF_FILE_PATH;
                            }
                            if (C0204e.m666a(this.f1486v)) {
                                Toast.makeText(getBaseContext(), "未知错误", 0).show();
                            } else {
                                zExists = new File(this.f1486v).exists();
                            }
                        }
                        if (zExists) {
                            if (this.f1466b == null) {
                                this.f1466b = new MediaPlayer();
                            } else {
                                this.f1466b.reset();
                            }
                            try {
                                FileInputStream fileInputStream = new FileInputStream(this.f1486v);
                                this.f1466b.setDataSource(fileInputStream.getFD());
                                fileInputStream.close();
                                this.f1466b.prepare();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            this.f1466b.start();
                        } else if (C0217a.m728a(this.f1472h)) {
                            AsyncTaskC0408gc asyncTaskC0408gc = new AsyncTaskC0408gc(this, this.f1472h, false);
                            asyncTaskC0408gc.f560d = false;
                            asyncTaskC0408gc.f561e = false;
                            asyncTaskC0408gc.f562f = true;
                            asyncTaskC0408gc.f567k = this.f1486v;
                            asyncTaskC0408gc.f565i = str2;
                            asyncTaskC0408gc.m710a();
                        } else {
                            Toast.makeText(getBaseContext(), "无法连接到语音服务器.", 0).show();
                        }
                    }
                }
                break;
            case R.id.titlebar_right /* 2131099909 */:
                m1179a(1);
                break;
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"JavascriptInterface"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.f1489y = extras.getInt("wordId");
        this.f1490z = extras.getBoolean("insertIntoDao", false);
        this.f1488x = extras.getInt("meaningType");
        if (this.f1488x == 6) {
            this.f1460D = extras.getIntegerArrayList("src_list");
        }
        this.f1465a = (MyApplication) getApplicationContext();
        this.f1472h = this;
        this.f1461E = this.f1465a.m760d();
        setContentView(R.layout.activity_wordmeaning);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1473i = (LinearLayout) findViewById(R.id.background);
        this.f1473i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1474j = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1474j.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1475k = (TextView) findViewById(R.id.titlebar_center);
        this.f1475k.setVisibility(0);
        this.f1476l = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1476l.setVisibility(0);
        this.f1476l.setOnClickListener(this);
        this.f1477m = (ImageButton) findViewById(R.id.titlebar_sound);
        this.f1477m.setImageResource(R.drawable.new_sound);
        this.f1477m.setVisibility(0);
        this.f1477m.setOnClickListener(this);
        this.f1478n = (ImageButton) findViewById(R.id.titlebar_word);
        this.f1478n.setVisibility(0);
        this.f1478n.setOnClickListener(this);
        this.f1484t = (Button) findViewById(R.id.btFontPlus);
        this.f1485u = (Button) findViewById(R.id.btFontMinus);
        this.f1484t.setOnClickListener(this);
        this.f1485u.setOnClickListener(this);
        this.f1484t.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1485u.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1462F = myApplication.m777u();
        this.f1479o = (WebView) findViewById(R.id.wordMeaning);
        this.f1479o.getSettings().setDefaultTextEncodingName("utf-8");
        this.f1479o.getSettings().setJavaScriptEnabled(true);
        this.f1479o.setLayerType(2, null);
        this.f1479o.setWebViewClient(this.f1463G);
        this.f1479o.setWebChromeClient(this.f1464H);
        this.f1479o.addJavascriptInterface(this, "ghosun_click");
        if (getResources().getDisplayMetrics().densityDpi > 320) {
            this.f1479o.getSettings().setTextSize(WebSettings.TextSize.SMALLER);
        }
        this.f1480p = (Button) findViewById(R.id.button1);
        this.f1481q = (Button) findViewById(R.id.button2);
        this.f1480p.setOnClickListener(this);
        this.f1481q.setOnClickListener(this);
        this.f1482r = (Button) findViewById(R.id.buttonp);
        this.f1482r.setOnClickListener(this);
        this.f1483s = (Button) findViewById(R.id.buttonn);
        this.f1483s.setOnClickListener(this);
        this.f1474j.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1480p.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1481q.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1482r.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1483s.setBackgroundResource(myApplication.m759c().f2041d);
        if (MyApplication.f617n.gu_id <= 0 || MyApplication.f617n.gu_type != 1) {
            int i = MyApplication.f546b.getInt("come_in_times", 0);
            if (i > 0 && (i == 100 || i % 500 == 0)) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.f1472h);
                builder.setCancelable(true);
                builder.setTitle("提示");
                builder.setMessage("        您好，词根词缀记忆字典APP从开发到现在已经走过五个年头，目前收入寥寥无几，全靠我的情怀做支撑！如果您有能力希望能给一些赞助。已赞助用户可通过微信咨询去掉本提示的方法。");
                builder.setPositiveButton("现在就去", new DialogInterfaceOnClickListenerC0396fr(this));
                builder.setNegativeButton("以后再说", (DialogInterface.OnClickListener) null);
                builder.show();
            }
            MyApplication.f546b.edit().putInt("come_in_times", i + 1).commit();
        }
        this.f1467c = true;
        if (MyApplication.f546b.getLong("ETYMA_USED_DAYS_DATE", 0L) <= 0) {
            MyApplication.f546b.edit().putLong("ETYMA_USED_DAYS_DATE", new C0201b().m656a((int) (2.0d + (Math.random() * 5.0d))).m660b()).commit();
        }
        this.f1479o.setOnLongClickListener(new ViewOnLongClickListenerC0406ga(this));
        this.f1479o.setWebChromeClient(new C0407gb(this));
        ((LinearLayout) findViewById(R.id.bkTool)).setBackgroundResource(myApplication.m759c().f2041d);
        if (myApplication.m759c().m1385b()) {
            this.f1479o.setBackgroundColor(0);
            this.f1479o.setLayerType(1, null);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f1466b != null) {
            this.f1466b.release();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        int iIndexOf;
        super.onResume();
        if (this.f1467c) {
            m1178a();
            if (MyApplication.f546b.getInt("AUTO_ADD_WORD", 2) == 1) {
                if (this.f1458B == null) {
                    return;
                }
                C0236m c0236m = new C0236m(this.f1472h);
                if (c0236m.m862a(this.f1458B) <= 0) {
                    C0559ap c0559ap = new C0559ap();
                    c0559ap.word = this.f1458B;
                    String str = ConstantsUI.PREF_FILE_PATH;
                    if (this.f1459C != null && (iIndexOf = (str = new String(this.f1459C)).indexOf("<hr>")) > 0) {
                        str = str.substring(0, iIndexOf);
                    }
                    c0559ap.meaning = str;
                    c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                    if (this.f1465a.m758b().f2064a == 0) {
                        c0559ap.group_id = this.f1465a.m758b().f2065b == -1 ? 0 : this.f1465a.m758b().f2065b;
                    } else {
                        c0559ap.group_id = 0;
                    }
                    c0236m.m861a(c0559ap);
                    this.f1465a.m758b().f2066e.add(0, c0559ap);
                    int i = Integer.parseInt(this.f1465a.m760d().m1303a(c0559ap.word)[2]);
                    C0235l c0235l = new C0235l(this.f1472h);
                    if (c0235l.m834a(MyApplication.f617n.gu_id, i) <= 0) {
                        C0556am c0556am = new C0556am();
                        c0556am.user_id = MyApplication.f617n.gu_id;
                        c0556am.word_pos = i;
                        c0556am.remember_times = 0;
                        long jM660b = new C0201b().m660b();
                        c0556am.next_date = 0L;
                        c0556am.rem_date = jM660b;
                        c0556am.err_date = jM660b;
                        c0556am.wc_status = 2;
                        c0556am.t_count = 1;
                        c0556am.r_count = 0;
                        c0556am.e_count = 1;
                        c0235l.m839a(c0556am);
                    }
                }
            }
            if (this.f1458B != null) {
                if (new C0236m(this.f1472h).m862a(this.f1458B) > 0) {
                    this.f1478n.setImageResource(R.drawable.new_add_word1);
                } else {
                    this.f1478n.setImageResource(R.drawable.new_add_word);
                }
            }
            this.f1467c = false;
        }
        C0557an c0557anM872a = new C0237n(this.f1472h).m872a(this.f1458B);
        if (c0557anM872a != null) {
            this.f1480p.setText("(");
            this.f1480p.append(String.valueOf(c0557anM872a.note_count));
            this.f1480p.append(")");
            this.f1481q.setText("(");
            this.f1481q.append(String.valueOf(c0557anM872a.book_count));
            this.f1481q.append(")");
        }
    }

    @JavascriptInterface
    public void showTrunslateDialog(String str, String str2) {
        DialogC0240a dialogC0240a = new DialogC0240a(this);
        dialogC0240a.f1570c = str;
        dialogC0240a.f1569b = -1;
        dialogC0240a.show();
    }
}
