package ab;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends x8.a implements za.t {
    public static final Parcelable.Creator<d> CREATOR = new b(2);
    public String C;
    public Boolean D;
    public e E;
    public boolean F;
    public za.z G;
    public n H;
    public List I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p0 f332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f337f;

    public d(ra.e eVar, ArrayList arrayList) {
        w8.z.h(eVar);
        eVar.a();
        this.f334c = eVar.f31527b;
        this.f335d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.C = CommonGetHeaderBiddingToken.HB_TOKEN_VERSION;
        l(arrayList);
    }

    @Override // za.t
    public final String d() {
        return this.f333b.f388b;
    }

    public final Task e(boolean z2) {
        return FirebaseAuth.getInstance(ra.e.e(this.f334c)).f(this, z2);
    }

    public final String f() {
        String str;
        Map map;
        p0 p0Var = this.f332a;
        if (p0Var == null || (str = p0Var.f16705b) == null || (map = (Map) l.a(str).f37081b.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    public final String g() {
        return this.f333b.f387a;
    }

    public final boolean h() {
        String str;
        Boolean bool = this.D;
        if (bool == null || bool.booleanValue()) {
            p0 p0Var = this.f332a;
            if (p0Var != null) {
                Map map = (Map) l.a(p0Var.f16705b).f37081b.get("firebase");
                str = map != null ? (String) map.get("sign_in_provider") : null;
            } else {
                str = "";
            }
            boolean z2 = true;
            if (this.f336e.size() > 1 || (str != null && str.equals("custom"))) {
                z2 = false;
            }
            this.D = Boolean.valueOf(z2);
        }
        return this.D.booleanValue();
    }

    public final Task i(g9.f fVar) {
        w8.z.h(fVar);
        return FirebaseAuth.getInstance(ra.e.e(this.f334c)).e(this, fVar);
    }

    public final Task j(za.u uVar) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(ra.e.e(this.f334c));
        firebaseAuth.getClass();
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = firebaseAuth.f18328e;
        ra.e eVar = firebaseAuth.f18324a;
        za.e eVar2 = new za.e(firebaseAuth, 0);
        fVar.getClass();
        com.google.android.gms.internal.p000firebaseauthapi.l lVar = new com.google.android.gms.internal.p000firebaseauthapi.l(uVar);
        lVar.e(eVar);
        lVar.f16993d = this;
        lVar.f16994e = eVar2;
        lVar.f16995f = eVar2;
        return fVar.r(lVar);
    }

    public final synchronized d l(List list) {
        try {
            w8.z.h(list);
            this.f336e = new ArrayList(list.size());
            this.f337f = new ArrayList(list.size());
            for (int i4 = 0; i4 < list.size(); i4++) {
                za.t tVar = (za.t) list.get(i4);
                if (tVar.d().equals("firebase")) {
                    this.f333b = (z) tVar;
                } else {
                    this.f337f.add(tVar.d());
                }
                this.f336e.add((z) tVar);
            }
            if (this.f333b == null) {
                this.f333b = (z) this.f336e.get(0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public final void m(ArrayList arrayList) {
        n nVar;
        if (arrayList.isEmpty()) {
            nVar = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                za.n nVar2 = (za.n) obj;
                if (nVar2 instanceof za.p) {
                    arrayList2.add((za.p) nVar2);
                } else if (nVar2 instanceof za.r) {
                    arrayList3.add((za.r) nVar2);
                }
            }
            nVar = new n(arrayList2, arrayList3);
        }
        this.H = nVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f332a, i4);
        g1.C(parcel, 2, this.f333b, i4);
        g1.D(parcel, 3, this.f334c);
        g1.D(parcel, 4, this.f335d);
        g1.H(parcel, 5, this.f336e);
        g1.F(parcel, 6, this.f337f);
        g1.D(parcel, 7, this.C);
        g1.u(parcel, 8, Boolean.valueOf(h()));
        g1.C(parcel, 9, this.E, i4);
        boolean z2 = this.F;
        g1.J(parcel, 10, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g1.C(parcel, 11, this.G, i4);
        g1.C(parcel, 12, this.H, i4);
        g1.H(parcel, 13, this.I);
        g1.L(parcel, iK);
    }
}
