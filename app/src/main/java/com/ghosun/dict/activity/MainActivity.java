package com.ghosun.dict.activity;

import android.app.AlertDialog;
import android.app.LocalActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.view.InterfaceC0136bq;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.android.ui.BaseActivity;
import com.android.ui.C0219a;
import com.android.ui.MyViewPager;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.p013a.C0204e;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends BaseActivity implements InterfaceC0136bq, View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: b */
    public static MainActivity f767b;

    /* JADX INFO: renamed from: d */
    private Context f769d;

    /* JADX INFO: renamed from: f */
    private String f771f;

    /* JADX INFO: renamed from: g */
    private RadioGroup f772g;

    /* JADX INFO: renamed from: c */
    LocalActivityManager f768c = null;

    /* JADX INFO: renamed from: e */
    private MyViewPager f770e = null;

    /* JADX INFO: renamed from: a */
    private void m920a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        View decorView = this.f768c.startActivity(canonicalName, new Intent(this.f769d, (Class<?>) cls)).getDecorView();
        MyViewPager.MyPagerAdapter myPagerAdapter = this.f770e.f609d;
        MyViewPager myViewPager = this.f770e;
        myViewPager.getClass();
        myPagerAdapter.m747a(new C0219a(myViewPager, canonicalName, decorView));
    }

    @Override // android.support.v4.view.InterfaceC0136bq
    /* JADX INFO: renamed from: a */
    public void mo316a(int i) {
        this.f772g.check(i);
    }

    @Override // android.support.v4.view.InterfaceC0136bq
    /* JADX INFO: renamed from: a */
    public void mo317a(int i, float f, int i2) {
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    /* JADX INFO: renamed from: b */
    public void m921b() {
        MyApplication myApplication = (MyApplication) getApplicationContext();
        this.f772g.setBackgroundResource(myApplication.m759c().f2040c);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        c0500f.m1391a(myApplication.m759c().f2039b);
    }

    @Override // android.support.v4.view.InterfaceC0136bq
    /* JADX INFO: renamed from: b */
    public void mo318b(int i) {
    }

    /* JADX INFO: renamed from: c */
    public void m922c(int i) {
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        String str = ((C0219a) this.f770e.f609d.f611a.get(i)).f614a;
        if (C0204e.m665a(this.f771f, str)) {
            return;
        }
        if (!C0204e.m666a(this.f771f) && (baseActivity2 = (BaseActivity) this.f768c.getActivity(this.f771f)) != null) {
            baseActivity2.mo746a(new Object[0]);
            baseActivity2.onPause();
        }
        this.f770e.setCurrentItem(i);
        this.f771f = str;
        if (C0204e.m666a(this.f771f) || (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) == null) {
            return;
        }
        baseActivity.mo746a(new Object[0]);
        baseActivity.onResume();
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        BaseActivity baseActivity;
        super.onActivityResult(i, i2, intent);
        if (C0204e.m666a(this.f771f) || (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) == null) {
            return;
        }
        baseActivity.onActivityResult(i, i2, intent);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        if (MyApplication.f546b.getInt("GetNewestNotice_lastId1", 0) > MyApplication.f546b.getInt("GetNewestNotice_lastId2", 0)) {
            ((TextView) findViewById(R.id.textViewNotice)).setVisibility(0);
        }
        m922c(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.textViewNotice /* 2131099725 */:
                ((TextView) findViewById(R.id.textViewNotice)).setVisibility(8);
                startActivity(new Intent(this.f769d, (Class<?>) NoticesActivity.class));
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        f767b = this;
        this.f769d = m745a();
        setContentView(R.layout.activity_main);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        c0500f.m1391a(((MyApplication) getApplicationContext()).m759c().f2039b);
        this.f768c = new LocalActivityManager(this, true);
        this.f768c.dispatchCreate(bundle);
        this.f770e = (MyViewPager) findViewById(R.id.viewpage);
        m920a(MainWordDictActivity.class);
        m920a(MainEtymaDictActivity.class);
        m920a(MainWordBookActivity.class);
        m920a(MainWordCardActivity.class);
        m920a(MainSettingActivity.class);
        this.f772g = (RadioGroup) findViewById(R.id.RGTabBar);
        int childCount = this.f772g.getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (i2 < childCount) {
            View childAt = this.f772g.getChildAt(i2);
            if (childAt instanceof RadioButton) {
                ((RadioButton) childAt).setId(i3);
                i = i3 + 1;
            } else {
                i = i3;
            }
            i2++;
            i3 = i;
        }
        this.f770e.setCurrentItem(0);
        this.f771f = MainWordDictActivity.class.getCanonicalName();
        ((RadioButton) this.f772g.findViewById(0)).setChecked(true);
        this.f772g.setOnCheckedChangeListener(this);
        this.f770e.setOnPageChangeListener(this);
        if (MyApplication.f546b.getInt("FIRST_LOAD", 0) == 0) {
            new AlertDialog.Builder(this).setTitle("隐私政策").setMessage("关于【词根词缀字典】与隐私的声明\n更新日期：2022年4月26日\n\n【词根词缀字典】是由【高伟东（以下简称我或我们）】为您提供英语单词的词根分解及背诵的应用。我非常重视您的个人信息和隐私保护，将会按照法律要求和业界成熟的安全标准，为您的个人信息提供相应的安全保护措施。\n\n1 我如何收集和使用您的个人信息\n\n我们将通过【词根词缀字典】为您提供下述业务功能，在您使用相关业务功能的过程中，我们会处理下列提供功能所必需的信息，以便履行我的义务。若您不提供相关信息，会影响到您使用本应用的相关功能。\n\n【帐号登录】\n\n您可以使用帐号登录“词根词缀字典”，我会使用您的注册手机号和密码等信息来认证您的身份、管理您的数据。\n\n您登录后会在您的个人中心展示您注册的名称和头像。在展示和保存您的单词笔记以及生词本、背单词记录时需要使用您的注册信息。\n\n【单词笔记】\n\n当您在“词根词缀字典”编辑单词笔记时，服务器会保存您的笔记并提供给您浏览。\n\n【生词本】\n\n如果您将单词放入生词本后，您可以手动备份或恢复生词本。\n\n【背单词】\n\n您的背单词记录会保存在设备中，来方便您下次复习。\n\n2 对未成年人的保护\n\n我们非常重视对未成年人个人信息的保护，将严格按照国家法律法规要求对未成年人提供服务并对未成年人提供保护。如果您是未成年人，需要您的父母或其他监护人同意您使用本应用并同意相关应用的服务条款。父母或其他监护人也应采取适当的预防措施来保护未成年人，包括监督其对本应用的使用。\n\n3 与第三方共享\n\n您的所有隐私信息不与第三方分享。\n\n4 管理您的个人信息\n\n我非常尊重您对个人信息的关注，并为您提供了以下数据主体权利及选择。\n\n4.1 信息访问\n\n您在登录后，可以设置里展示您的账号（手机号）、用户名和头像。\n\n4.2 信息更正\n\n您可以在登录后修改您的密码。\n\n4.3隐私相关功能设置\n\n您的个人资料不会对第三方展示。\n\n4.4撤销同意\n\n如您对您的数据主体权利有进一步要求或存在任何疑问、意见或建议，可通过本声明中“如何联系我们”章节中所述方式与我们取得联系，并行使您的相关权利。\n\n5 信息存储地点及期限\n\n上述信息将会传输并保存至中华人民共和国境内的服务器。\n\n我们仅在实现本声明所述目的所必需的时间内保留您的个人信息，并在超出下述保留时间后删除或匿名化处理您的个人信息，除非法律法规另有要求。\n\n当您注销帐号后，我们将及时删除您的帐号信息、问题反馈信息等所有相关内容。\n\n此外，当我们的产品或服务发生停止运营的情形时，我们将以推送通知、公告等形式通知您，并在合理的期限内删除您的个人信息或进行匿名化处理。\n\n6 如何联系我们\n\n我是本应用的开发者【高伟东】，您可以通过我的邮箱179953518@qq.com联系我，我会尽快处理并回复。\n\n如果您对我的回复不满意，特别是当我的个人信息处理行为损害了您的合法权益时，您还可以通过向有管辖权的人民法院提起诉讼、向行业自律协会或政府相关管理机构投诉等外部途径进行解决。您也可以向我们了解可能适用的相关投诉途径的信息。\n\n开发者：高伟东。").setPositiveButton("同意", new DialogInterfaceOnClickListenerC0440u(this)).setNegativeButton("拒绝", new DialogInterfaceOnClickListenerC0441v(this)).create().show();
        }
        TextView textView = (TextView) findViewById(R.id.textViewNotice);
        textView.setOnClickListener(this);
        if (MyApplication.f546b.getInt("GetNewestNotice_lastId1", 0) > MyApplication.f546b.getInt("GetNewestNotice_lastId2", 0)) {
            textView.setVisibility(0);
        }
        m921b();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f770e.f609d.m748d();
        this.f768c.removeAllActivities();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        BaseActivity baseActivity;
        switch (i) {
            case 4:
                new AlertDialog.Builder(this).setTitle("确定退出字典么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0442w(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                return false;
            default:
                if (!C0204e.m666a(this.f771f) && (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) != null) {
                    baseActivity.onKeyDown(keyEvent.getKeyCode(), keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        BaseActivity baseActivity;
        return (C0204e.m666a(this.f771f) || (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) == null) ? super.onOptionsItemSelected(menuItem) : baseActivity.onOptionsItemSelected(menuItem);
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onPause() {
        BaseActivity baseActivity;
        super.onPause();
        if (C0204e.m666a(this.f771f) || (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) == null) {
            return;
        }
        baseActivity.mo746a(new Object[0]);
        baseActivity.onPause();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        BaseActivity baseActivity;
        if (C0204e.m666a(this.f771f) || (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) == null) {
            return true;
        }
        return baseActivity.onPrepareOptionsMenu(menu);
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        BaseActivity baseActivity;
        super.onResume();
        if (this.f605a) {
            this.f605a = false;
        } else {
            if (C0204e.m666a(this.f771f) || (baseActivity = (BaseActivity) this.f768c.getActivity(this.f771f)) == null) {
                return;
            }
            baseActivity.mo746a(new Object[0]);
            baseActivity.onResume();
        }
    }
}
