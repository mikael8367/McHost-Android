package x9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s3 extends x8.a {
    public static final Parcelable.Creator<s3> CREATOR = new v(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35745a;

    public s3(ArrayList arrayList) {
        this.f35745a = arrayList;
    }

    public static s3 e(q2... q2VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(q2VarArr[0].f35701a));
        return new s3(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.A(parcel, 1, this.f35745a);
        cf.g1.L(parcel, iK);
    }
}
