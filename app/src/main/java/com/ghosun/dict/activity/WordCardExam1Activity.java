package com.ghosun.dict.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0545ab;
import com.ghosun.dict.p031f.C0547ad;
import com.ghosun.dict.p031f.C0586z;
import com.p013a.C0201b;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class WordCardExam1Activity extends Activity implements View.OnClickListener, View.OnTouchListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: A */
    Button f1083A;

    /* JADX INFO: renamed from: B */
    private int f1084B;

    /* JADX INFO: renamed from: C */
    private String f1085C;

    /* JADX INFO: renamed from: D */
    C0545ab f1086D;

    /* JADX INFO: renamed from: E */
    long f1087E;

    /* JADX INFO: renamed from: G */
    String f1089G;

    /* JADX INFO: renamed from: H */
    private RelativeLayout.LayoutParams f1090H;

    /* JADX INFO: renamed from: I */
    private int f1091I;

    /* JADX INFO: renamed from: J */
    List f1092J;

    /* JADX INFO: renamed from: K */
    C0547ad f1093K;

    /* JADX INFO: renamed from: M */
    int[] f1095M;

    /* JADX INFO: renamed from: a */
    public MyApplication f1096a;

    /* JADX INFO: renamed from: b */
    int f1097b;

    /* JADX INFO: renamed from: c */
    int f1098c;

    /* JADX INFO: renamed from: e */
    int f1100e;

    /* JADX INFO: renamed from: f */
    int f1101f;

    /* JADX INFO: renamed from: g */
    int f1102g;

    /* JADX INFO: renamed from: h */
    int f1103h;

    /* JADX INFO: renamed from: k */
    Context f1106k;

    /* JADX INFO: renamed from: l */
    private LayoutInflater f1107l;

    /* JADX INFO: renamed from: m */
    private LinearLayout f1108m;

    /* JADX INFO: renamed from: n */
    private RelativeLayout f1109n;

    /* JADX INFO: renamed from: o */
    TextView f1110o;

    /* JADX INFO: renamed from: p */
    private ImageButton f1111p;

    /* JADX INFO: renamed from: q */
    private Button f1112q;

    /* JADX INFO: renamed from: r */
    private RelativeLayout f1113r;

    /* JADX INFO: renamed from: s */
    private ScrollView f1114s;

    /* JADX INFO: renamed from: t */
    TextView f1115t;

    /* JADX INFO: renamed from: u */
    private TextView f1116u;

    /* JADX INFO: renamed from: v */
    private TextView f1117v;

    /* JADX INFO: renamed from: w */
    LinearLayout f1118w;

    /* JADX INFO: renamed from: x */
    TextView f1119x;

    /* JADX INFO: renamed from: y */
    HorizontalScrollView f1120y;

    /* JADX INFO: renamed from: z */
    RadioGroup f1121z;

    /* JADX INFO: renamed from: F */
    boolean f1088F = false;

    /* JADX INFO: renamed from: d */
    View.OnTouchListener f1099d = new ViewOnTouchListenerC0300cc(this);

    /* JADX INFO: renamed from: L */
    boolean f1094L = false;

    /* JADX INFO: renamed from: i */
    Handler f1104i = new HandlerC0301cd(this);

    /* JADX INFO: renamed from: j */
    final View.OnClickListener f1105j = new ViewOnClickListenerC0302ce(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public StateListDrawable m1014a(int i) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, getResources().getDrawable(com.ghosun.dict.R.drawable.wordcardexam_rb_bg1));
        stateListDrawable.addState(new int[0], getResources().getDrawable(i));
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1017a() {
        int size = this.f1086D.questions.size();
        for (int i = 0; i < size; i++) {
            C0547ad c0547ad = (C0547ad) this.f1086D.questions.get(i);
            ((RadioButton) this.f1121z.getChildAt(i)).setBackgroundDrawable(m1014a(C0204e.m665a(String.valueOf(c0547ad.answer + 1), c0547ad.q_answer) ? com.ghosun.dict.R.drawable.wordcardexam_rb_bg4 : com.ghosun.dict.R.drawable.wordcardexam_rb_bg3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1024a(String str, int i) {
        AsyncTaskC0307cj asyncTaskC0307cj = new AsyncTaskC0307cj(this, this.f1106k, false, i);
        asyncTaskC0307cj.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0307cj.m708a("passage_id", String.valueOf(this.f1086D.p_id));
        asyncTaskC0307cj.m708a("passage_title", this.f1085C);
        asyncTaskC0307cj.m708a("passage_type", String.valueOf(this.f1086D.p_type));
        asyncTaskC0307cj.m708a("er_result", str);
        asyncTaskC0307cj.m708a("er_result_flag", String.valueOf(i));
        asyncTaskC0307cj.m708a("er_seconds", String.valueOf(this.f1087E));
        asyncTaskC0307cj.f565i = "http://192.168.1.121:83/service/Qdb/PostResult.svc";
        asyncTaskC0307cj.m710a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1025a(List list) {
        this.f1121z.removeAllViews();
        int size = this.f1086D.questions.size();
        this.f1092J = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            C0547ad c0547ad = (C0547ad) this.f1086D.questions.get(i);
            c0547ad.f0id = i;
            this.f1092J.add(Integer.valueOf(i));
            RadioButton radioButton = (RadioButton) this.f1107l.inflate(com.ghosun.dict.R.layout.radiogroup_wordcardexam, (ViewGroup) null);
            this.f1121z.addView(radioButton);
            RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) radioButton.getLayoutParams();
            layoutParams.leftMargin = 5;
            layoutParams.rightMargin = 5;
            radioButton.setLayoutParams(layoutParams);
            radioButton.setTag(Integer.valueOf(i));
            radioButton.setId(c0547ad.q_id);
            radioButton.setText(String.valueOf(i + 1));
            radioButton.setOnCheckedChangeListener(this);
        }
        if (this.f1088F) {
            m1017a();
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C0586z c0586z = (C0586z) list.get(i2);
            TextView textView = (TextView) this.f1107l.inflate(com.ghosun.dict.R.layout.layout_wordcardexam, (ViewGroup) null);
            this.f1118w.addView(textView);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams2.bottomMargin = 6;
            textView.setLayoutParams(layoutParams2);
            textView.setOnClickListener(this.f1105j);
            textView.getPaint().setAntiAlias(true);
            textView.setTag(Integer.valueOf(i2));
            textView.setId(c0586z.o_id);
            textView.setText(c0586z.o_title);
            textView.setTextColor(-16777216);
        }
        this.f1121z.check(((C0547ad) this.f1086D.questions.get(0)).q_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1028b() {
        this.f1094L = true;
        new AlertDialog.Builder(this.f1106k).setTitle("测试完成，交卷么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0305ch(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1029b(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("本次答题共 ");
        stringBuffer.append(this.f1086D.questions.size());
        stringBuffer.append("道，正确");
        stringBuffer.append(this.f1086D.questions.size() - i);
        stringBuffer.append("道, 用时");
        stringBuffer.append(new C0201b(this.f1087E).m658a("mm分ss秒"));
        new AlertDialog.Builder(this.f1106k).setTitle("答完题啦，分享一下！").setMessage(stringBuffer.toString()).setPositiveButton("分享", new DialogInterfaceOnClickListenerC0306ci(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public StateListDrawable m1031c(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(getResources().getColor(i));
        gradientDrawable.setStroke(C0217a.m726a(this.f1106k, 1.0f), Color.parseColor("#777777"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(getResources().getColor(i));
        gradientDrawable2.setStroke(C0217a.m726a(this.f1106k, 1.0f), -1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m1033c() {
        if (C0204e.m666a(this.f1093K.q_title)) {
            this.f1117v.setText(ConstantsUI.PREF_FILE_PATH);
            this.f1117v.setVisibility(8);
        } else {
            this.f1117v.setText(this.f1093K.q_title);
            this.f1117v.setVisibility(0);
        }
        if (this.f1088F) {
            this.f1119x.setText(this.f1093K.q_analysis);
            int childCount = this.f1118w.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView = (TextView) this.f1118w.getChildAt(i);
                textView.getPaint().setUnderlineText(false);
                if (C0204e.m665a(String.valueOf(i + 1), this.f1093K.q_answer)) {
                    textView.setTextColor(getResources().getColor(this.f1095M[this.f1093K.f0id]));
                    textView.getPaint().setUnderlineText(true);
                } else if (this.f1093K.answer == i) {
                    textView.setTextColor(-65536);
                } else {
                    textView.setTextColor(-16777216);
                }
            }
            return;
        }
        this.f1094L = false;
        int size = this.f1086D.questions.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0547ad c0547ad = (C0547ad) this.f1086D.questions.get(i2);
            if (c0547ad.answer != -1) {
                TextView textView2 = (TextView) this.f1118w.getChildAt(c0547ad.answer);
                textView2.setTextColor(getResources().getColor(this.f1095M[c0547ad.f0id]));
                textView2.getPaint().setUnderlineText(false);
                if (c0547ad.answer == this.f1093K.answer) {
                    textView2.getPaint().setUnderlineText(true);
                }
            }
        }
        this.f1094L = true;
    }

    /* JADX INFO: renamed from: d */
    private void m1035d() {
        AsyncTaskC0308ck asyncTaskC0308ck = new AsyncTaskC0308ck(this, this.f1106k, false);
        asyncTaskC0308ck.m708a("p_id", String.valueOf(this.f1084B));
        asyncTaskC0308ck.f565i = "http://192.168.1.121:83/service/Qdb/GetPassageBlank.svc";
        asyncTaskC0308ck.m710a();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.f1093K = (C0547ad) this.f1086D.questions.get(((Integer) compoundButton.getTag()).intValue());
            m1033c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case com.ghosun.dict.R.id.button1 /* 2131099661 */:
                if (this.f1092J.size() <= 0) {
                    m1028b();
                } else {
                    Toast.makeText(this.f1106k, "请作答全部题后提交！", 0).show();
                }
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1085C = getIntent().getStringExtra("title");
        this.f1088F = getIntent().getBooleanExtra("isFinish", false);
        this.f1084B = getIntent().getIntExtra("p_id", 0);
        this.f1089G = getIntent().getStringExtra("er_result");
        this.f1096a = (MyApplication) getApplicationContext();
        this.f1106k = this;
        this.f1107l = LayoutInflater.from(this.f1106k);
        this.f1091I = MyApplication.f546b.getInt("wcx_h", 0);
        if (this.f1091I <= 0) {
            this.f1091I = MyApplication.f545a.heightPixels / 2;
        }
        setContentView(com.ghosun.dict.R.layout.activity_wordcardexam);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1108m = (LinearLayout) findViewById(com.ghosun.dict.R.id.background);
        this.f1108m.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1109n = (RelativeLayout) findViewById(com.ghosun.dict.R.id.titlebar_bg);
        this.f1109n.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1110o = (TextView) findViewById(com.ghosun.dict.R.id.titlebar_center);
        this.f1110o.setText("答题");
        this.f1110o.setVisibility(0);
        this.f1111p = (ImageButton) findViewById(com.ghosun.dict.R.id.titlebar_left);
        this.f1111p.setVisibility(0);
        this.f1111p.setOnClickListener(this);
        this.f1112q = (Button) findViewById(com.ghosun.dict.R.id.titlebar_right);
        this.f1112q.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1112q.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1112q.setVisibility(8);
        this.f1112q.setOnClickListener(this);
        this.f1113r = (RelativeLayout) findViewById(com.ghosun.dict.R.id.relativeLayout1);
        this.f1113r.setOnTouchListener(this);
        this.f1114s = (ScrollView) findViewById(com.ghosun.dict.R.id.scrollView1);
        this.f1090H = (RelativeLayout.LayoutParams) this.f1114s.getLayoutParams();
        this.f1090H.height = this.f1091I;
        this.f1114s.setLayoutParams(this.f1090H);
        this.f1115t = (TextView) findViewById(com.ghosun.dict.R.id.textView1);
        this.f1115t.setOnTouchListener(this.f1099d);
        this.f1115t.setCustomSelectionActionModeCallback(new ActionModeCallbackC0303cf(this));
        this.f1116u = (TextView) findViewById(com.ghosun.dict.R.id.textView2);
        this.f1117v = (TextView) findViewById(com.ghosun.dict.R.id.textView3);
        this.f1118w = (LinearLayout) findViewById(com.ghosun.dict.R.id.linearLayout1);
        this.f1119x = (TextView) findViewById(com.ghosun.dict.R.id.textView4);
        this.f1119x.setVisibility(this.f1088F ? 0 : 8);
        this.f1120y = (HorizontalScrollView) findViewById(com.ghosun.dict.R.id.horizontalScrollView1);
        this.f1120y.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1121z = (RadioGroup) findViewById(com.ghosun.dict.R.id.radioGroup1);
        this.f1121z.setOnCheckedChangeListener(new C0304cg(this));
        findViewById(com.ghosun.dict.R.id.linearLayout2).setBackgroundResource(myApplication.m759c().f2039b);
        this.f1083A = (Button) findViewById(com.ghosun.dict.R.id.button1);
        this.f1083A.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1083A.setOnClickListener(this);
        m1035d();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        switch (motionEvent.getAction()) {
            case 0:
                if (y >= this.f1116u.getTop() && y <= this.f1116u.getBottom()) {
                    this.f1102g = (int) motionEvent.getX();
                    this.f1103h = y;
                    this.f1100e = y - this.f1091I;
                    this.f1101f = (this.f1113r.getHeight() - this.f1116u.getHeight()) - 10;
                    return true;
                }
                break;
            case 1:
                if (Math.abs(y - this.f1103h) < 10 && Math.abs(motionEvent.getX() - this.f1102g) < 10.0f) {
                    this.f1091I = this.f1113r.getHeight() - this.f1091I;
                    if (this.f1091I < 10) {
                        this.f1091I = 10;
                    }
                    if (this.f1091I > this.f1101f) {
                        this.f1091I = this.f1101f;
                    }
                    this.f1090H.height = this.f1091I;
                    this.f1114s.setLayoutParams(this.f1090H);
                }
                MyApplication.f546b.edit().putInt("wcx_h", this.f1091I).commit();
                break;
            case 2:
                if (Math.abs(y - this.f1103h) >= 10 || Math.abs(motionEvent.getX() - this.f1102g) >= 10.0f) {
                    this.f1091I = y - this.f1100e;
                    if (this.f1091I < 10) {
                        this.f1091I = 10;
                    }
                    if (this.f1091I > this.f1101f) {
                        this.f1091I = this.f1101f;
                    }
                    this.f1090H.height = this.f1091I;
                    this.f1114s.setLayoutParams(this.f1090H);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
