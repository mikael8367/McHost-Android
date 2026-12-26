package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.internal.p000firebaseauthapi.g3;
import com.google.android.gms.internal.p000firebaseauthapi.h0;
import com.google.android.gms.internal.p000firebaseauthapi.w0;
import com.google.android.gms.internal.p000firebaseauthapi.y2;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends x8.a {
    public static final Parcelable.Creator<y> CREATOR = new x9.v(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37126c;

    public y(String str, String str2, String str3) {
        this.f37124a = str;
        this.f37125b = str2;
        this.f37126c = str3;
    }

    public static y2 e(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            w0 w0Var = h0.f16465b;
            return y2.f16968e;
        }
        w0 w0Var2 = h0.f16465b;
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        int i10 = 0;
        boolean z2 = false;
        while (i4 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            y yVar = new y(jSONObject.getString("credentialId"), jSONObject.getString(MediationMetaData.KEY_NAME), jSONObject.getString("displayName"));
            int iC = g3.c(objArrCopyOf.length, i10 + 1);
            if (iC > objArrCopyOf.length || z2) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                z2 = false;
            }
            objArrCopyOf[i10] = yVar;
            i4++;
            i10++;
        }
        return i10 == 0 ? y2.f16968e : new y2(objArrCopyOf, i10);
    }

    public static final y f(JSONObject jSONObject) {
        return new y(jSONObject.getString("credentialId"), jSONObject.getString(MediationMetaData.KEY_NAME), jSONObject.getString("displayName"));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37124a);
        g1.D(parcel, 2, this.f37125b);
        g1.D(parcel, 3, this.f37126c);
        g1.L(parcel, iK);
    }
}
