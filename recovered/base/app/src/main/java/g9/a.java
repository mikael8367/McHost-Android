package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import s.f0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new q(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f22133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f22134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f22135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f22136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22137e;

    public a(j jVar, l lVar, b bVar, m mVar, String str) {
        this.f22133a = jVar;
        this.f22134b = lVar;
        this.f22135c = bVar;
        this.f22136d = mVar;
        this.f22137e = str;
    }

    public final JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            b bVar = this.f22135c;
            if (bVar != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", bVar.f22138a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e10) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e10);
                }
            }
            j jVar = this.f22133a;
            if (jVar != null) {
                jSONObject.put("uvm", jVar.e());
            }
            m mVar = this.f22136d;
            if (mVar != null) {
                jSONObject.put("prf", mVar.e());
            }
            String str = this.f22137e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e11) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e11);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return z.l(this.f22133a, aVar.f22133a) && z.l(this.f22134b, aVar.f22134b) && z.l(this.f22135c, aVar.f22135c) && z.l(this.f22136d, aVar.f22136d) && z.l(this.f22137e, aVar.f22137e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22133a, this.f22134b, this.f22135c, this.f22136d, this.f22137e});
    }

    public final String toString() {
        return f0.o("AuthenticationExtensionsClientOutputs{", e().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f22133a, i4);
        g1.C(parcel, 2, this.f22134b, i4);
        g1.C(parcel, 3, this.f22135c, i4);
        g1.C(parcel, 4, this.f22136d, i4);
        g1.D(parcel, 5, this.f22137e);
        g1.L(parcel, iK);
    }
}
