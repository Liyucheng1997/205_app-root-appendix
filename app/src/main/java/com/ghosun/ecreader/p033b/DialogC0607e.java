package com.ghosun.ecreader.p033b;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p023a.C0226c;
import com.ghosun.dict.p031f.C0549af;
import com.ghosun.dict.p031f.C0565e;
import com.ghosun.ecreader.activity.ReadAvtivity;
import com.ghosun.ecreader.p032a.C0587a;
import com.ghosun.ecreader.p035d.C0616d;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.e */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0607e extends Dialog implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public static boolean f2418a = false;

    /* JADX INFO: renamed from: b */
    int f2419b;

    /* JADX INFO: renamed from: c */
    ReadAvtivity f2420c;

    /* JADX INFO: renamed from: d */
    C0587a f2421d;

    /* JADX INFO: renamed from: e */
    private RadioButton f2422e;

    /* JADX INFO: renamed from: f */
    private RadioButton f2423f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f2424g;

    /* JADX INFO: renamed from: h */
    ScrollView f2425h;

    /* JADX INFO: renamed from: i */
    TextView f2426i;

    /* JADX INFO: renamed from: j */
    TextView f2427j;

    /* JADX INFO: renamed from: k */
    TextView f2428k;

    /* JADX INFO: renamed from: l */
    ImageButton f2429l;

    /* JADX INFO: renamed from: m */
    ImageButton f2430m;

    /* JADX INFO: renamed from: n */
    private ImageButton f2431n;

    /* JADX INFO: renamed from: o */
    private FrameLayout f2432o;

    /* JADX INFO: renamed from: p */
    int f2433p;

    /* JADX INFO: renamed from: q */
    String f2434q;

    /* JADX INFO: renamed from: r */
    String f2435r;

    /* JADX INFO: renamed from: s */
    private byte[] f2436s;

    /* JADX INFO: renamed from: t */
    private C0549af f2437t;

    /* JADX INFO: renamed from: u */
    private Handler f2438u;

    /* JADX INFO: renamed from: v */
    TextToSpeech f2439v;

    /* JADX INFO: renamed from: w */
    private int f2440w;

    /* JADX INFO: renamed from: x */
    int f2441x;

    public DialogC0607e(ReadAvtivity readAvtivity) {
        super(readAvtivity, R.style.trunslatedialog);
        this.f2440w = 0;
        this.f2419b = 0;
        this.f2441x = -1;
        this.f2420c = readAvtivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1497b(int i) {
        AsyncTaskC0610h asyncTaskC0610h = new AsyncTaskC0610h(this, this.f2420c, false);
        asyncTaskC0610h.f565i = "http://wx.xinwanv.com/book/character/" + i + ".html";
        asyncTaskC0610h.m710a();
    }

    /* JADX INFO: renamed from: a */
    public void m1509a(int i) {
        this.f2433p = i;
    }

    /* JADX INFO: renamed from: a */
    public void m1510a(Handler handler) {
        this.f2438u = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m1511a(String str) {
        this.f2434q = str.trim();
        this.f2435r = this.f2434q;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (compoundButton.getId()) {
            case R.id.radioButton1 /* 2131099819 */:
                if (z) {
                    this.f2425h.setVisibility(8);
                    this.f2424g.setVisibility(0);
                }
                break;
            case R.id.radioButton2 /* 2131099820 */:
                if (z) {
                    this.f2425h.setVisibility(0);
                    this.f2424g.setVisibility(8);
                    int lineCount = this.f2428k.getLineCount() - 1;
                    String str = new String(this.f2436s, this.f2437t.cStart, this.f2437t.cEnd - this.f2437t.cStart);
                    String str2 = new String(this.f2436s, this.f2437t.cEnd, this.f2436s.length - this.f2437t.cEnd);
                    int iRgb = Color.rgb(160, 0, 0);
                    if (this.f2420c.f2327a.m759c().m1385b()) {
                        iRgb = Color.rgb(0, 0, 0);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iRgb), 0, str.length(), 33);
                    this.f2428k.append(spannableStringBuilder);
                    this.f2428k.append(str2);
                    this.f2425h.post(new RunnableC0609g(this, lineCount));
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int length;
        switch (view.getId()) {
            case R.id.imageButtonAdd /* 2131099821 */:
                if (!ConstantsUI.PREF_FILE_PATH.equals(this.f2426i.getText().toString()) && this.f2441x != -1) {
                    C0226c c0226c = new C0226c(this.f2420c);
                    if (c0226c.m791a(this.f2434q) <= 0) {
                        C0565e c0565e = new C0565e();
                        c0565e.bookId = this.f2421d.f2265k.f0id;
                        c0565e.readedChapter = this.f2421d.f2265k.readedChapter;
                        c0565e.readedPosition = this.f2433p - 80;
                        if (c0565e.readedPosition < 0) {
                            c0565e.readedPosition = 0;
                        }
                        c0565e.word = this.f2434q;
                        c0565e.start = this.f2433p;
                        try {
                            length = this.f2433p + this.f2435r.getBytes("utf-8").length;
                        } catch (UnsupportedEncodingException e) {
                            length = this.f2433p + 1;
                        }
                        c0565e.end = length;
                        c0565e.dict_pos = this.f2441x;
                        c0226c.m793a(c0565e);
                        new C0224a(this.f2420c).m783a(1, this.f2421d.f2265k.f0id);
                        this.f2421d.f2273s.add(c0565e);
                        this.f2438u.sendEmptyMessage(3);
                        Toast.makeText(this.f2420c, "已经添加到生词本", 0).show();
                    } else {
                        Toast.makeText(this.f2420c, "无法进行重复添加", 0).show();
                        c0226c.close();
                    }
                    break;
                }
                break;
            case R.id.imageButtonVoice /* 2131099822 */:
                if (this.f2439v != null) {
                    this.f2439v.speak(this.f2434q, 0, null);
                }
                break;
            case R.id.imageButtonEsc /* 2131099823 */:
                dismiss();
                break;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i = 0;
        super.onCreate(bundle);
        f2418a = true;
        this.f2421d = C0587a.m1424a();
        setCancelable(true);
        setContentView(R.layout.dialog_translate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = MyApplication.f545a.heightPixels / 2;
        window.setAttributes(attributes);
        this.f2432o = (FrameLayout) findViewById(R.id.FrameLayout);
        this.f2422e = (RadioButton) findViewById(R.id.radioButton1);
        this.f2423f = (RadioButton) findViewById(R.id.radioButton2);
        this.f2424g = (LinearLayout) findViewById(R.id.LinearLayouttranword);
        this.f2425h = (ScrollView) findViewById(R.id.ScrollView);
        this.f2426i = (TextView) findViewById(R.id.TextViewword);
        this.f2427j = (TextView) findViewById(R.id.TextViewwordTran);
        this.f2428k = (TextView) findViewById(R.id.TextView);
        this.f2429l = (ImageButton) findViewById(R.id.imageButtonAdd);
        this.f2429l.setVisibility(0);
        this.f2430m = (ImageButton) findViewById(R.id.imageButtonVoice);
        this.f2431n = (ImageButton) findViewById(R.id.imageButtonEsc);
        this.f2429l.setOnClickListener(this);
        this.f2430m.setOnClickListener(this);
        this.f2431n.setOnClickListener(this);
        this.f2422e.setOnCheckedChangeListener(this);
        this.f2423f.setOnCheckedChangeListener(this);
        this.f2426i.setTextSize(20);
        this.f2427j.setTextSize(20);
        this.f2428k.setTextSize(20);
        if (this.f2420c.f2327a.m759c().m1385b()) {
            this.f2426i.setTextColor(C0616d.f2476a);
            this.f2427j.setTextColor(C0616d.f2476a);
            this.f2428k.setTextColor(C0616d.f2476a);
            this.f2432o.setBackgroundResource(R.drawable.td_n_back);
            this.f2422e.setBackgroundResource(R.drawable.td_night_left_selector);
            this.f2423f.setBackgroundResource(R.drawable.td_night_middle_selector);
            ColorStateList colorStateList = this.f2420c.getResources().getColorStateList(android.R.color.white);
            this.f2422e.setTextColor(colorStateList);
            this.f2423f.setTextColor(colorStateList);
            this.f2429l.setBackgroundResource(R.drawable.td_night_middle_selector);
            this.f2430m.setBackgroundResource(R.drawable.td_night_middle_selector);
            this.f2431n.setBackgroundResource(R.drawable.td_night_right_selector);
        } else {
            this.f2426i.setTextColor(C0616d.f2477b);
            this.f2427j.setTextColor(C0616d.f2477b);
            this.f2428k.setTextColor(C0616d.f2477b);
            this.f2432o.setBackgroundResource(R.drawable.td_l_back);
            this.f2422e.setBackgroundResource(R.drawable.td_light_left_selector);
            this.f2423f.setBackgroundResource(R.drawable.td_light_middle_selector);
            ColorStateList colorStateList2 = this.f2420c.getResources().getColorStateList(R.drawable.td_light_textselector);
            this.f2422e.setTextColor(colorStateList2);
            this.f2423f.setTextColor(colorStateList2);
            this.f2429l.setBackgroundResource(R.drawable.td_light_middle_selector);
            this.f2430m.setBackgroundResource(R.drawable.td_light_middle_selector);
            this.f2431n.setBackgroundResource(R.drawable.td_light_right_selector);
        }
        this.f2427j.setText(ConstantsUI.PREF_FILE_PATH);
        if (this.f2421d.f2265k.isTranslate != 1) {
            this.f2423f.setClickable(false);
            this.f2423f.setText(ConstantsUI.PREF_FILE_PATH);
        } else {
            this.f2423f.setClickable(true);
            try {
                this.f2436s = this.f2421d.m1431b();
                if (new String(this.f2436s, this.f2436s.length - 2, 2).equals(SpecilApiUtil.LINE_SEP_W)) {
                    i = 2;
                } else {
                    i = new String(this.f2436s, this.f2436s.length + (-1), 1).equals(SpecilApiUtil.LINE_SEP) ? 1 : 0;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f2437t = this.f2421d.m1437e(i + this.f2433p);
            String str = new String(this.f2436s, 0, this.f2437t.cStart);
            this.f2419b = str.length();
            this.f2428k.setText(str);
        }
        this.f2422e.setChecked(true);
        this.f2424g.setVisibility(0);
        this.f2425h.setVisibility(4);
        this.f2429l.setClickable(false);
        new AsyncTaskC0611i(this).execute(1);
        this.f2430m.setClickable(false);
        this.f2439v = new TextToSpeech(this.f2420c, new C0608f(this));
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            dismiss();
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        f2418a = false;
        if (this.f2439v != null) {
            this.f2439v.stop();
            this.f2439v.shutdown();
            this.f2439v = null;
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (((int) motionEvent.getRawY()) >= attributes.height + attributes.y) {
            dismiss();
        }
        if (motionEvent.getAction() == 0) {
            this.f2440w = (int) motionEvent.getRawY();
        }
        int rawY = (int) motionEvent.getRawY();
        attributes.y += rawY - this.f2440w;
        getWindow().setAttributes(attributes);
        this.f2440w = rawY;
        return super.onTouchEvent(motionEvent);
    }
}
