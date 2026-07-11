package com.ghosun.ecreader.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p023a.C0226c;
import com.ghosun.dict.p023a.C0229f;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0566f;
import com.ghosun.dict.p031f.C0581u;
import com.ghosun.ecreader.p032a.C0587a;
import com.ghosun.ecreader.p032a.C0589c;
import com.ghosun.ecreader.p033b.DialogC0603a;
import com.ghosun.ecreader.p035d.C0613a;
import com.ghosun.ecreader.p035d.C0616d;
import com.tencent.p037mm.sdk.platformtools.LVBuffer;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"WrongCall"})
public class ReadAvtivity extends Activity implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: A */
    private SeekBar f2314A;

    /* JADX INFO: renamed from: B */
    private SeekBar f2315B;

    /* JADX INFO: renamed from: C */
    private TextView f2316C;

    /* JADX INFO: renamed from: D */
    private SeekBar f2317D;

    /* JADX INFO: renamed from: E */
    private TextView f2318E;

    /* JADX INFO: renamed from: F */
    private TextView f2319F;

    /* JADX INFO: renamed from: G */
    private ImageButton f2320G;

    /* JADX INFO: renamed from: H */
    private ImageButton f2321H;

    /* JADX INFO: renamed from: J */
    private TextView f2323J;

    /* JADX INFO: renamed from: K */
    private TextView f2324K;

    /* JADX INFO: renamed from: L */
    private TextView f2325L;

    /* JADX INFO: renamed from: a */
    public MyApplication f2327a;

    /* JADX INFO: renamed from: c */
    Context f2329c;

    /* JADX INFO: renamed from: d */
    private Window f2330d;

    /* JADX INFO: renamed from: e */
    private WindowManager.LayoutParams f2331e;

    /* JADX INFO: renamed from: f */
    C0587a f2332f;

    /* JADX INFO: renamed from: g */
    private FrameLayout f2333g;

    /* JADX INFO: renamed from: h */
    C0589c f2334h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f2335i;

    /* JADX INFO: renamed from: j */
    TextView f2336j;

    /* JADX INFO: renamed from: k */
    private ImageButton f2337k;

    /* JADX INFO: renamed from: l */
    private ImageButton f2338l;

    /* JADX INFO: renamed from: m */
    private int f2339m;

    /* JADX INFO: renamed from: q */
    private PopupWindow f2343q;

    /* JADX INFO: renamed from: s */
    ImageButton f2345s;

    /* JADX INFO: renamed from: x */
    private TableLayout f2350x;

    /* JADX INFO: renamed from: y */
    private LinearLayout f2351y;

    /* JADX INFO: renamed from: z */
    private LinearLayout f2352z;

    /* JADX INFO: renamed from: n */
    private boolean f2340n = false;

    /* JADX INFO: renamed from: o */
    private int[] f2341o = new int[2];

    /* JADX INFO: renamed from: p */
    private int[] f2342p = new int[2];

    /* JADX INFO: renamed from: r */
    private boolean f2344r = false;

    /* JADX INFO: renamed from: t */
    private int[] f2346t = new int[2];

    /* JADX INFO: renamed from: u */
    int f2347u = 0;

    /* JADX INFO: renamed from: v */
    int f2348v = 0;

    /* JADX INFO: renamed from: w */
    private final int f2349w = 1;

    /* JADX INFO: renamed from: b */
    public final Handler f2328b = new HandlerC0592c(this);

    /* JADX INFO: renamed from: I */
    private DialogC0603a f2322I = null;

    /* JADX INFO: renamed from: M */
    private long f2326M = 0;

    /* JADX INFO: renamed from: a */
    private void m1455a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f2326M < 1000) {
            return;
        }
        Toast.makeText(this.f2329c, str, 0).show();
        this.f2326M = jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: b */
    private void m1457b() {
        this.f2330d.clearFlags(LVBuffer.MAX_STRING_LENGTH);
        if (this.f2343q != null) {
            this.f2343q.dismiss();
        }
        this.f2344r = false;
    }

    /* JADX INFO: renamed from: c */
    private void m1459c() {
        float f = this.f2327a.f628l.f2479d / 10.0f;
        this.f2331e.screenBrightness = f >= 0.01f ? f : 0.01f;
        this.f2330d.setAttributes(this.f2331e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m1462d() {
        C0229f c0229f = new C0229f(this.f2329c);
        this.f2332f.f2274t = c0229f.m808a(this.f2327a.f629m.f0id, this.f2327a.f629m.readedChapter);
        c0229f.close();
        C0226c c0226c = new C0226c(this.f2329c);
        this.f2332f.f2273s = c0226c.m792a(this.f2327a.f629m.f0id, this.f2327a.f629m.readedChapter);
        c0226c.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public String m1464e() {
        float f = ((this.f2332f.f2269o >= this.f2332f.f2266l.eLenght ? this.f2332f.f2269o : this.f2332f.f2268n) * 1.0f) / this.f2332f.f2266l.eLenght;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("第");
        stringBuffer.append(this.f2332f.f2265k.readedChapter + 1);
        stringBuffer.append("章 ");
        stringBuffer.append(new DecimalFormat("#0.0").format(f * 100.0f));
        stringBuffer.append("% ");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m1468a() {
        if (this.f2343q == null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.pop_menu, (ViewGroup) null);
            this.f2343q = new PopupWindow(viewInflate, -1, -1);
            this.f2352z = (LinearLayout) viewInflate.findViewById(R.id.LinearLayoutPop);
            this.f2350x = (TableLayout) viewInflate.findViewById(R.id.TableLayout);
            this.f2351y = (LinearLayout) viewInflate.findViewById(R.id.LinearLayoutmarks);
            viewInflate.findViewById(R.id.bookBtncontents).setOnClickListener(this);
            this.f2323J = (TextView) viewInflate.findViewById(R.id.bookBtntran);
            this.f2323J.setOnClickListener(this);
            this.f2324K = (TextView) viewInflate.findViewById(R.id.bookBtnturn);
            this.f2324K.setOnClickListener(this);
            this.f2325L = (TextView) viewInflate.findViewById(R.id.bookBtnshake);
            this.f2325L.setOnClickListener(this);
            this.f2352z.setOnClickListener(this);
            this.f2317D = (SeekBar) viewInflate.findViewById(R.id.seekBar4);
            this.f2318E = (TextView) viewInflate.findViewById(R.id.markEdit4);
            this.f2317D.setOnSeekBarChangeListener(this);
            this.f2315B = (SeekBar) viewInflate.findViewById(R.id.seekBar1);
            this.f2316C = (TextView) viewInflate.findViewById(R.id.TextViewPoptextsize);
            this.f2315B.setOnSeekBarChangeListener(this);
            this.f2314A = (SeekBar) viewInflate.findViewById(R.id.seekBar2);
            this.f2314A.setOnSeekBarChangeListener(this);
            this.f2319F = (TextView) viewInflate.findViewById(R.id.bookBtn3);
            this.f2319F.setOnClickListener(this);
            this.f2320G = (ImageButton) viewInflate.findViewById(R.id.imageBtn3_1);
            this.f2321H = (ImageButton) viewInflate.findViewById(R.id.imageBtn3_2);
            this.f2320G.setOnClickListener(this);
            this.f2321H.setOnClickListener(this);
        }
        float fM1441h = (float) ((((double) (this.f2332f.f2269o >= this.f2332f.m1441h() ? this.f2332f.f2269o : this.f2332f.f2268n)) * 1.0d) / ((double) this.f2332f.m1441h()));
        DecimalFormat decimalFormat = new DecimalFormat("000");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(decimalFormat.format(fM1441h * 100.0f));
        stringBuffer.append("%");
        this.f2318E.setText(stringBuffer.toString());
        this.f2317D.setOnSeekBarChangeListener(null);
        this.f2317D.setProgress(Integer.parseInt(decimalFormat.format(fM1441h * 100.0f)));
        this.f2317D.setOnSeekBarChangeListener(this);
        this.f2314A.setProgress(this.f2327a.f628l.f2479d);
        this.f2316C.setText(String.valueOf(this.f2327a.f628l.f2478c));
        this.f2315B.setProgress(this.f2327a.f628l.f2478c - 15);
        this.f2330d.addFlags(LVBuffer.MAX_STRING_LENGTH);
        this.f2350x.setVisibility(0);
        this.f2351y.setVisibility(8);
        this.f2343q.showAtLocation(this.f2334h, 80, 0, 0);
        this.f2323J.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(this.f2327a.f628l.f2480e ? R.drawable.modelview : R.drawable.modeltra), (Drawable) null, (Drawable) null);
        this.f2323J.setText(this.f2327a.f628l.f2480e ? "阅读" : "翻译");
        this.f2325L.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(R.drawable.cihui), (Drawable) null, (Drawable) null);
        this.f2344r = true;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (1 == i && -1 == i2) {
            try {
                this.f2332f.m1427a(this.f2327a.f629m.readedPosition);
                m1462d();
                this.f2332f.m1433c();
                this.f2332f.m1428a(this.f2334h.getBitmaps());
                this.f2334h.setBitmaps(false);
                this.f2334h.m1445a();
                this.f2334h.postInvalidate();
                this.f2336j.setText(m1464e());
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                finish();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.toleft /* 2131099833 */:
                if (!this.f2344r) {
                    if (this.f2332f.m1438e()) {
                        this.f2327a.f629m.readedChapter--;
                        if (this.f2327a.f629m.readedChapter < 0) {
                            m1455a("已是首页");
                            this.f2327a.f629m.readedChapter++;
                            break;
                        } else {
                            try {
                                this.f2332f.m1427a(this.f2327a.f629m.getReadChapterVo().eLenght);
                                m1462d();
                                this.f2332f.m1438e();
                            } catch (Exception e) {
                                e.printStackTrace();
                                Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                                finish();
                                return;
                            }
                        }
                    }
                    this.f2332f.m1428a(this.f2334h.getBitmaps());
                    this.f2334h.setBitmaps(true);
                    this.f2334h.m1445a();
                    this.f2334h.m1446a(true);
                    this.f2336j.setText(m1464e());
                } else {
                    m1457b();
                }
                break;
            case R.id.mid /* 2131099834 */:
                if (!this.f2344r) {
                    m1468a();
                } else {
                    m1457b();
                }
                break;
            case R.id.toright /* 2131099835 */:
                if (!this.f2344r) {
                    if (this.f2332f.m1436d()) {
                        this.f2327a.f629m.readedChapter++;
                        if (this.f2327a.f629m.chapterCount <= this.f2327a.f629m.readedChapter) {
                            m1455a("已是末页");
                            break;
                        } else {
                            try {
                                this.f2332f.m1427a(0);
                                m1462d();
                                this.f2332f.m1436d();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                                finish();
                                return;
                            }
                        }
                    }
                    this.f2332f.m1428a(this.f2334h.getBitmaps());
                    this.f2334h.setBitmaps(true);
                    this.f2334h.m1445a();
                    this.f2334h.m1446a(false);
                    this.f2336j.setText(m1464e());
                } else {
                    m1457b();
                }
                break;
            case R.id.imageBtn3_1 /* 2131099861 */:
                this.f2334h.setBitmaps(false);
                C0581u c0581u = new C0581u();
                c0581u.bookId = this.f2327a.f629m.f0id;
                c0581u.readedChapter = this.f2327a.f629m.readedChapter;
                c0581u.readedPosition = this.f2332f.f2268n;
                c0581u.lineText = this.f2332f.m1442i();
                c0581u.markTime = new SimpleDateFormat("yyyy-MM-dd HH:mm ss").format(new Date());
                this.f2347u = new C0229f(this.f2329c).m806a(c0581u);
                this.f2332f.f2274t.add(c0581u);
                this.f2348v = this.f2332f.f2274t.size() - 1;
                this.f2345s.setVisibility(0);
                m1457b();
                break;
            case R.id.imageBtn3_2 /* 2131099862 */:
                C0229f c0229f = new C0229f(this.f2329c);
                List listM807a = c0229f.m807a();
                c0229f.close();
                if (listM807a.size() > 0) {
                    m1457b();
                    this.f2322I = new DialogC0603a(this, listM807a, this.f2328b);
                    this.f2322I.show();
                } else {
                    Toast.makeText(this, "您还没有书签", 0).show();
                }
                break;
            case R.id.LinearLayoutPop /* 2131099888 */:
                m1457b();
                break;
            case R.id.bookBtn3 /* 2131099895 */:
                this.f2350x.setVisibility(8);
                this.f2351y.setVisibility(0);
                break;
            case R.id.bookBtncontents /* 2131099896 */:
                m1457b();
                startActivityForResult(new Intent(this.f2329c, (Class<?>) ContentsActivity.class), 1);
                break;
            case R.id.bookBtntran /* 2131099897 */:
                m1457b();
                this.f2334h.postInvalidate();
                this.f2327a.f628l.m1522a(this.f2327a.f628l.f2480e ? false : true);
                this.f2334h.f2283b = this.f2327a.f628l.f2480e;
                Toast.makeText(this.f2329c, this.f2327a.f628l.f2480e ? "翻译模式" : "阅读模式", 0).show();
                break;
            case R.id.bookBtnturn /* 2131099898 */:
                if (this.f2334h.f2282a != 0) {
                    this.f2334h.f2282a = 0;
                    Toast.makeText(this.f2329c, "无翻页效果", 0).show();
                } else {
                    this.f2334h.f2282a = 1;
                    Toast.makeText(this.f2329c, "横翻页效果", 0).show();
                }
                break;
            case R.id.bookBtnshake /* 2131099899 */:
                m1457b();
                Intent intent = new Intent(this.f2329c, (Class<?>) SpecialWordActivity.class);
                intent.setFlags(67108864);
                intent.putExtra("File", this.f2327a.f629m.path);
                intent.putExtra("pos", ((C0566f) this.f2327a.f629m.chapterList.get(this.f2327a.f629m.chapterCount - 1)).cEnd);
                startActivity(intent);
                break;
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"WrongCall"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2329c = this;
        int intExtra = getIntent().getIntExtra("BookVoId", -1);
        if (intExtra < 0) {
            Toast.makeText(this.f2329c, "无法打开电子书", 0).show();
            finish();
            return;
        }
        this.f2327a = (MyApplication) getApplication();
        if (this.f2327a.f629m == null || this.f2327a.f629m.f0id != intExtra) {
            C0224a c0224a = new C0224a(this.f2329c);
            C0564d c0564dM787c = c0224a.m787c(intExtra);
            c0224a.close();
            if (c0564dM787c == null) {
                Toast.makeText(this.f2329c, "无法打开电子书", 0).show();
                finish();
                return;
            }
            this.f2327a.f629m = c0564dM787c;
        }
        if (!this.f2327a.f629m.file.exists()) {
            C0224a c0224a2 = new C0224a(this.f2329c);
            c0224a2.m785b(this.f2327a.f629m.f0id);
            c0224a2.close();
            Toast.makeText(this.f2329c, "无法打开电子书", 0).show();
            finish();
            return;
        }
        if (!C0613a.m1514a(this.f2327a.f629m)) {
            Toast.makeText(this.f2329c, "无法打开电子书", 0).show();
            finish();
            return;
        }
        this.f2330d = getWindow();
        this.f2331e = this.f2330d.getAttributes();
        m1459c();
        requestWindowFeature(1);
        this.f2330d.setFlags(Util.BYTE_OF_KB, Util.BYTE_OF_KB);
        int iM726a = C0217a.m726a(this.f2329c, 24.0f) + getResources().getDrawable(R.drawable.to_right).getMinimumHeight();
        this.f2339m = MyApplication.f545a.heightPixels - iM726a;
        this.f2341o[0] = MyApplication.f545a.widthPixels / 3;
        this.f2341o[1] = this.f2341o[0] * 2;
        this.f2342p[0] = this.f2339m / 3;
        this.f2342p[1] = this.f2342p[0] * 2;
        setContentView(R.layout.activity_read);
        this.f2333g = (FrameLayout) findViewById(R.id.FrameLayoutRead);
        this.f2345s = (ImageButton) findViewById(R.id.imageButtonMark);
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) this.f2345s.getLayoutParams();
        layoutParams.x = this.f2327a.f628l.f2481f.x;
        layoutParams.y = this.f2327a.f628l.f2481f.y;
        this.f2345s.setLayoutParams(layoutParams);
        this.f2345s.setOnTouchListener(this);
        this.f2332f = C0587a.m1425a(MyApplication.f545a.widthPixels, this.f2339m, this.f2328b);
        this.f2332f.m1429a(this.f2327a.f629m);
        this.f2334h = new C0589c(this, MyApplication.f545a.widthPixels, this.f2339m);
        this.f2334h.f2284c = this.f2328b;
        this.f2334h.setOnTouchListener(this);
        this.f2334h.f2283b = this.f2327a.f628l.f2480e;
        this.f2335i = (LinearLayout) LayoutInflater.from(this.f2329c).inflate(R.layout.layout_bottom, (ViewGroup) null);
        this.f2336j = (TextView) this.f2335i.findViewById(R.id.mid);
        this.f2337k = (ImageButton) this.f2335i.findViewById(R.id.toleft);
        this.f2338l = (ImageButton) this.f2335i.findViewById(R.id.toright);
        this.f2337k.setOnClickListener(this);
        this.f2338l.setOnClickListener(this);
        this.f2336j.setOnClickListener(this);
        Resources resources = getResources();
        if (this.f2327a.m759c().m1385b()) {
            this.f2332f.f2256b = BitmapFactory.decodeResource(resources, R.drawable.read_book_dark_bg);
            this.f2332f.f2255a.setColor(C0616d.f2476a);
            this.f2333g.setBackgroundResource(R.drawable.read_book_dark_bg);
            this.f2335i.setBackgroundResource(R.color.bottom1);
            this.f2336j.setTextColor(C0616d.f2476a);
            this.f2337k.setBackgroundResource(R.drawable.toleft1);
            this.f2338l.setBackgroundResource(R.drawable.toright1);
        } else {
            this.f2332f.f2256b = BitmapFactory.decodeResource(resources, R.drawable.read_book_light_bg);
            this.f2332f.f2255a.setColor(C0616d.f2477b);
            this.f2333g.setBackgroundResource(R.drawable.read_book_light_bg);
            this.f2335i.setBackgroundResource(R.color.touming);
            this.f2336j.setTextColor(C0616d.f2477b);
            this.f2337k.setBackgroundResource(R.drawable.toleft);
            this.f2338l.setBackgroundResource(R.drawable.toright);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, this.f2339m);
        layoutParams2.gravity = 49;
        this.f2334h.setLayoutParams(layoutParams2);
        this.f2333g.addView(this.f2334h, 0);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, iM726a);
        layoutParams3.gravity = 81;
        this.f2335i.setLayoutParams(layoutParams3);
        this.f2333g.addView(this.f2335i, 1);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.f2327a.f629m = null;
        try {
            if (this.f2334h != null) {
                this.f2334h.m1449b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f2334h = null;
        try {
            if (this.f2332f != null) {
                this.f2332f.m1443j();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f2332f = null;
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    @SuppressLint({"WrongCall"})
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (i) {
            case 4:
                if (this.f2344r) {
                    m1457b();
                } else {
                    finish();
                }
                return true;
            case 24:
                if (this.f2344r) {
                    m1457b();
                } else if (this.f2332f.m1438e()) {
                    this.f2327a.f629m.readedChapter--;
                    if (this.f2327a.f629m.readedChapter < 0) {
                        m1455a("已是首页");
                        this.f2327a.f629m.readedChapter++;
                    } else {
                        try {
                            this.f2332f.m1427a(this.f2327a.f629m.getReadChapterVo().eLenght);
                            m1462d();
                            this.f2332f.m1438e();
                            this.f2332f.m1428a(this.f2334h.getBitmaps());
                            this.f2334h.setBitmaps(true);
                            this.f2334h.m1445a();
                            this.f2334h.m1446a(true);
                            this.f2336j.setText(m1464e());
                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                            finish();
                        }
                    }
                } else {
                    this.f2332f.m1428a(this.f2334h.getBitmaps());
                    this.f2334h.setBitmaps(true);
                    this.f2334h.m1445a();
                    this.f2334h.m1446a(true);
                    this.f2336j.setText(m1464e());
                }
                return true;
            case 25:
                if (this.f2344r) {
                    m1457b();
                } else if (this.f2332f.m1436d()) {
                    this.f2327a.f629m.readedChapter++;
                    if (this.f2327a.f629m.chapterCount <= this.f2327a.f629m.readedChapter) {
                        m1455a("已是末页");
                    } else {
                        try {
                            this.f2332f.m1427a(0);
                            m1462d();
                            this.f2332f.m1436d();
                            this.f2332f.m1428a(this.f2334h.getBitmaps());
                            this.f2334h.setBitmaps(true);
                            this.f2334h.m1445a();
                            this.f2334h.m1446a(false);
                            this.f2336j.setText(m1464e());
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                            finish();
                        }
                    }
                } else {
                    this.f2332f.m1428a(this.f2334h.getBitmaps());
                    this.f2334h.setBitmaps(true);
                    this.f2334h.m1445a();
                    this.f2334h.m1446a(false);
                    this.f2336j.setText(m1464e());
                }
                return true;
            case 82:
                if (this.f2344r) {
                    m1457b();
                } else {
                    m1468a();
                }
                return true;
            default:
                return true;
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f2327a.f629m.readedPosition = this.f2332f.f2268n;
        this.f2327a.f629m.readtime = System.currentTimeMillis();
        C0224a c0224a = new C0224a(this.f2329c);
        c0224a.m786b(this.f2327a.f629m);
        c0224a.close();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        switch (seekBar.getId()) {
            case R.id.seekBar2 /* 2131099889 */:
                this.f2327a.f628l.m1523b(this.f2314A.getProgress());
                m1459c();
                break;
            case R.id.seekBar1 /* 2131099890 */:
                this.f2327a.f628l.m1520a(this.f2315B.getProgress() + 15);
                this.f2316C.setText(String.valueOf(this.f2327a.f628l.f2478c));
                this.f2332f.m1435d(this.f2327a.f628l.f2478c);
                this.f2332f.m1433c();
                this.f2332f.m1428a(this.f2334h.getBitmaps());
                this.f2334h.setBitmaps(false);
                this.f2334h.m1445a();
                this.f2334h.postInvalidate();
                this.f2336j.setText(m1464e());
                break;
            case R.id.seekBar4 /* 2131099892 */:
                int progress = this.f2317D.getProgress();
                this.f2318E.setText(String.valueOf(progress) + "%");
                this.f2332f.f2268n = (int) (((progress == 100 ? 99.9f : progress) / 100.0f) * this.f2332f.m1441h());
                this.f2332f.m1433c();
                this.f2332f.m1428a(this.f2334h.getBitmaps());
                this.f2334h.setBitmaps(false);
                this.f2334h.m1445a();
                this.f2334h.postInvalidate();
                this.f2336j.setText(m1464e());
                break;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f2332f.f2275u = getIntent().getIntExtra("data1", 0);
        this.f2332f.f2276v = getIntent().getIntExtra("data2", 0);
        try {
            this.f2332f.m1427a(this.f2327a.f629m.readedPosition);
            m1462d();
            this.f2332f.m1435d(this.f2327a.f628l.f2478c);
            this.f2332f.m1433c();
            this.f2332f.m1428a(this.f2334h.getBitmaps());
            this.f2334h.setBitmaps(false);
            this.f2334h.m1445a();
            this.f2334h.postInvalidate();
            this.f2336j.setText(m1464e());
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this.f2329c, "打开电子书失败！", 0).show();
            finish();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"WrongCall"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f2344r) {
            m1457b();
            return false;
        }
        if (view == this.f2345s) {
            switch (motionEvent.getAction()) {
                case 0:
                    this.f2327a.f628l.f2481f.x = (int) motionEvent.getRawX();
                    this.f2327a.f628l.f2481f.y = (int) motionEvent.getRawY();
                    this.f2346t[0] = this.f2327a.f628l.f2481f.x - view.getLeft();
                    this.f2346t[1] = this.f2327a.f628l.f2481f.y - view.getTop();
                    return false;
                case 1:
                    int rawX = ((int) motionEvent.getRawX()) - this.f2346t[0];
                    int rawY = ((int) motionEvent.getRawY()) - this.f2346t[1];
                    int width = view.getWidth();
                    int height = view.getHeight();
                    int i = rawX < (MyApplication.f545a.widthPixels >> 2) ? 0 : MyApplication.f545a.widthPixels - width;
                    if (rawY < 0) {
                        rawY = 0;
                    }
                    int i2 = this.f2339m - height;
                    if (rawY <= i2) {
                        i2 = rawY;
                    }
                    AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) this.f2345s.getLayoutParams();
                    layoutParams.x = i;
                    layoutParams.y = i2;
                    this.f2345s.setLayoutParams(layoutParams);
                    int i3 = this.f2327a.f628l.f2481f.x;
                    int i4 = this.f2327a.f628l.f2481f.y;
                    this.f2327a.f628l.m1521a(i, i2);
                    if (i3 > i + 10 || i3 < i - 10) {
                        return true;
                    }
                    if (i4 > i2 + 10 || i4 < i2 - 10) {
                        return true;
                    }
                    C0229f c0229f = new C0229f(this.f2329c);
                    c0229f.m809b(this.f2347u);
                    c0229f.close();
                    this.f2332f.f2274t.remove(this.f2348v);
                    this.f2348v = -1;
                    this.f2347u = -1;
                    this.f2345s.setVisibility(8);
                    Toast.makeText(this.f2329c, "书签已删除", 0).show();
                    this.f2334h.postInvalidate();
                    return true;
                case 2:
                    int rawX2 = ((int) motionEvent.getRawX()) - this.f2346t[0];
                    int rawY2 = ((int) motionEvent.getRawY()) - this.f2346t[1];
                    int width2 = view.getWidth();
                    int height2 = view.getHeight();
                    if (rawX2 < 0) {
                        rawX2 = 0;
                    }
                    int i5 = MyApplication.f545a.widthPixels - width2;
                    if (rawX2 <= i5) {
                        i5 = rawX2;
                    }
                    int i6 = rawY2 >= 0 ? rawY2 : 0;
                    int i7 = this.f2339m - height2;
                    if (i6 > i7) {
                        i6 = i7;
                    }
                    this.f2334h.postInvalidate();
                    AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) this.f2345s.getLayoutParams();
                    layoutParams2.x = i5;
                    layoutParams2.y = i6;
                    this.f2345s.setLayoutParams(layoutParams2);
                    return true;
                default:
                    return false;
            }
        }
        if (view != this.f2334h) {
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.f2327a.f628l.f2480e) {
                    return this.f2334h.m1448a(motionEvent);
                }
                if (this.f2341o[0] < x && this.f2341o[1] > x && this.f2342p[0] < y && this.f2342p[1] > y) {
                    m1468a();
                    this.f2340n = true;
                    return true;
                }
                this.f2340n = false;
                if (this.f2334h.m1447a(x, y)) {
                    if (this.f2332f.m1438e()) {
                        this.f2327a.f629m.readedChapter--;
                        if (this.f2327a.f629m.readedChapter < 0) {
                            m1455a("已是首页");
                            this.f2327a.f629m.readedChapter++;
                            return false;
                        }
                        try {
                            this.f2332f.m1427a(this.f2327a.f629m.getReadChapterVo().eLenght);
                            m1462d();
                            this.f2332f.m1438e();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                            finish();
                            return false;
                        }
                    }
                    this.f2332f.m1428a(this.f2334h.getBitmaps());
                    this.f2334h.setBitmaps(true);
                    this.f2334h.m1445a();
                    this.f2336j.setText(m1464e());
                    return this.f2334h.m1448a(motionEvent);
                }
                if (this.f2332f.m1436d()) {
                    this.f2327a.f629m.readedChapter++;
                    if (this.f2327a.f629m.readedChapter >= this.f2327a.f629m.chapterCount) {
                        m1455a("已是末页");
                        this.f2327a.f629m.readedChapter--;
                        return false;
                    }
                    try {
                        this.f2332f.m1427a(0);
                        m1462d();
                        this.f2332f.m1436d();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                        finish();
                        return false;
                    }
                }
                this.f2332f.m1428a(this.f2334h.getBitmaps());
                this.f2334h.setBitmaps(true);
                this.f2334h.m1445a();
                this.f2336j.setText(m1464e());
                return this.f2334h.m1448a(motionEvent);
            case 1:
                if (!this.f2327a.f628l.f2480e) {
                    if (this.f2340n) {
                        return true;
                    }
                    return this.f2334h.m1448a(motionEvent);
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (!this.f2334h.m1450b(x2, y2)) {
                    return this.f2334h.m1448a(motionEvent);
                }
                if (this.f2334h.m1447a(x2, y2)) {
                    if (this.f2332f.m1438e()) {
                        this.f2327a.f629m.readedChapter--;
                        if (this.f2327a.f629m.readedChapter < 0) {
                            m1455a("已是首页");
                            this.f2327a.f629m.readedChapter++;
                            return false;
                        }
                        try {
                            this.f2332f.m1427a(this.f2327a.f629m.getReadChapterVo().eLenght);
                            m1462d();
                            this.f2332f.m1438e();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                            finish();
                            return false;
                        }
                    }
                    this.f2332f.m1428a(this.f2334h.getBitmaps());
                    this.f2334h.setBitmaps(true);
                    this.f2334h.m1445a();
                    this.f2336j.setText(m1464e());
                    return this.f2334h.m1448a(motionEvent);
                }
                if (this.f2332f.m1436d()) {
                    this.f2327a.f629m.readedChapter++;
                    if (this.f2327a.f629m.readedChapter >= this.f2327a.f629m.chapterCount) {
                        m1455a("已是末页");
                        this.f2327a.f629m.readedChapter--;
                        return false;
                    }
                    try {
                        this.f2332f.m1427a(0);
                        m1462d();
                        this.f2332f.m1436d();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        Toast.makeText(this.f2329c, "打开电子书失败", 0).show();
                        finish();
                        return false;
                    }
                }
                this.f2332f.m1428a(this.f2334h.getBitmaps());
                this.f2334h.setBitmaps(true);
                this.f2334h.m1445a();
                this.f2336j.setText(m1464e());
                return this.f2334h.m1448a(motionEvent);
            case 2:
                if (this.f2340n) {
                    return true;
                }
                return this.f2334h.m1448a(motionEvent);
            default:
                return false;
        }
    }
}
