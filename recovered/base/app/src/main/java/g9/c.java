package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import bf.x0;
import cf.g1;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import q9.b0;
import q9.d0;
import q9.j0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {
    public static final Parcelable.Creator<c> CREATOR = new q(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f22139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f22140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f22141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f22142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f22143e;

    public c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        z.h(bArr);
        j0 j0VarI = j0.i(bArr.length, bArr);
        z.h(bArr2);
        j0 j0VarI2 = j0.i(bArr2.length, bArr2);
        z.h(bArr3);
        j0 j0VarI3 = j0.i(bArr3.length, bArr3);
        z.h(bArr4);
        j0 j0VarI4 = j0.i(bArr4.length, bArr4);
        j0 j0VarI5 = bArr5 == null ? null : j0.i(bArr5.length, bArr5);
        this.f22139a = j0VarI;
        this.f22140b = j0VarI2;
        this.f22141c = j0VarI3;
        this.f22142d = j0VarI4;
        this.f22143e = j0VarI5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return z.l(this.f22139a, cVar.f22139a) && z.l(this.f22140b, cVar.f22140b) && z.l(this.f22141c, cVar.f22141c) && z.l(this.f22142d, cVar.f22142d) && z.l(this.f22143e, cVar.f22143e);
    }

    public final JSONObject g() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", b9.b.f(this.f22140b.j()));
            jSONObject.put("authenticatorData", b9.b.f(this.f22141c.j()));
            jSONObject.put(InAppPurchaseMetaData.KEY_SIGNATURE, b9.b.f(this.f22142d.j()));
            j0 j0Var = this.f22143e;
            if (j0Var == null) {
                return jSONObject;
            }
            jSONObject.put("userHandle", b9.b.f(j0Var == null ? null : j0Var.j()));
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticatorAssertionResponse to JSON object", e10);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.f22139a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f22140b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f22141c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f22142d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f22143e}))});
    }

    public final String toString() {
        x0 x0Var = new x0(getClass().getSimpleName());
        b0 b0Var = d0.f30390d;
        byte[] bArrJ = this.f22139a.j();
        x0Var.C(b0Var.c(bArrJ.length, bArrJ), "keyHandle");
        byte[] bArrJ2 = this.f22140b.j();
        x0Var.C(b0Var.c(bArrJ2.length, bArrJ2), "clientDataJSON");
        byte[] bArrJ3 = this.f22141c.j();
        x0Var.C(b0Var.c(bArrJ3.length, bArrJ3), "authenticatorData");
        byte[] bArrJ4 = this.f22142d.j();
        x0Var.C(b0Var.c(bArrJ4.length, bArrJ4), InAppPurchaseMetaData.KEY_SIGNATURE);
        j0 j0Var = this.f22143e;
        byte[] bArrJ5 = j0Var == null ? null : j0Var.j();
        if (bArrJ5 != null) {
            x0Var.C(b0Var.c(bArrJ5.length, bArrJ5), "userHandle");
        }
        return x0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.w(parcel, 2, this.f22139a.j());
        g1.w(parcel, 3, this.f22140b.j());
        g1.w(parcel, 4, this.f22141c.j());
        g1.w(parcel, 5, this.f22142d.j());
        j0 j0Var = this.f22143e;
        g1.w(parcel, 6, j0Var == null ? null : j0Var.j());
        g1.L(parcel, iK);
    }
}
