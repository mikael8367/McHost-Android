package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jd implements ka.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17365b;

    public /* synthetic */ jd(Object obj, int i4) {
        this.f17364a = i4;
        this.f17365b = obj;
    }

    @Override // ka.d
    public final Object apply(Object obj) {
        switch (this.f17364a) {
            case 0:
                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(((ld) this.f17365b).f17420c)), (Throwable) obj);
                return null;
            case 1:
                uc ucVar = (uc) obj;
                mf mfVar = qd.f17582a;
                String str = (String) this.f17365b;
                qc qcVar = (qc) ucVar.t(str, rc.u()).k();
                if (!Collections.unmodifiableList(((rc) qcVar.f17106b).t()).contains("")) {
                    qcVar.c();
                    ((rc) qcVar.f17106b).v("");
                }
                tc tcVar = (tc) ucVar.k();
                qcVar.c();
                ((rc) qcVar.f17106b).w("");
                rc rcVar = (rc) qcVar.f();
                tcVar.c();
                ((uc) tcVar.f17106b).v().put(str, rcVar);
                return (uc) tcVar.f();
            default:
                fe feVar = (fe) this.f17365b;
                pc pcVar = (pc) obj;
                d6 d6Var = new d6(7);
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                try {
                    try {
                        synchronized (fe.j) {
                            ne neVar = (ne) feVar.f17185d.get();
                            Uri uri = feVar.f17188g;
                            d6 d6Var2 = new d6(pcVar.t());
                            d6Var2.f17114c = new d6[]{d6Var};
                            neVar.a(uri, d6Var2);
                            feVar.f17189h = pcVar.t();
                            break;
                        }
                        synchronized (fe.f17181k) {
                            ne neVar2 = (ne) feVar.f17185d.get();
                            Uri uri2 = feVar.f17190i;
                            d6 d6Var3 = new d6(pcVar.u());
                            d6Var3.f17114c = new d6[]{d6Var};
                            neVar2.a(uri2, d6Var3);
                            pcVar.u();
                            break;
                        }
                        StrictMode.setThreadPolicy(threadPolicy);
                        return null;
                    } catch (IOException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicy);
                    throw th2;
                }
        }
    }
}
