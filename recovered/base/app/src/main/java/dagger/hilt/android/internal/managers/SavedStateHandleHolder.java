package dagger.hilt.android.internal.managers;

import android.os.Bundle;
import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.internal.Preconditions;
import l4.c;
import l4.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class SavedStateHandleHolder {
    private c extras;
    private q0 handle;
    private final boolean isComponentActivity;

    public SavedStateHandleHolder(c cVar) {
        this.isComponentActivity = cVar != null;
        this.extras = cVar;
    }

    public void clear() {
        this.extras = null;
    }

    public q0 getSavedStateHandle() {
        ThreadUtil.ensureMainThread();
        Preconditions.checkState(this.isComponentActivity, "Activity that does not extend ComponentActivity cannot use SavedStateHandle", new Object[0]);
        q0 q0Var = this.handle;
        if (q0Var != null) {
            return q0Var;
        }
        Preconditions.checkNotNull(this.extras, "The first access to SavedStateHandle should happen between super.onCreate() and super.onDestroy()");
        d dVar = new d(this.extras);
        dVar.f26538a.put(t0.f1503c, Bundle.EMPTY);
        this.extras = dVar;
        q0 q0VarD = t0.d(dVar);
        this.handle = q0VarD;
        this.extras = null;
        return q0VarD;
    }

    public boolean isInvalid() {
        return this.handle == null && this.extras == null;
    }

    public void setExtras(c cVar) {
        Preconditions.checkState(this.isComponentActivity, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
        if (this.handle != null) {
            return;
        }
        this.extras = cVar;
    }
}
