package com.ghosun.dict.activity;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: renamed from: com.ghosun.dict.activity.co */
/* JADX INFO: loaded from: classes.dex */
class ActionModeCallbackC0312co implements ActionMode.Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1680a;

    ActionModeCallbackC0312co(WordCardExamActivity wordCardExamActivity) {
        this.f1680a = wordCardExamActivity;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
