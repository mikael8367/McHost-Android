package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd implements pa.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17253b;

    public /* synthetic */ gd(Object obj, int i4) {
        this.f17252a = i4;
        this.f17253b = obj;
    }

    @Override // pa.z
    public final ListenableFuture apply(Object obj) throws IOException {
        switch (this.f17252a) {
            case 0:
                ld ldVar = (ld) this.f17253b;
                int i4 = ((xb) obj).f17795a;
                if ((i4 == 29501 || i4 == 29537 || i4 == 29538 || i4 == 29539 || i4 == 29540 || i4 == 29541 || i4 == 29542 || i4 == 29543 || i4 == 29544) && !ldVar.f17425h.u()) {
                    ldVar.b();
                }
                return pa.p0.f29868b;
            case 1:
                final k9.e eVar = (k9.e) this.f17253b;
                final ce ceVar = (ce) obj;
                eVar.getClass();
                Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.ae
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ce ceVar2 = ceVar;
                        k9.e eVar2 = eVar;
                        ib ibVar = (ib) eVar2.f25506b;
                        d6 d6Var = new d6(7);
                        try {
                            ne neVar = (ne) ibVar.f17329f.get();
                            Uri uri = (Uri) eVar2.f25507c;
                            d6 d6Var2 = new d6(ceVar2);
                            d6Var2.f17114c = new d6[]{d6Var};
                            return null;
                        } catch (IOException | RuntimeException e10) {
                            za.g(Level.WARNING, ibVar.a(), e10, "Failed to update snapshot for %s flags may be stale.", (String) eVar2.f25508d);
                            return null;
                        }
                    }
                };
                pa.s0 s0VarA = ((ib) eVar.f25506b).a();
                pa.z0 z0Var = new pa.z0(callable);
                ((pa.v0) s0VarA).execute(z0Var);
                return z0Var;
            case 2:
                return pa.m0.e((ListenableFuture) ((fe) this.f17253b).f17186e.get());
            case 3:
                return pa.m0.d(((jd) this.f17253b).apply(obj));
            case 4:
                return ((ff) this.f17253b).f17195e.v();
            default:
                IOException iOException = (IOException) this.f17253b;
                iOException.addSuppressed((IOException) obj);
                throw iOException;
        }
    }
}
