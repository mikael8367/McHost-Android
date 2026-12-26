package w8;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends e implements com.google.android.gms.common.api.c {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Set f34784z;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, Looper looper, int i4, v7.n nVar, com.google.android.gms.common.api.j jVar, com.google.android.gms.common.api.k kVar, int i10) {
        l0 l0VarA = l0.a(context);
        v8.e eVar = v8.e.f34207e;
        z.h(jVar);
        z.h(kVar);
        super(context, looper, l0VarA, eVar, i4, new l(jVar), new l(kVar), (String) nVar.f34146d);
        Set set = (Set) nVar.f34144b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f34784z = set;
    }

    @Override // w8.e
    public final Account g() {
        return null;
    }

    @Override // w8.e
    public final Executor i() {
        return null;
    }

    @Override // w8.e
    public final Set l() {
        return this.f34784z;
    }
}
