package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r8.g f5978b;

    public b0(r8.g gVar) {
        super(1);
        this.f5978b = gVar;
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void a(Status status) {
        try {
            this.f5978b.w(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        try {
            this.f5978b.w(new Status(10, a4.a.j(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void c(n nVar, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        Map map = nVar.f6022a;
        r8.g gVar = this.f5978b;
        map.put(gVar, boolValueOf);
        gVar.o(new h0(nVar, gVar));
    }

    @Override // com.google.android.gms.common.api.internal.e0
    public final void d(p pVar) throws DeadObjectException {
        try {
            r8.g gVar = this.f5978b;
            com.google.android.gms.common.api.c cVar = pVar.f6025b;
            gVar.getClass();
            try {
                gVar.v(cVar);
            } catch (DeadObjectException e10) {
                gVar.w(new Status(8, e10.getLocalizedMessage(), null, null));
                throw e10;
            } catch (RemoteException e11) {
                gVar.w(new Status(8, e11.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e12) {
            b(e12);
        }
    }
}
