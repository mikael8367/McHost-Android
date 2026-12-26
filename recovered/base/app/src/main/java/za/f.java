package za;

import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ab.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f37076a;

    public f(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.f37076a = firebaseAuth;
    }

    @Override // ab.u
    public final void a(p0 p0Var, ab.d dVar) {
        w8.z.h(p0Var);
        w8.z.h(dVar);
        dVar.f332a = p0Var;
        FirebaseAuth firebaseAuth = this.f37076a;
        firebaseAuth.getClass();
        FirebaseAuth.h(firebaseAuth, dVar, p0Var, true, false);
    }
}
