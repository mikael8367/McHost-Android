package za;

import android.text.TextUtils;
import android.util.Log;
import cf.nj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends nj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f37106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ab.d f37107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f37108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f37109i;

    public v(FirebaseAuth firebaseAuth, boolean z2, ab.d dVar, c cVar) {
        this.f37106f = z2;
        this.f37107g = dVar;
        this.f37108h = cVar;
        this.f37109i = firebaseAuth;
    }

    @Override // cf.nj
    public final Task z(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        }
        boolean z2 = this.f37106f;
        c cVar = this.f37108h;
        FirebaseAuth firebaseAuth = this.f37109i;
        if (!z2) {
            com.google.android.gms.internal.p000firebaseauthapi.f fVar = firebaseAuth.f18328e;
            ra.e eVar = firebaseAuth.f18324a;
            f fVar2 = new f(firebaseAuth);
            fVar.getClass();
            com.google.android.gms.internal.p000firebaseauthapi.o oVar = new com.google.android.gms.internal.p000firebaseauthapi.o(cVar, str, 1);
            oVar.e(eVar);
            oVar.f16994e = fVar2;
            return fVar.r(oVar);
        }
        com.google.android.gms.internal.p000firebaseauthapi.f fVar3 = firebaseAuth.f18328e;
        ra.e eVar2 = firebaseAuth.f18324a;
        ab.d dVar = this.f37107g;
        w8.z.h(dVar);
        e eVar3 = new e(firebaseAuth, 0);
        fVar3.getClass();
        com.google.android.gms.internal.p000firebaseauthapi.o oVar2 = new com.google.android.gms.internal.p000firebaseauthapi.o(cVar, str, 0);
        oVar2.e(eVar2);
        oVar2.f16993d = dVar;
        oVar2.f16994e = eVar3;
        oVar2.f16995f = eVar3;
        return fVar3.r(oVar2);
    }
}
