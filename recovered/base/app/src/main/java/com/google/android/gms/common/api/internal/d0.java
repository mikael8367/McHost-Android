package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f5988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zb.d f5989d;

    public d0(int i4, m mVar, TaskCompletionSource taskCompletionSource, zb.d dVar) {
        super(i4);
        this.f5988c = taskCompletionSource;
        this.f5987b = mVar;
        this.f5989d = dVar;
        if (i4 == 2 && mVar.f6019b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void a(Status status) {
        this.f5989d.getClass();
        this.f5988c.trySetException(w8.z.m(status));
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void b(Exception exc) {
        this.f5988c.trySetException(exc);
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void c(n nVar, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        Map map = nVar.f6023b;
        TaskCompletionSource taskCompletionSource = this.f5988c;
        map.put(taskCompletionSource, boolValueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new oa0(nVar, taskCompletionSource));
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void d(p pVar) throws DeadObjectException {
        TaskCompletionSource taskCompletionSource = this.f5988c;
        try {
            m mVar = this.f5987b;
            ((k) ((m) mVar.f6021d).f6021d).accept(pVar.f6025b, taskCompletionSource);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(e0.e(e11));
        } catch (RuntimeException e12) {
            taskCompletionSource.trySetException(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final v8.d[] f(p pVar) {
        return (v8.d[]) this.f5987b.f6018a;
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final boolean g(p pVar) {
        return this.f5987b.f6019b;
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final int h(p pVar) {
        return this.f5987b.f6020c;
    }
}
