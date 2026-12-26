package q8;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f30374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f30375b;

    public c(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f30375b = googleSignInAccount;
        this.f30374a = status;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status b() {
        return this.f30374a;
    }
}
