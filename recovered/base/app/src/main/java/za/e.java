package za;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ab.h, ab.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f37075b;

    public e(FirebaseAuth firebaseAuth, int i4) {
        this.f37074a = i4;
        switch (i4) {
            case 1:
                this.f37075b = firebaseAuth;
                break;
            default:
                Objects.requireNonNull(firebaseAuth);
                this.f37075b = firebaseAuth;
                break;
        }
    }

    @Override // ab.u
    public final void a(p0 p0Var, ab.d dVar) {
        switch (this.f37074a) {
            case 0:
                w8.z.h(p0Var);
                w8.z.h(dVar);
                dVar.f332a = p0Var;
                FirebaseAuth firebaseAuth = this.f37075b;
                firebaseAuth.getClass();
                FirebaseAuth.h(firebaseAuth, dVar, p0Var, true, true);
                break;
            default:
                FirebaseAuth firebaseAuth2 = this.f37075b;
                firebaseAuth2.getClass();
                FirebaseAuth.h(firebaseAuth2, dVar, p0Var, true, true);
                break;
        }
    }

    @Override // ab.h
    public final void b(Status status) {
        switch (this.f37074a) {
            case 0:
                int i4 = status.f5938a;
                if (i4 == 17011 || i4 == 17021 || i4 == 17005 || i4 == 17091) {
                    this.f37075b.d();
                }
                break;
            default:
                int i10 = status.f5938a;
                if (i10 == 17011 || i10 == 17021 || i10 == 17005) {
                    this.f37075b.d();
                }
                break;
        }
    }
}
