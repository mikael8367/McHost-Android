package s4;

import androidx.lifecycle.q0;
import androidx.lifecycle.z0;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f31937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f31938b;

    public a(q0 q0Var) {
        UUID uuidRandomUUID = (UUID) q0Var.b("SaveableStateHolder_BackStackEntryKey");
        if (uuidRandomUUID == null) {
            uuidRandomUUID = UUID.randomUUID();
            q0Var.c(uuidRandomUUID, "SaveableStateHolder_BackStackEntryKey");
        }
        this.f31937a = uuidRandomUUID;
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        WeakReference weakReference = this.f31938b;
        if (weakReference == null) {
            kotlin.jvm.internal.m.l("saveableStateHolderRef");
            throw null;
        }
        u0.c cVar = (u0.c) weakReference.get();
        if (cVar != null) {
            cVar.d(this.f31937a);
        }
        WeakReference weakReference2 = this.f31938b;
        if (weakReference2 != null) {
            weakReference2.clear();
        } else {
            kotlin.jvm.internal.m.l("saveableStateHolderRef");
            throw null;
        }
    }
}
