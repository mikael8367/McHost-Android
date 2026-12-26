package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends x8.a {
    public static final Parcelable.Creator<j> CREATOR = new q(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f22163a;

    public j(ArrayList arrayList) {
        this.f22163a = arrayList;
    }

    public final JSONArray e() {
        try {
            JSONArray jSONArray = new JSONArray();
            List list = this.f22163a;
            if (list != null) {
                for (int i4 = 0; i4 < list.size(); i4++) {
                    k kVar = (k) list.get(i4);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) kVar.f22166c);
                    jSONArray2.put((int) kVar.f22165b);
                    jSONArray2.put((int) kVar.f22166c);
                    jSONArray.put(i4, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding UvmEntries to JSON object", e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        List list = ((j) obj).f22163a;
        List list2 = this.f22163a;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        List list = this.f22163a;
        return Arrays.hashCode(new Object[]{list == null ? null : new HashSet(list)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.H(parcel, 1, this.f22163a);
        g1.L(parcel, iK);
    }
}
