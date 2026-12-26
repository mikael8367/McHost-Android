package q8;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.HashMap;
import java.util.HashSet;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f30365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Account f30370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f30372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f30373i;

    public b() {
        this.f30365a = new HashSet();
        this.f30372h = new HashMap();
    }

    public b(GoogleSignInOptions googleSignInOptions) {
        this.f30365a = new HashSet();
        this.f30372h = new HashMap();
        z.h(googleSignInOptions);
        this.f30365a = new HashSet(googleSignInOptions.f5921b);
        this.f30366b = googleSignInOptions.f5924e;
        this.f30367c = googleSignInOptions.f5925f;
        this.f30368d = googleSignInOptions.f5923d;
        this.f30369e = googleSignInOptions.C;
        this.f30370f = googleSignInOptions.f5922c;
        this.f30371g = googleSignInOptions.D;
        this.f30372h = GoogleSignInOptions.f(googleSignInOptions.E);
        this.f30373i = googleSignInOptions.F;
    }
}
