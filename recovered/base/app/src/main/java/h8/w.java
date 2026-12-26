package h8;

import com.google.android.gms.internal.ads.qe0;
import com.google.android.gms.internal.ads.z90;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w implements z90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qe0 f23222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f23223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23224c;

    public w(qe0 qe0Var, v vVar, String str) {
        this.f23222a = qe0Var;
        this.f23223b = vVar;
        this.f23224c = str;
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void a(m mVar) {
        if (mVar == null) {
            return;
        }
        v vVar = this.f23223b;
        String str = this.f23224c;
        qe0 qe0Var = this.f23222a;
        String str2 = mVar.f23178b;
        synchronized (vVar) {
            u7.k.C.f33316k.getClass();
            vVar.f23217e.put(str, new u(Long.valueOf(System.currentTimeMillis()), str2, new HashSet()));
            vVar.b();
            vVar.c(qe0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void n(String str) {
    }
}
