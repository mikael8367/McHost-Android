package r8;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends w8.h {
    public final GoogleSignInOptions A;

    public e(Context context, Looper looper, n nVar, GoogleSignInOptions googleSignInOptions, p pVar, p pVar2) {
        super(context, looper, 91, nVar, pVar, pVar2, 0);
        Set<Scope> set = (Set) nVar.f34144b;
        q8.b bVar = googleSignInOptions != null ? new q8.b(googleSignInOptions) : new q8.b();
        bVar.f30373i = l9.f.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = bVar.f30365a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        Scope scope2 = GoogleSignInOptions.K;
        HashSet hashSet2 = bVar.f30365a;
        if (hashSet2.contains(scope2)) {
            Scope scope3 = GoogleSignInOptions.J;
            if (hashSet2.contains(scope3)) {
                hashSet2.remove(scope3);
            }
        }
        if (bVar.f30368d && (bVar.f30370f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.I);
        }
        this.A = new GoogleSignInOptions(3, new ArrayList(hashSet2), bVar.f30370f, bVar.f30368d, bVar.f30366b, bVar.f30367c, bVar.f30369e, bVar.f30371g, bVar.f30372h, bVar.f30373i);
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 12451000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new k(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 4);
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
