package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cq implements eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f6965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6966b;

    public cq(qp qpVar, WeakReference weakReference, String str) {
        this.f6965a = weakReference;
        this.f6966b = str;
        Objects.requireNonNull(qpVar);
    }

    @Override // com.google.android.gms.internal.ads.eq
    public final void a(JSONObject jSONObject) {
        my myVar = (my) this.f6965a.get();
        if (myVar != null) {
            myVar.b(jSONObject);
            return;
        }
        se0 se0Var = u7.k.C.f33314h.f7772i;
        if (se0Var != null) {
            bc0 bc0VarA = se0Var.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "rl_gc_cleanup");
            bc0VarA.v("fn", this.f6966b);
            bc0VarA.y();
        }
    }

    @Override // com.google.android.gms.internal.ads.eq
    public final void zzb(String str) {
        my myVar = (my) this.f6965a.get();
        if (myVar != null) {
            myVar.c(new ur(str, 0));
            return;
        }
        se0 se0Var = u7.k.C.f33314h.f7772i;
        if (se0Var != null) {
            bc0 bc0VarA = se0Var.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "rl_gc_cleanup");
            bc0VarA.v("fn", this.f6966b);
            bc0VarA.y();
        }
    }
}
