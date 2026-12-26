package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import cf.g1;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import q9.j0;
import s.f0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends x8.a {
    public static final Parcelable.Creator<m> CREATOR = new q(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f22170b;

    public m(boolean z2, j0 j0Var) {
        this.f22169a = z2;
        this.f22170b = j0Var;
    }

    public final JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f22169a) {
                jSONObject.put("enabled", true);
            }
            j0 j0Var = this.f22170b;
            byte[] bArrJ = j0Var == null ? null : j0Var.j();
            if (bArrJ != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(bArrJ, 32), 11));
                if (bArrJ.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(bArrJ, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f22169a == mVar.f22169a && z.l(this.f22170b, mVar.f22170b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f22169a), this.f22170b});
    }

    public final String toString() {
        return f0.o("AuthenticationExtensionsPrfOutputs{", e().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f22169a ? 1 : 0);
        j0 j0Var = this.f22170b;
        g1.w(parcel, 2, j0Var == null ? null : j0Var.j());
        g1.L(parcel, iK);
    }
}
