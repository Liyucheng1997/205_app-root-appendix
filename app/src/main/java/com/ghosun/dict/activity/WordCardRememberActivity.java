package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.android.ui.InterfaceC0221c;
import com.android.ui.ObservableScrollView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p025b.C0472z;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p027d.p028a.C0491o;
import com.ghosun.dict.p027d.p028a.C0492p;
import com.ghosun.dict.p027d.p028a.C0493q;
import com.ghosun.dict.p031f.C0551ah;
import com.ghosun.dict.p031f.C0556am;
import com.ghosun.dict.p031f.C0575o;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WordCardRememberActivity extends Activity implements View.OnClickListener, InterfaceC0221c {

    /* JADX INFO: renamed from: A */
    private ImageButton f1267A;

    /* JADX INFO: renamed from: B */
    private ImageButton f1268B;

    /* JADX INFO: renamed from: C */
    private Button f1269C;

    /* JADX INFO: renamed from: D */
    private Button f1270D;

    /* JADX INFO: renamed from: E */
    private Button f1271E;

    /* JADX INFO: renamed from: F */
    private ProgressBar f1272F;

    /* JADX INFO: renamed from: G */
    private TextView f1273G;

    /* JADX INFO: renamed from: H */
    private List f1274H;

    /* JADX INFO: renamed from: I */
    private C0476a f1275I;

    /* JADX INFO: renamed from: J */
    private C0495b f1276J;

    /* JADX INFO: renamed from: K */
    private C0492p f1277K;

    /* JADX INFO: renamed from: L */
    private C0493q f1278L;

    /* JADX INFO: renamed from: M */
    private C0235l f1279M;

    /* JADX INFO: renamed from: U */
    String f1287U;

    /* JADX INFO: renamed from: a */
    public MyApplication f1288a;

    /* JADX INFO: renamed from: b */
    int f1289b;

    /* JADX INFO: renamed from: c */
    C0556am f1290c;

    /* JADX INFO: renamed from: d */
    String f1291d;

    /* JADX INFO: renamed from: j */
    Context f1297j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f1298k;

    /* JADX INFO: renamed from: l */
    private RelativeLayout f1299l;

    /* JADX INFO: renamed from: m */
    private TextView f1300m;

    /* JADX INFO: renamed from: n */
    private ImageButton f1301n;

    /* JADX INFO: renamed from: o */
    private ImageButton f1302o;

    /* JADX INFO: renamed from: p */
    private TextView f1303p;

    /* JADX INFO: renamed from: q */
    private TextView f1304q;

    /* JADX INFO: renamed from: r */
    TextView f1305r;

    /* JADX INFO: renamed from: s */
    TextView f1306s;

    /* JADX INFO: renamed from: t */
    TextView f1307t;

    /* JADX INFO: renamed from: u */
    TextView f1308u;

    /* JADX INFO: renamed from: v */
    private int f1309v;

    /* JADX INFO: renamed from: w */
    private View f1310w;

    /* JADX INFO: renamed from: x */
    private RelativeLayout f1311x;

    /* JADX INFO: renamed from: y */
    ObservableScrollView f1312y;

    /* JADX INFO: renamed from: z */
    private ImageButton f1313z;

    /* JADX INFO: renamed from: N */
    private Random f1280N = new Random();

    /* JADX INFO: renamed from: e */
    int f1292e = Color.rgb(0, 128, 77);

    /* JADX INFO: renamed from: O */
    int f1281O = 0;

    /* JADX INFO: renamed from: P */
    int f1282P = 0;

    /* JADX INFO: renamed from: Q */
    int f1283Q = 0;

    /* JADX INFO: renamed from: R */
    int f1284R = 0;

    /* JADX INFO: renamed from: S */
    int f1285S = 0;

    /* JADX INFO: renamed from: T */
    private int f1286T = 0;

    /* JADX INFO: renamed from: f */
    ViewTreeObserver.OnGlobalLayoutListener f1293f = new ViewTreeObserverOnGlobalLayoutListenerC0344dt(this);

    /* JADX INFO: renamed from: g */
    ViewTreeObserver.OnGlobalLayoutListener f1294g = new ViewTreeObserverOnGlobalLayoutListenerC0345du(this);

    /* JADX INFO: renamed from: h */
    ViewTreeObserver.OnGlobalLayoutListener f1295h = new ViewTreeObserverOnGlobalLayoutListenerC0346dv(this);

    /* JADX INFO: renamed from: i */
    MediaPlayer f1296i = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1117a() {
        if (this.f1281O == -1 || this.f1283Q == -1 || this.f1282P == -1 || this.f1284R == -1) {
            return;
        }
        this.f1308u.setVisibility(8);
        int iM726a = this.f1281O + this.f1282P + C0217a.m726a(this.f1297j, 1.0f);
        int i = this.f1284R - (this.f1283Q + iM726a);
        this.f1286T = ((-i) - this.f1283Q) + this.f1285S;
        if (i > 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f1307t.getLayoutParams();
            layoutParams.height = i + this.f1282P;
            this.f1307t.setLayoutParams(layoutParams);
        } else if (this.f1283Q == 0) {
            this.f1308u.setVisibility(8);
        } else if (this.f1284R - iM726a < 0) {
            this.f1308u.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1118a(int i) {
        String str = null;
        boolean z;
        int iA;
        String str2;
        int iIndexOf;
        int iIndexOf2;
        int iLastIndexOf;
        int iA2;
        String str3;
        Exception e;
        Exception exc;
        if (i >= this.f1274H.size()) {
            Toast.makeText(this.f1297j, "恭喜您，完成今天的目标了！", 0).show();
            finish();
            return;
        }
        this.f1312y.scrollTo(0, 0);
        this.f1289b = i;
        this.f1290c = (C0556am) this.f1274H.get(i);
        if (this.f1290c.e_count <= 0 || this.f1290c.today_ecount > 0) {
            this.f1270D.setText("模糊");
            this.f1270D.setTextColor(-1);
        } else {
            this.f1270D.setText("斩");
            this.f1270D.setTextColor(-65536);
        }
        this.f1291d = this.f1290c.wc_word;
        this.f1290c.word_pos = this.f1288a.m760d().m1308c(this.f1291d.getBytes());
        this.f1303p.setText(this.f1291d);
        this.f1304q.setText(this.f1290c.wc_phone);
        this.f1282P = -1;
        this.f1283Q = -1;
        this.f1281O = -1;
        this.f1305r.setVisibility(4);
        this.f1306s.setVisibility(4);
        this.f1307t.setVisibility(4);
        this.f1310w.setVisibility(4);
        this.f1305r.setText(this.f1290c.wc_meaning);
        this.f1305r.getViewTreeObserver().addOnGlobalLayoutListener(this.f1293f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f1307t.getLayoutParams();
        layoutParams.height = -2;
        this.f1307t.setLayoutParams(layoutParams);
        byte[] bArrM1314e = this.f1275I.m1314e(this.f1290c.word_pos);
        this.f1307t.setText(ConstantsUI.PREF_FILE_PATH);
        if (bArrM1314e != null) {
            Boolean bool = false;
            if (this.f1278L == null || (iA2 = this.f1278L.m1338a(bArrM1314e)) < 0) {
                str = null;
            } else {
                try {
                    String strReplaceAll = new String(this.f1278L.m1346c(iA2), "utf-8").replaceAll("\r", "</br>");
                    C0472z c0472z = new C0472z();
                    try {
                        c0472z.m1285a(strReplaceAll);
                        String str4 = c0472z.f1912b;
                        try {
                            if (c0472z.f1913c == null || c0472z.f1913c.size() <= 0) {
                                bool = true;
                                str = str4;
                            } else {
                                this.f1307t.setText(ConstantsUI.PREF_FILE_PATH);
                                for (int i2 = 0; i2 < c0472z.f1913c.size(); i2++) {
                                    C0551ah c0551ah = (C0551ah) c0472z.f1913c.get(i2);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c0551ah.f2188e);
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f1292e), c0551ah.f2191s, c0551ah.f2191s + c0551ah.f2189l, 33);
                                    this.f1307t.append(spannableStringBuilder);
                                    this.f1307t.append(SpecilApiUtil.LINE_SEP);
                                    if (c0551ah.f2192sc >= 0) {
                                        String strSubstring = c0551ah.f2187c.substring(0, c0551ah.f2192sc);
                                        String strSubstring2 = c0551ah.f2187c.substring(c0551ah.f2192sc, c0551ah.f2192sc + c0551ah.f2190lc);
                                        String strSubstring3 = c0551ah.f2187c.substring(c0551ah.f2190lc + c0551ah.f2192sc);
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strSubstring);
                                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(-7829368), 0, strSubstring.length(), 33);
                                        this.f1307t.append(spannableStringBuilder2);
                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strSubstring2);
                                        spannableStringBuilder3.setSpan(new ForegroundColorSpan(this.f1292e), 0, strSubstring2.length(), 33);
                                        this.f1307t.append(spannableStringBuilder3);
                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(strSubstring3);
                                        spannableStringBuilder4.setSpan(new ForegroundColorSpan(-7829368), 0, strSubstring3.length(), 33);
                                        this.f1307t.append(spannableStringBuilder4);
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c0551ah.f2187c);
                                        spannableStringBuilder5.setSpan(new ForegroundColorSpan(-7829368), 0, c0551ah.f2187c.length(), 33);
                                        this.f1307t.append(spannableStringBuilder5);
                                    }
                                    this.f1307t.append("\n\n");
                                }
                                bool = true;
                                str = str4;
                            }
                        } catch (RuntimeException e2) {
                            str3 = str4;
                            e = e2;
                            e.printStackTrace();
                            str = str3;
                            bool = true;
                        } catch (Exception e3) {
                            str3 = str4;
                            exc = e3;
                            try {
                                exc.printStackTrace();
                                str = str3;
                                bool = true;
                            } catch (RuntimeException e4) {
                                e = e4;
                                e.printStackTrace();
                                str = str3;
                                bool = true;
                            }
                        }
                    } catch (Exception e5) {
                        str3 = null;
                        exc = e5;
                    }
                } catch (UnsupportedEncodingException e6) {
                    str3 = null;
                    e = e6;
                }
            }
            if (!bool.booleanValue()) {
                if (this.f1277K != null) {
                    int iA3 = this.f1277K.m1338a(bArrM1314e);
                    if (iA3 >= 0) {
                        try {
                            String strReplaceAll2 = new String(this.f1277K.m1346c(iA3), "utf-8").replaceAll("\r", "</br>");
                            C0472z c0472z2 = new C0472z();
                            try {
                                c0472z2.m1285a(strReplaceAll2);
                                str = c0472z2.f1912b;
                                if (c0472z2.f1913c != null && c0472z2.f1913c.size() > 0) {
                                    this.f1307t.setText(ConstantsUI.PREF_FILE_PATH);
                                    for (int i3 = 0; i3 < c0472z2.f1913c.size(); i3++) {
                                        C0551ah c0551ah2 = (C0551ah) c0472z2.f1913c.get(i3);
                                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(c0551ah2.f2188e);
                                        spannableStringBuilder6.setSpan(new ForegroundColorSpan(this.f1292e), c0551ah2.f2191s, c0551ah2.f2191s + c0551ah2.f2189l, 33);
                                        this.f1307t.append(spannableStringBuilder6);
                                        this.f1307t.append(SpecilApiUtil.LINE_SEP);
                                        if (c0551ah2.f2192sc >= 0) {
                                            String strSubstring4 = c0551ah2.f2187c.substring(0, c0551ah2.f2192sc);
                                            String strSubstring5 = c0551ah2.f2187c.substring(c0551ah2.f2192sc, c0551ah2.f2192sc + c0551ah2.f2190lc);
                                            String strSubstring6 = c0551ah2.f2187c.substring(c0551ah2.f2190lc + c0551ah2.f2192sc);
                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(strSubstring4);
                                            spannableStringBuilder7.setSpan(new ForegroundColorSpan(-7829368), 0, strSubstring4.length(), 33);
                                            this.f1307t.append(spannableStringBuilder7);
                                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(strSubstring5);
                                            spannableStringBuilder8.setSpan(new ForegroundColorSpan(this.f1292e), 0, strSubstring5.length(), 33);
                                            this.f1307t.append(spannableStringBuilder8);
                                            SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder(strSubstring6);
                                            spannableStringBuilder9.setSpan(new ForegroundColorSpan(-7829368), 0, strSubstring6.length(), 33);
                                            this.f1307t.append(spannableStringBuilder9);
                                        } else {
                                            SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder(c0551ah2.f2187c);
                                            spannableStringBuilder10.setSpan(new ForegroundColorSpan(-7829368), 0, c0551ah2.f2187c.length(), 33);
                                            this.f1307t.append(spannableStringBuilder10);
                                        }
                                        this.f1307t.append("\n\n");
                                    }
                                }
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                        } catch (UnsupportedEncodingException e8) {
                            e8.printStackTrace();
                        }
                    }
                } else {
                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder("请在[设置-加载离线字典库]中加载经典例句库。");
                    spannableStringBuilder11.setSpan(new ForegroundColorSpan(-65536), 0, "请在[设置-加载离线字典库]中加载经典例句库。".length(), 33);
                    this.f1307t.append(spannableStringBuilder11);
                }
            }
        } else {
            str = null;
        }
        this.f1307t.getViewTreeObserver().addOnGlobalLayoutListener(this.f1294g);
        boolean z2 = false;
        this.f1306s.setText(ConstantsUI.PREF_FILE_PATH);
        int iM1354a = this.f1276J.m1354a(this.f1291d.toLowerCase());
        boolean z3 = iM1354a >= 0;
        if (z3) {
            this.f1308u.setText("词根分解:");
            z2 = z3;
        }
        if (z3) {
            this.f1306s.append("词根分解:\n");
            this.f1276J.m1357a(iM1354a);
            int i4 = 0;
            while (true) {
                int i5 = i4;
                if (i5 >= C0495b.f1997q.size()) {
                    break;
                }
                C0575o c0575o = (C0575o) C0495b.f1997q.get(i5);
                if (c0575o.getEtymaId() > 10000) {
                    int etymaId = c0575o.getEtymaId() - 12589;
                    c0575o.setWord(this.f1275I.m1314e(etymaId));
                    String str5 = new String(this.f1275I.m1316f(etymaId));
                    if (str5.endsWith("】") && (iLastIndexOf = str5.lastIndexOf("【")) > 0) {
                        str5 = str5.substring(0, iLastIndexOf);
                    }
                    if (str5.startsWith("英[") && (iIndexOf2 = str5.indexOf("]") + 1) > 0) {
                        str5 = str5.substring(iIndexOf2);
                    }
                    if (str5.startsWith("美[") && (iIndexOf = str5.indexOf("]") + 1) > 0) {
                        str5 = str5.substring(iIndexOf);
                    }
                    c0575o.setMeaning(str5.getBytes());
                }
                String str6 = new String(c0575o.getWord());
                this.f1306s.append("  ");
                SpannableString spannableString = new SpannableString(str6);
                spannableString.setSpan(new C0350dz(this, c0575o), 0, str6.length(), 33);
                this.f1306s.setHighlightColor(0);
                this.f1306s.append(spannableString);
                this.f1306s.setMovementMethod(LinkMovementMethod.getInstance());
                this.f1306s.append(SpecilApiUtil.LINE_SEP);
                this.f1306s.append("    ");
                this.f1306s.append(Html.fromHtml(new String(c0575o.getMeaning())));
                this.f1306s.append(SpecilApiUtil.LINE_SEP);
                i4 = i5 + 1;
            }
        }
        String str7 = null;
        C0491o c0491oM771o = this.f1288a.m771o();
        if (c0491oM771o != null && (iA = c0491oM771o.m1338a(bArrM1314e)) >= 0) {
            try {
                str2 = new String(c0491oM771o.m1346c(iA), "utf-8");
            } catch (UnsupportedEncodingException e9) {
                e9.printStackTrace();
                str2 = ConstantsUI.PREF_FILE_PATH;
            }
            String strReplaceAll3 = str2.replaceAll("\r", "</br>");
            C0472z c0472z3 = new C0472z();
            try {
                c0472z3.m1285a(strReplaceAll3);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            str7 = c0472z3.f1911a;
        }
        boolean z4 = !C0204e.m666a(str7);
        if (z2 || !z4) {
            z = z2;
        } else {
            this.f1308u.setText("说明:");
            z = z4;
        }
        if (z4) {
            if (this.f1306s.getText().length() > 0) {
                this.f1306s.append("\n\n");
            }
            this.f1306s.append("说明:\n");
            this.f1306s.append("  ");
            this.f1306s.append(str7);
        }
        boolean z5 = !C0204e.m666a(str);
        if (!z && z5) {
            this.f1308u.setText("相关单词:");
            z = z5;
        }
        if (z5) {
            if (this.f1306s.getText().length() > 0) {
                this.f1306s.append("\n\n\n");
            }
            this.f1306s.append("相关单词:\n");
            this.f1306s.append("  ");
            String[] strArrSplit = str.split(",");
            for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                if (i6 != 0) {
                    this.f1306s.append(", ");
                }
                String str8 = strArrSplit[i6];
                SpannableString spannableString2 = new SpannableString(str8);
                spannableString2.setSpan(new C0352ea(this, str8), 0, strArrSplit[i6].length(), 33);
                this.f1306s.setHighlightColor(0);
                this.f1306s.append(spannableString2);
                this.f1306s.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        if (z) {
            this.f1306s.getViewTreeObserver().addOnGlobalLayoutListener(this.f1295h);
        } else {
            this.f1283Q = 0;
            m1117a();
            this.f1306s.setVisibility(8);
        }
        this.f1273G.setText(String.valueOf(i + 1) + FilePathGenerator.ANDROID_DIR_SEP + this.f1274H.size());
        this.f1272F.setProgress(i);
        if (MyApplication.f546b.getInt("AUTO_WORD_SOUND", 1) == 1) {
            m1120a(this.f1291d);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m1120a(String str) {
        if (str != null) {
            String lowerCase = str.substring(0, 1).toLowerCase();
            String str2 = "http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
            try {
                this.f1287U = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                this.f1287U = ConstantsUI.PREF_FILE_PATH;
            }
            if (C0204e.m666a(this.f1287U)) {
                Toast.makeText(getBaseContext(), "未知错误", 0).show();
            } else {
                boolean zExists = new File(this.f1287U).exists();
                if (!zExists) {
                    str2 = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
                    try {
                        this.f1287U = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.f1287U = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (C0204e.m666a(this.f1287U)) {
                        Toast.makeText(getBaseContext(), "未知错误", 0).show();
                    } else {
                        zExists = new File(this.f1287U).exists();
                    }
                }
                if (zExists) {
                    if (this.f1296i == null) {
                        this.f1296i = new MediaPlayer();
                    } else {
                        this.f1296i.reset();
                    }
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f1287U);
                        this.f1296i.setDataSource(fileInputStream.getFD());
                        fileInputStream.close();
                        this.f1296i.prepare();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    this.f1296i.start();
                } else if (C0217a.m728a(this.f1297j)) {
                    AsyncTaskC0353eb asyncTaskC0353eb = new AsyncTaskC0353eb(this, this.f1297j, false);
                    asyncTaskC0353eb.f560d = false;
                    asyncTaskC0353eb.f561e = false;
                    asyncTaskC0353eb.f562f = true;
                    asyncTaskC0353eb.f567k = this.f1287U;
                    asyncTaskC0353eb.f565i = str2;
                    asyncTaskC0353eb.m710a();
                } else {
                    Toast.makeText(getBaseContext(), "无法连接到语音服务器.", 0).show();
                }
            }
        }
    }

    @Override // com.android.ui.InterfaceC0221c
    /* JADX INFO: renamed from: a */
    public void mo750a(ObservableScrollView observableScrollView, int i, int i2, int i3, int i4) {
        if (this.f1286T <= i2) {
            this.f1308u.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                m1120a(this.f1291d);
                break;
            case R.id.textView7 /* 2131099736 */:
                this.f1312y.post(new RunnableC0349dy(this));
                break;
            case R.id.button2 /* 2131099741 */:
                Intent intent = new Intent(this.f1297j, (Class<?>) WordMeaning.class);
                intent.putExtra("wordId", this.f1290c.word_pos);
                intent.putExtra("insertIntoDao", false);
                intent.putExtra("meaningType", 5);
                startActivity(intent);
                break;
            case R.id.button4 /* 2131099742 */:
                if (this.f1309v != 0) {
                    this.f1309v = 0;
                    long jM660b = new C0201b().m660b();
                    this.f1290c.today_rcount++;
                    this.f1290c.r_count++;
                    this.f1290c.t_count++;
                    this.f1290c.rem_date = jM660b;
                    if (this.f1290c.today_rcount <= this.f1290c.today_ecount) {
                        int iNextInt = this.f1280N.nextInt(14) + 1 + this.f1289b;
                        this.f1274H.remove(this.f1290c);
                        if (iNextInt > this.f1274H.size()) {
                            iNextInt = this.f1274H.size();
                        }
                        this.f1274H.add(iNextInt, this.f1290c);
                        this.f1279M.m844b(this.f1290c);
                        m1118a(this.f1289b);
                    } else {
                        float f = 1.0f;
                        if (this.f1290c.today_ecount <= 0) {
                            this.f1290c.remember_times++;
                        } else if (this.f1290c.remember_times >= 4) {
                            this.f1290c.remember_times = 1;
                        } else {
                            this.f1290c.remember_times = 0;
                            f = 0.5f;
                        }
                        if (this.f1290c.remember_times == 1) {
                            f = 1.0f;
                        } else if (this.f1290c.remember_times == 2 || this.f1290c.remember_times == 3) {
                            f = 2.0f;
                        } else if (this.f1290c.remember_times == 4 || this.f1290c.remember_times == 5) {
                            f = 3.0f;
                        } else if (this.f1290c.remember_times == 6) {
                            f = 4.0f;
                        } else if (f != 0.5f) {
                            f = 5.0f;
                        }
                        this.f1290c.next_date = (long) ((f * 8.64E7f) + jM660b);
                        this.f1290c.wc_status = 1;
                        this.f1279M.m844b(this.f1290c);
                        m1118a(this.f1289b + 1);
                    }
                    this.f1270D.setVisibility(0);
                    this.f1271E.setVisibility(0);
                } else {
                    this.f1309v = 1;
                    this.f1305r.setVisibility(0);
                    this.f1307t.setVisibility(0);
                    this.f1310w.setVisibility(0);
                    if (this.f1306s.getVisibility() == 4) {
                        this.f1306s.setVisibility(0);
                    }
                    if (this.f1308u.getVisibility() == 4) {
                        this.f1308u.setVisibility(0);
                    }
                    this.f1270D.setVisibility(4);
                    this.f1271E.setVisibility(4);
                }
                break;
            case R.id.button3 /* 2131099743 */:
                Intent intent2 = new Intent(this.f1297j, (Class<?>) WordNoteActivity.class);
                intent2.putExtra("wordId", this.f1290c.word_pos + 1);
                intent2.putExtra("word", this.f1291d);
                startActivity(intent2);
                break;
            case R.id.button5 /* 2131099745 */:
                if ("斩".equals(this.f1270D.getText())) {
                    this.f1290c.remember_times = 10;
                    this.f1290c.wc_status = 1;
                    this.f1279M.m844b(this.f1290c);
                    m1118a(this.f1289b + 1);
                } else if (this.f1309v != 0) {
                    this.f1309v = 0;
                    this.f1290c.today_ecount++;
                    this.f1290c.e_count++;
                    this.f1290c.t_count++;
                    long jM660b2 = new C0201b().m660b();
                    this.f1290c.rem_date = jM660b2;
                    this.f1290c.err_date = jM660b2;
                    int iNextInt2 = this.f1280N.nextInt(10) + 1 + this.f1289b;
                    this.f1274H.remove(this.f1290c);
                    if (iNextInt2 > this.f1274H.size()) {
                        iNextInt2 = this.f1274H.size();
                    }
                    this.f1274H.add(iNextInt2, this.f1290c);
                    this.f1279M.m844b(this.f1290c);
                    m1118a(this.f1289b);
                    this.f1269C.setVisibility(0);
                    this.f1271E.setVisibility(0);
                } else {
                    this.f1309v = 1;
                    this.f1305r.setVisibility(0);
                    this.f1307t.setVisibility(0);
                    this.f1310w.setVisibility(0);
                    if (this.f1306s.getVisibility() == 4) {
                        this.f1306s.setVisibility(0);
                    }
                    if (this.f1308u.getVisibility() == 4) {
                        this.f1308u.setVisibility(0);
                    }
                    this.f1269C.setVisibility(4);
                    this.f1271E.setVisibility(4);
                }
                break;
            case R.id.button6 /* 2131099761 */:
                if (this.f1309v != 0) {
                    this.f1309v = 0;
                    this.f1290c.today_ecount += 2;
                    this.f1290c.e_count++;
                    this.f1290c.t_count++;
                    long jM660b3 = new C0201b().m660b();
                    this.f1290c.rem_date = jM660b3;
                    this.f1290c.err_date = jM660b3;
                    int iNextInt3 = this.f1280N.nextInt(10) + 1 + this.f1289b;
                    this.f1274H.remove(this.f1290c);
                    if (iNextInt3 > this.f1274H.size()) {
                        iNextInt3 = this.f1274H.size();
                    }
                    this.f1274H.add(iNextInt3, this.f1290c);
                    this.f1279M.m844b(this.f1290c);
                    m1118a(this.f1289b);
                    this.f1269C.setVisibility(0);
                    this.f1270D.setVisibility(0);
                } else {
                    this.f1309v = 1;
                    this.f1305r.setVisibility(0);
                    this.f1307t.setVisibility(0);
                    this.f1310w.setVisibility(0);
                    if (this.f1306s.getVisibility() == 4) {
                        this.f1306s.setVisibility(0);
                    }
                    if (this.f1308u.getVisibility() == 4) {
                        this.f1308u.setVisibility(0);
                    }
                    this.f1269C.setVisibility(4);
                    this.f1270D.setVisibility(4);
                }
                break;
            case R.id.RelativeLayout /* 2131099788 */:
                this.f1305r.setVisibility(0);
                this.f1307t.setVisibility(0);
                this.f1310w.setVisibility(0);
                if (this.f1306s.getVisibility() == 4) {
                    this.f1306s.setVisibility(0);
                }
                if (this.f1308u.getVisibility() == 4) {
                    this.f1308u.setVisibility(0);
                }
                this.f1309v = 1;
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                Intent intent3 = new Intent(this.f1297j, (Class<?>) UpSuggestionActivity.class);
                intent3.putExtra("type", 2);
                intent3.putExtra("word", this.f1291d);
                startActivity(intent3);
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (MyApplication.f617n.gu_id <= 0) {
            finish();
            return;
        }
        this.f1288a = (MyApplication) getApplication();
        this.f1297j = this;
        this.f1279M = new C0235l(this.f1297j);
        this.f1274H = this.f1279M.m841b(MyApplication.f617n.gu_id, new C0201b().m660b());
        if (this.f1274H.size() <= 0) {
            finish();
            return;
        }
        this.f1275I = this.f1288a.m760d();
        this.f1276J = this.f1288a.m761e();
        this.f1277K = this.f1288a.m773q();
        this.f1278L = this.f1288a.m774r();
        setContentView(R.layout.activity_wordcardremember);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1298k = (LinearLayout) findViewById(R.id.background);
        this.f1298k.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1299l = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1299l.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1300m = (TextView) findViewById(R.id.titlebar_center);
        this.f1300m.setText("背单词");
        this.f1300m.setVisibility(0);
        this.f1301n = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1301n.setVisibility(0);
        this.f1301n.setOnClickListener(this);
        this.f1302o = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1302o.setImageResource(R.drawable.mail);
        this.f1302o.setVisibility(8);
        this.f1302o.setOnClickListener(this);
        this.f1303p = (TextView) findViewById(R.id.textView1);
        this.f1304q = (TextView) findViewById(R.id.textView2);
        this.f1305r = (TextView) findViewById(R.id.textView4);
        this.f1307t = (TextView) findViewById(R.id.textView6);
        this.f1306s = (TextView) findViewById(R.id.textView5);
        this.f1308u = (TextView) findViewById(R.id.textView7);
        this.f1308u.setOnClickListener(this);
        this.f1308u.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0347dw(this));
        this.f1310w = findViewById(R.id.View);
        this.f1311x = (RelativeLayout) findViewById(R.id.RelativeLayout);
        this.f1311x.setOnClickListener(this);
        this.f1312y = (ObservableScrollView) findViewById(R.id.scrollView1);
        this.f1312y.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0348dx(this));
        this.f1312y.setScrollViewListener(this);
        this.f1313z = (ImageButton) findViewById(R.id.button1);
        this.f1313z.setOnClickListener(this);
        this.f1267A = (ImageButton) findViewById(R.id.button2);
        this.f1267A.setOnClickListener(this);
        this.f1268B = (ImageButton) findViewById(R.id.button3);
        this.f1268B.setOnClickListener(this);
        this.f1269C = (Button) findViewById(R.id.button4);
        this.f1269C.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1269C.setOnClickListener(this);
        this.f1270D = (Button) findViewById(R.id.button5);
        this.f1270D.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1270D.setOnClickListener(this);
        this.f1271E = (Button) findViewById(R.id.button6);
        this.f1271E.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1271E.setOnClickListener(this);
        this.f1272F = (ProgressBar) findViewById(R.id.progressBar1);
        this.f1273G = (TextView) findViewById(R.id.TextView3);
        this.f1272F.setMax(this.f1274H.size() - 1);
        m1118a(0);
        if (myApplication.m759c().m1385b()) {
            this.f1303p.setTextColor(-3355444);
            this.f1304q.setTextColor(-7829368);
            this.f1305r.setTextColor(-3355444);
            this.f1306s.setTextColor(-3355444);
            this.f1306s.setBackgroundColor(-12303292);
            this.f1307t.setTextColor(-3355444);
            ((LinearLayout) findViewById(R.id.bkProgress)).setBackgroundColor(-16777216);
            ((FrameLayout) findViewById(R.id.bkSentence)).setBackgroundResource(R.color.selectedbackground);
        }
    }
}
