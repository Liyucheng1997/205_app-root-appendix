package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0495b;
import com.p013a.C0200a;
import com.p013a.C0201b;
import com.p021b.p022a.C0222a;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.io.ByteArrayOutputStream;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class MainSettingActivity extends BaseActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: b */
    MyApplication f785b;

    /* JADX INFO: renamed from: c */
    Context f786c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f787d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f788e;

    /* JADX INFO: renamed from: f */
    private TextView f789f;

    /* JADX INFO: renamed from: g */
    private ImageButton f790g;

    /* JADX INFO: renamed from: h */
    private Button f791h;

    /* JADX INFO: renamed from: i */
    private Button f792i;

    /* JADX INFO: renamed from: j */
    private TextView f793j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f794k;

    /* JADX INFO: renamed from: l */
    ImageView f795l;

    /* JADX INFO: renamed from: m */
    private TextView f796m;

    /* JADX INFO: renamed from: n */
    private int f797n;

    /* JADX INFO: renamed from: o */
    TextView f798o;

    /* JADX INFO: renamed from: a */
    private void m925a(View view, long j) {
        AsyncTaskC0445z asyncTaskC0445z = new AsyncTaskC0445z(this, this.f786c, false, j);
        if (view != null) {
            asyncTaskC0445z.f558b = view;
        }
        asyncTaskC0445z.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0445z.f565i = "http://dict.dicts.cn/dict/service/Prize/Sign.svc";
        asyncTaskC0445z.m710a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m926a(View view, String str) {
        AsyncTaskC0444y asyncTaskC0444y = new AsyncTaskC0444y(this, this.f786c, false, str);
        if (view != null) {
            asyncTaskC0444y.f558b = view;
        }
        asyncTaskC0444y.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0444y.m708a("avatarAddress", str);
        asyncTaskC0444y.f565i = "http://auth.dicts.cn/dict/service/UserCenter/SetAvatar.au";
        asyncTaskC0444y.m710a();
    }

    /* JADX INFO: renamed from: b */
    private void m929b() {
        if (MyApplication.f617n.gu_id <= 0) {
            this.f792i.setVisibility(0);
            this.f794k.setVisibility(8);
            this.f793j.setVisibility(8);
            return;
        }
        this.f792i.setVisibility(8);
        this.f794k.setVisibility(0);
        this.f793j.setVisibility(0);
        this.f796m.setText("用户名：");
        this.f796m.append(MyApplication.f617n.gu_real_name);
        if (MyApplication.f617n.gu_type == 1) {
            this.f796m.append(" [vip]");
        }
        this.f795l.setImageResource(R.drawable.default_photo);
        new AsyncTaskC0252ai(this, this.f786c, MyApplication.f617n.gu_avatar, this.f797n, this.f797n, 0).m740a();
    }

    /* JADX INFO: renamed from: c */
    private void m931c() {
        new AlertDialog.Builder(this.f786c).setTitle("设置头像").setItems(new String[]{"相机", "相册"}, new DialogInterfaceOnClickListenerC0253aj(this)).show();
    }

    /* JADX INFO: renamed from: d */
    private void m933d() {
        AsyncTaskC0244aa asyncTaskC0244aa = new AsyncTaskC0244aa(this, this.f786c, false);
        if (MyApplication.f617n.gu_id > 0) {
            asyncTaskC0244aa.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        }
        asyncTaskC0244aa.f565i = "http://www.dicts.cn/dict/service/Cms/GetNewestNotice.svc";
        asyncTaskC0244aa.m710a();
    }

    /* JADX INFO: renamed from: a */
    public void m934a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
        String strM653a = C0200a.m653a(byteArrayOutputStream.toByteArray());
        AsyncTaskC0254ak asyncTaskC0254ak = new AsyncTaskC0254ak(this, this.f786c, false, bitmap);
        asyncTaskC0254ak.m708a("type", "imagebrowser");
        asyncTaskC0254ak.m708a("image", strM653a);
        asyncTaskC0254ak.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0254ak.f565i = "http://resource.dicts.cn/dict/service/Resource/UploadImage.svc";
        asyncTaskC0254ak.m710a();
    }

    /* JADX INFO: renamed from: a */
    public void m935a(Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        intent.putExtra("aspectX", 1);
        intent.putExtra("aspectY", 1);
        intent.putExtra("outputX", this.f797n);
        intent.putExtra("outputY", this.f797n);
        intent.putExtra("return-data", true);
        startActivityForResult(intent, 3);
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        switch (i) {
            case 1:
                m935a(intent.getData());
                break;
            case 2:
                m935a(Uri.fromFile(new File(String.valueOf(MyApplication.f549e) + "/photo.jpg")));
                break;
            case 3:
                if (intent != null && (extras = intent.getExtras()) != null) {
                    m934a((Bitmap) extras.getParcelable("data"));
                    break;
                }
                break;
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        this.f785b.m759c().m1381a(i, MyApplication.f546b);
        MainActivity.f767b.m921b();
        this.f787d.setBackgroundResource(this.f785b.m759c().m1380a());
        this.f788e.setBackgroundResource(this.f785b.m759c().f2039b);
        this.f792i.setBackgroundResource(this.f785b.m759c().f2041d);
        if (!this.f785b.m759c().m1385b()) {
            ((TextView) findViewById(R.id.TextViewchzt)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewgrammer)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewtz)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewwordcard)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewmynote)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtClearHis)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtClearBook)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtnDownloadclear)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtnDAutoRead)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.share)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.yjjy)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.aboutauthor)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.Readme)).setTextColor(-16777216);
            return;
        }
        ((TextView) findViewById(R.id.TextViewchzt)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.TextViewgrammer)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.TextViewtz)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.TextViewwordcard)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.TextViewmynote)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.BtClearHis)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.BtClearBook)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.BtnDownloadclear)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.BtnDAutoRead)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.BtnLoadPicture)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.share)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.yjjy)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.aboutauthor)).setTextColor(-3355444);
        ((TextView) findViewById(R.id.Readme)).setTextColor(-3355444);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int i2 = 2;
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                startActivity(new Intent(this.f786c, (Class<?>) LoginActivity.class));
                break;
            case R.id.imageView1 /* 2131099663 */:
                m931c();
                break;
            case R.id.textViewsignup /* 2131099665 */:
                if (MyApplication.f617n.gu_id > 0) {
                    long j = MyApplication.f546b.getLong("sign_time", 0L);
                    long jM660b = new C0201b().m657a(0, 0, 0).m660b();
                    if (jM660b - j >= Util.MILLSECONDS_OF_DAY) {
                        m925a(view, jM660b);
                    } else {
                        Toast.makeText(this.f786c, "今日已签到", 0).show();
                    }
                } else {
                    Toast.makeText(this.f786c, "请重新登录", 0).show();
                }
                break;
            case R.id.textViewScore /* 2131099666 */:
                if (MyApplication.f617n.gu_id > 0) {
                    startActivity(new Intent(this.f786c, (Class<?>) ScoreListActivity.class));
                } else {
                    Toast.makeText(this.f786c, "请重新登录", 0).show();
                }
                break;
            case R.id.textViewRepass /* 2131099667 */:
                startActivity(new Intent(this.f786c, (Class<?>) UpdatePassWordActivity.class));
                break;
            case R.id.textViewLogout /* 2131099668 */:
                MyApplication.f617n.gu_id = 0;
                C0222a.m754a("gu_id", Integer.valueOf(MyApplication.f617n.gu_id));
                m929b();
                break;
            case R.id.TextViewchzt /* 2131099669 */:
                startActivity(new Intent(this.f786c, (Class<?>) WordByTalksActivity.class));
                break;
            case R.id.TextViewgrammer /* 2131099670 */:
                startActivity(new Intent(this.f786c, (Class<?>) GrammerActivity.class));
                break;
            case R.id.TextViewtz /* 2131099671 */:
                startActivity(new Intent(this.f786c, (Class<?>) NoticesActivity.class));
                break;
            case R.id.TextViewwordcard /* 2131099672 */:
                startActivity(new Intent(this.f786c, (Class<?>) MainWordNoteActivity.class));
                break;
            case R.id.TextViewmynote /* 2131099673 */:
                if (MyApplication.f617n.gu_id > 0) {
                    Intent intent = new Intent(this.f786c, (Class<?>) WordNotePersonActivity.class);
                    intent.putExtra("user_id", MyApplication.f617n.gu_id);
                    intent.putExtra("user_name", MyApplication.f617n.gu_login_name);
                    intent.putExtra("user_avatar", MyApplication.f617n.gu_avatar);
                    startActivity(intent);
                } else {
                    Toast.makeText(this.f786c, "尚未登录", 0).show();
                }
                break;
            case R.id.TextViewmytyc /* 2131099674 */:
                startActivity(new Intent(this.f786c, (Class<?>) DownLibActivity.class));
                break;
            case R.id.BtClearHis /* 2131099675 */:
                new AlertDialog.Builder(this.f786c).setTitle("确定清除历史记录么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0443x(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                break;
            case R.id.BtClearBook /* 2131099676 */:
                new AlertDialog.Builder(this.f786c).setTitle("确定清除单词本么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0245ab(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                break;
            case R.id.BtnDownloadclear /* 2131099677 */:
                new AlertDialog.Builder(this.f786c).setTitle("确定清除离线语音包么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0246ac(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                break;
            case R.id.BtnDAutoRead /* 2131099678 */:
                if (MyApplication.f546b.getInt("AUTO_WORD_SOUND", 1) == 1) {
                    Toast.makeText(this.f786c, "自动发音已关闭", 0).show();
                    ((TextView) findViewById(R.id.BtnDAutoRead)).setText("背单词自动发音(已关闭)");
                    i = 2;
                } else {
                    Toast.makeText(this.f786c, "自动发音已打开", 0).show();
                    ((TextView) findViewById(R.id.BtnDAutoRead)).setText("背单词自动发音(已打开)");
                    i = 1;
                }
                MyApplication.f546b.edit().putInt("AUTO_WORD_SOUND", i).commit();
                break;
            case R.id.BtnLoadPicture /* 2131099679 */:
                if (MyApplication.f546b.getInt("AUTO_LOAD_PICTURE", 1) == 1) {
                    Toast.makeText(this.f786c, "加载图片已关闭", 0).show();
                    ((TextView) findViewById(R.id.BtnLoadPicture)).setText("加载图片(已关闭)");
                } else {
                    Toast.makeText(this.f786c, "加载图片已打开", 0).show();
                    ((TextView) findViewById(R.id.BtnLoadPicture)).setText("加载图片(已打开)");
                    i2 = 1;
                }
                MyApplication.f546b.edit().putInt("AUTO_LOAD_PICTURE", i2).commit();
                break;
            case R.id.BtnAutoAddWord /* 2131099680 */:
                if (MyApplication.f546b.getInt("AUTO_ADD_WORD", 1) == 1) {
                    Toast.makeText(this.f786c, "自动加入生词本已关闭", 0).show();
                    ((TextView) findViewById(R.id.BtnAutoAddWord)).setText("查词时自动加入生词本(已关闭)");
                } else {
                    Toast.makeText(this.f786c, "自动加入生词本已打开", 0).show();
                    ((TextView) findViewById(R.id.BtnAutoAddWord)).setText("查词时自动加入生词本(已打开)");
                    i2 = 1;
                }
                MyApplication.f546b.edit().putInt("AUTO_ADD_WORD", i2).commit();
                break;
            case R.id.share /* 2131099681 */:
                try {
                    if (!new File(String.valueOf(Environment.getExternalStorageDirectory().getAbsolutePath()) + "/ghosundict/", "dict").exists()) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(this.f786c);
                        builder.setCancelable(true);
                        builder.setTitle("提示");
                        builder.setMessage("没有检测到生词本和背单词数据文件。");
                        builder.setPositiveButton("确定", new DialogInterfaceOnClickListenerC0251ah(this));
                        builder.show();
                    } else {
                        new AlertDialog.Builder(this.f786c).setTitle("确定恢复历史数据么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0249af(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                    }
                } catch (Exception e) {
                    AlertDialog.Builder builder2 = new AlertDialog.Builder(this.f786c);
                    builder2.setCancelable(true);
                    builder2.setTitle("提示");
                    builder2.setMessage("没有手机存储的读取权限，需要在手机设置里打开APP的存储权限。");
                    builder2.setPositiveButton("确定", new DialogInterfaceOnClickListenerC0248ae(this));
                    builder2.show();
                    return;
                }
                break;
            case R.id.yjjy /* 2131099682 */:
                if (MyApplication.f617n.gu_id > 0) {
                    startActivity(new Intent(this.f786c, (Class<?>) SuggestionListActivity.class));
                } else {
                    Toast.makeText(this.f786c, "尚未登录", 0).show();
                }
                break;
            case R.id.faq /* 2131099683 */:
                Intent intent2 = new Intent(this.f786c, (Class<?>) Browser.class);
                intent2.putExtra("url", "file:///android_asset/faq.html");
                intent2.putExtra("title", "常见问题列表");
                intent2.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
                startActivity(intent2);
                break;
            case R.id.aboutauthor /* 2131099684 */:
                Intent intent3 = new Intent(this.f786c, (Class<?>) Browser.class);
                intent3.putExtra("url", "file:///android_asset/aboutauthor.html");
                intent3.putExtra("title", "来自作者的一封信");
                intent3.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
                startActivity(intent3);
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f785b = (MyApplication) getApplicationContext();
        this.f786c = m745a();
        this.f797n = MyApplication.f545a.widthPixels / 4;
        setContentView(R.layout.acitivity_setting);
        this.f787d = (LinearLayout) findViewById(R.id.background);
        this.f788e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f789f = (TextView) findViewById(R.id.titlebar_center);
        this.f789f.setText("设  置");
        this.f789f.setVisibility(0);
        this.f790g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f790g.setVisibility(4);
        this.f791h = (Button) findViewById(R.id.titlebar_right);
        this.f791h.setBackgroundResource(this.f785b.m759c().f2041d);
        this.f791h.setText(ConstantsUI.PREF_FILE_PATH);
        this.f791h.setVisibility(8);
        this.f792i = (Button) findViewById(R.id.button1);
        this.f792i.setOnClickListener(this);
        this.f793j = (TextView) findViewById(R.id.textViewLogout);
        this.f793j.setOnClickListener(this);
        this.f794k = (LinearLayout) findViewById(R.id.relativeLayout1);
        this.f795l = (ImageView) findViewById(R.id.imageView1);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f795l.getLayoutParams();
        layoutParams.width = this.f797n;
        layoutParams.height = this.f797n;
        this.f795l.setLayoutParams(layoutParams);
        this.f795l.setOnClickListener(this);
        this.f796m = (TextView) findViewById(R.id.textViewName);
        findViewById(R.id.textViewsignup).setOnClickListener(this);
        findViewById(R.id.textViewScore).setOnClickListener(this);
        findViewById(R.id.textViewRepass).setOnClickListener(this);
        findViewById(R.id.TextViewchzt).setOnClickListener(this);
        findViewById(R.id.TextViewgrammer).setOnClickListener(this);
        findViewById(R.id.TextViewtz).setOnClickListener(this);
        this.f798o = (TextView) findViewById(R.id.TextViewtz);
        findViewById(R.id.TextViewwordcard).setOnClickListener(this);
        findViewById(R.id.TextViewmynote).setOnClickListener(this);
        findViewById(R.id.TextViewmytyc).setOnClickListener(this);
        findViewById(R.id.BtClearHis).setOnClickListener(this);
        findViewById(R.id.BtClearBook).setOnClickListener(this);
        findViewById(R.id.BtnDownloadclear).setOnClickListener(this);
        findViewById(R.id.BtnDAutoRead).setOnClickListener(this);
        if (MyApplication.f546b.getInt("AUTO_WORD_SOUND", 1) == 1) {
            ((TextView) findViewById(R.id.BtnDAutoRead)).setText("背单词自动发音(已打开)");
        } else {
            ((TextView) findViewById(R.id.BtnDAutoRead)).setText("背单词自动发音(已关闭)");
        }
        findViewById(R.id.BtnLoadPicture).setOnClickListener(this);
        if (MyApplication.f546b.getInt("AUTO_LOAD_PICTURE", 1) == 1) {
            ((TextView) findViewById(R.id.BtnLoadPicture)).setText("加载图片(已打开)");
        } else {
            ((TextView) findViewById(R.id.BtnLoadPicture)).setText("加载图片(已关闭)");
        }
        findViewById(R.id.BtnAutoAddWord).setOnClickListener(this);
        if (MyApplication.f546b.getInt("AUTO_ADD_WORD", 1) == 1) {
            ((TextView) findViewById(R.id.BtnAutoAddWord)).setText("查词时自动加入生词本(已打开)");
        } else {
            ((TextView) findViewById(R.id.BtnAutoAddWord)).setText("查词时自动加入生词本(已关闭)");
        }
        findViewById(R.id.share).setOnClickListener(this);
        findViewById(R.id.yjjy).setOnClickListener(this);
        findViewById(R.id.faq).setOnClickListener(this);
        findViewById(R.id.aboutauthor).setOnClickListener(this);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.RadioGroup01);
        for (int i = 0; i < radioGroup.getChildCount(); i++) {
            radioGroup.getChildAt(i).setId(i + 1);
        }
        radioGroup.setOnCheckedChangeListener(this);
        TextView textView = (TextView) findViewById(R.id.Readme);
        StringBuilder sb = new StringBuilder();
        sb.append("系统词汇:").append(this.f785b.m760d().f1958k).append("条\n\n");
        sb.append("词根词缀:").append(C0495b.f1996f).append("条\n\n");
        try {
            sb.append("version:").append(C0217a.m727a((Activity) this));
        } catch (Exception e) {
            sb.append("version:").append("0.0.0");
        }
        textView.setText(sb.toString());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case 1:
                this.f785b.m759c().m1387c(MyApplication.f546b);
                this.f787d.setBackgroundResource(this.f785b.m759c().m1380a());
                break;
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.clear();
        menu.add(0, 1, 0, this.f785b.m759c().m1380a() == R.color.gray ? "普通模式" : "护眼模式");
        return true;
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m929b();
        this.f787d.setBackgroundResource(this.f785b.m759c().m1380a());
        this.f788e.setBackgroundResource(this.f785b.m759c().f2039b);
        this.f792i.setBackgroundResource(this.f785b.m759c().f2041d);
        if (this.f785b.m759c().m1385b()) {
            ((TextView) findViewById(R.id.TextViewchzt)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.TextViewgrammer)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.TextViewtz)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.TextViewwordcard)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.TextViewmynote)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.BtClearHis)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.BtClearBook)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.BtnDownloadclear)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.BtnDAutoRead)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.BtnLoadPicture)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.BtnAutoAddWord)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.share)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.yjjy)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.faq)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.aboutauthor)).setTextColor(-3355444);
            ((TextView) findViewById(R.id.Readme)).setTextColor(-3355444);
        } else {
            ((TextView) findViewById(R.id.TextViewchzt)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewgrammer)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewtz)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewwordcard)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.TextViewmynote)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtClearHis)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtClearBook)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtnDownloadclear)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtnDAutoRead)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.BtnAutoAddWord)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.share)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.yjjy)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.faq)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.aboutauthor)).setTextColor(-16777216);
            ((TextView) findViewById(R.id.Readme)).setTextColor(-16777216);
        }
        if (MyApplication.f546b.getInt("GetNewestNotice_lastId1", 0) > MyApplication.f546b.getInt("GetNewestNotice_lastId2", 0)) {
            this.f798o.setTextColor(-65536);
            return;
        }
        if (System.currentTimeMillis() - MyApplication.f546b.getLong("GetNewestNotice_lastTime", 0L) > 600000) {
            m933d();
        }
    }
}
