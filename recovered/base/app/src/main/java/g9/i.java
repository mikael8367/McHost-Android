package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.ur;
import java.util.Arrays;
import q9.j0;
import q9.y0;
import s.f0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends x8.a {
    public static final Parcelable.Creator<i> CREATOR = new q(13);
    public final a C;
    public final String D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f22159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f22160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f22161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f22162f;

    public i(String str, String str2, byte[] bArr, d dVar, c cVar, e eVar, a aVar, String str3) {
        j0 j0VarI = bArr == null ? null : j0.i(bArr.length, bArr);
        boolean z2 = false;
        z.a("Must provide a response object.", (dVar != null && cVar == null && eVar == null) || (dVar == null && cVar != null && eVar == null) || (dVar == null && cVar == null && eVar != null));
        if (eVar != null || (str != null && j0VarI != null)) {
            z2 = true;
        }
        z.a("Must provide id and rawId if not an error response.", z2);
        this.f22157a = str;
        this.f22158b = str2;
        this.f22159c = j0VarI;
        this.f22160d = dVar;
        this.f22161e = cVar;
        this.f22162f = eVar;
        this.C = aVar;
        this.D = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return z.l(this.f22157a, iVar.f22157a) && z.l(this.f22158b, iVar.f22158b) && z.l(this.f22159c, iVar.f22159c) && z.l(this.f22160d, iVar.f22160d) && z.l(this.f22161e, iVar.f22161e) && z.l(this.f22162f, iVar.f22162f) && z.l(this.C, iVar.C) && z.l(this.D, iVar.D);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22157a, this.f22158b, this.f22159c, this.f22161e, this.f22160d, this.f22162f, this.C, this.D});
    }

    public final String toString() {
        j0 j0Var = this.f22159c;
        String strF = b9.b.f(j0Var == null ? null : j0Var.j());
        String strValueOf = String.valueOf(this.f22160d);
        String strValueOf2 = String.valueOf(this.f22161e);
        String strValueOf3 = String.valueOf(this.f22162f);
        String strValueOf4 = String.valueOf(this.C);
        StringBuilder sbL = a4.a.l("PublicKeyCredential{\n id='", this.f22157a, "', \n type='", this.f22158b, "', \n rawId=");
        a4.a.u(sbL, strF, ", \n registerResponse=", strValueOf, ", \n signResponse=");
        a4.a.u(sbL, strValueOf2, ", \n errorResponse=", strValueOf3, ", \n extensionsClientOutputs=");
        return f0.q(sbL, strValueOf4, ", \n authenticatorAttachment='", this.D, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        y0.f30456a.getClass();
        if (q9.a.f30378b == null) {
            q9.a.f30378b = new ur(9);
        }
        synchronized (q9.a.f30377a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }
}
