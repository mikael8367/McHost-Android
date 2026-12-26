package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.c1;
import com.google.android.gms.internal.measurement.va;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f5984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5986d;

    public c0(int i4, TaskCompletionSource taskCompletionSource) {
        super(i4);
        this.f5984b = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void a(Status status) {
        this.f5984b.trySetException(new com.google.android.gms.common.api.e(status));
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void b(Exception exc) {
        this.f5984b.trySetException(exc);
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final /* bridge */ /* synthetic */ void c(n nVar, boolean z2) {
        int i4 = this.f5985c;
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void d(p pVar) throws DeadObjectException {
        try {
            k(pVar);
        } catch (DeadObjectException e10) {
            a(e0.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(e0.e(e11));
        } catch (RuntimeException e12) {
            this.f5984b.trySetException(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final v8.d[] f(p pVar) {
        switch (this.f5985c) {
            case 0:
                return (v8.d[]) ((y) this.f5986d).f6054a.f6058c;
            default:
                y yVar = (y) pVar.f6029f.get((i) this.f5986d);
                if (yVar == null) {
                    return null;
                }
                return (v8.d[]) yVar.f6054a.f6058c;
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final boolean g(p pVar) {
        switch (this.f5985c) {
            case 0:
                return ((y) this.f5986d).f6054a.f6056a;
            default:
                y yVar = (y) pVar.f6029f.get((i) this.f5986d);
                return yVar != null && yVar.f6054a.f6056a;
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final int h(p pVar) {
        switch (this.f5985c) {
            case 0:
                return 0;
            default:
                return ((y) pVar.f6029f.get((i) this.f5986d)) != null ? 0 : -1;
        }
    }

    public final void k(p pVar) {
        switch (this.f5985c) {
            case 0:
                y yVar = (y) this.f5986d;
                z zVar = yVar.f6054a;
                ((k9.e) ((j) zVar.f6059d).f6008b).accept(pVar.f6025b, this.f5984b);
                i iVar = (i) ((v8.j) zVar.f6057b).f34218b;
                if (iVar != null) {
                    pVar.f6029f.put(iVar, yVar);
                }
                break;
            default:
                y yVar2 = (y) pVar.f6029f.remove((i) this.f5986d);
                if (yVar2 == null) {
                    this.f5984b.trySetResult(Boolean.FALSE);
                } else {
                    com.google.android.gms.common.api.c cVar = pVar.f6025b;
                    ((c1) ((j) yVar2.f6055b.f30337b).f6009c).getClass();
                    int i4 = va.H;
                    ((v8.j) yVar2.f6054a.f6057b).f34218b = null;
                }
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c0(i iVar, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.f5985c = 1;
        this.f5986d = iVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c0(y yVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.f5985c = 0;
        this.f5986d = yVar;
    }

    private final /* bridge */ /* synthetic */ void i(n nVar, boolean z2) {
    }

    private final /* bridge */ /* synthetic */ void j(n nVar, boolean z2) {
    }
}
