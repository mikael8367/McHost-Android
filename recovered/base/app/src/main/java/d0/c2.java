package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.p000firebaseauthapi.f f18993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.p000firebaseauthapi.f f18994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f18996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18997e;

    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    public final void a(g2.u uVar) {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar;
        a2.g gVar = uVar.f21872a;
        this.f18997e = false;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = this.f18993a;
        if (uVar.equals(fVar2 != null ? (g2.u) fVar2.f16407c : null)) {
            return;
        }
        String str = gVar.f79a;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar3 = this.f18993a;
        if (kotlin.jvm.internal.m.a(str, fVar3 != null ? ((g2.u) fVar3.f16407c).f21872a.f79a : null)) {
            com.google.android.gms.internal.p000firebaseauthapi.f fVar4 = this.f18993a;
            if (fVar4 == null) {
                return;
            }
            fVar4.f16407c = uVar;
            return;
        }
        this.f18993a = new com.google.android.gms.internal.p000firebaseauthapi.f(8, this.f18993a, uVar);
        this.f18994b = null;
        int length = gVar.f79a.length() + this.f18995c;
        this.f18995c = length;
        if (length > 100000) {
            com.google.android.gms.internal.p000firebaseauthapi.f fVar5 = this.f18993a;
            if ((fVar5 != null ? (com.google.android.gms.internal.p000firebaseauthapi.f) fVar5.f16406b : null) == null) {
                return;
            }
            while (true) {
                if (fVar5 == null) {
                    fVar = null;
                } else {
                    com.google.android.gms.internal.p000firebaseauthapi.f fVar6 = (com.google.android.gms.internal.p000firebaseauthapi.f) fVar5.f16406b;
                    if (fVar6 != null) {
                        fVar = (com.google.android.gms.internal.p000firebaseauthapi.f) fVar6.f16406b;
                    } else {
                        fVar = null;
                    }
                }
                if (fVar == null) {
                    break;
                } else {
                    fVar5 = (com.google.android.gms.internal.p000firebaseauthapi.f) fVar5.f16406b;
                }
            }
            if (fVar5 == null) {
                return;
            }
            fVar5.f16406b = null;
        }
    }
}
