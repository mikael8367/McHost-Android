package za;

import android.text.TextUtils;
import android.util.Log;
import cf.nj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends nj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f37110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f37111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ab.d f37112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f37113i;
    public final /* synthetic */ String j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f37114k;

    public w(FirebaseAuth firebaseAuth, String str, boolean z2, ab.d dVar, String str2, String str3) {
        this.f37110f = str;
        this.f37111g = z2;
        this.f37112h = dVar;
        this.f37113i = str2;
        this.j = str3;
        this.f37114k = firebaseAuth;
    }

    @Override // cf.nj
    public final Task z(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f37110f;
        if (zIsEmpty) {
            Log.i("FirebaseAuth", "Logging in as " + str2 + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email " + str2);
        }
        boolean z2 = this.f37111g;
        String str3 = this.j;
        String str4 = this.f37113i;
        FirebaseAuth firebaseAuth = this.f37114k;
        if (!z2) {
            com.google.android.gms.internal.p000firebaseauthapi.f fVar = firebaseAuth.f18328e;
            ra.e eVar = firebaseAuth.f18324a;
            f fVar2 = new f(firebaseAuth);
            fVar.getClass();
            com.google.android.gms.internal.p000firebaseauthapi.k kVar = new com.google.android.gms.internal.p000firebaseauthapi.k(2, str2, str4, str3, str);
            kVar.e(eVar);
            kVar.f16994e = fVar2;
            return fVar.r(kVar);
        }
        com.google.android.gms.internal.p000firebaseauthapi.f fVar3 = firebaseAuth.f18328e;
        ra.e eVar2 = firebaseAuth.f18324a;
        ab.d dVar = this.f37112h;
        w8.z.h(dVar);
        e eVar3 = new e(firebaseAuth, 0);
        fVar3.getClass();
        com.google.android.gms.internal.p000firebaseauthapi.k kVar2 = new com.google.android.gms.internal.p000firebaseauthapi.k(1, str2, str4, str3, str);
        kVar2.e(eVar2);
        kVar2.f16993d = dVar;
        kVar2.f16994e = eVar3;
        kVar2.f16995f = eVar3;
        return fVar3.r(kVar2);
    }
}
