package n6;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<b> CREATOR = new h9.g(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f28397b;

    public b(String str, Map map) {
        this.f28396a = str;
        this.f28397b = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return m.a(this.f28396a, bVar.f28396a) && m.a(this.f28397b, bVar.f28397b);
    }

    public final int hashCode() {
        return this.f28397b.hashCode() + (this.f28396a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f28396a + ", extras=" + this.f28397b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f28396a);
        Map map = this.f28397b;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }
}
