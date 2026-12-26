package x9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends x8.a {
    public static final Parcelable.Creator<e> CREATOR = new q8.d(27);
    public final u C;
    public long D;
    public u E;
    public final long F;
    public final u G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c4 f35445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f35448f;

    public e(String str, String str2, c4 c4Var, long j, boolean z2, String str3, u uVar, long j10, u uVar2, long j11, u uVar3) {
        this.f35443a = str;
        this.f35444b = str2;
        this.f35445c = c4Var;
        this.f35446d = j;
        this.f35447e = z2;
        this.f35448f = str3;
        this.C = uVar;
        this.D = j10;
        this.E = uVar2;
        this.F = j11;
        this.G = uVar3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f35443a);
        cf.g1.D(parcel, 3, this.f35444b);
        cf.g1.C(parcel, 4, this.f35445c, i4);
        long j = this.f35446d;
        cf.g1.J(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z2 = this.f35447e;
        cf.g1.J(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        cf.g1.D(parcel, 7, this.f35448f);
        cf.g1.C(parcel, 8, this.C, i4);
        long j10 = this.D;
        cf.g1.J(parcel, 9, 8);
        parcel.writeLong(j10);
        cf.g1.C(parcel, 10, this.E, i4);
        cf.g1.J(parcel, 11, 8);
        parcel.writeLong(this.F);
        cf.g1.C(parcel, 12, this.G, i4);
        cf.g1.L(parcel, iK);
    }

    public e(e eVar) {
        w8.z.h(eVar);
        this.f35443a = eVar.f35443a;
        this.f35444b = eVar.f35444b;
        this.f35445c = eVar.f35445c;
        this.f35446d = eVar.f35446d;
        this.f35447e = eVar.f35447e;
        this.f35448f = eVar.f35448f;
        this.C = eVar.C;
        this.D = eVar.D;
        this.E = eVar.E;
        this.F = eVar.F;
        this.G = eVar.G;
    }
}
