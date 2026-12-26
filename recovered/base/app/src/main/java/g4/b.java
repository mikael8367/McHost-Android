package g4;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a8.q(8);
    public final int C;
    public final int D;
    public final CharSequence E;
    public final int F;
    public final CharSequence G;
    public final ArrayList H;
    public final ArrayList I;
    public final boolean J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f21915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f21916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f21918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f21920f;

    public b(a aVar) {
        int size = aVar.f21898a.size();
        this.f21915a = new int[size * 6];
        if (!aVar.f21904g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f21916b = new ArrayList(size);
        this.f21917c = new int[size];
        this.f21918d = new int[size];
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            j0 j0Var = (j0) aVar.f21898a.get(i10);
            int i11 = i4 + 1;
            this.f21915a[i4] = j0Var.f21997a;
            ArrayList arrayList = this.f21916b;
            m mVar = j0Var.f21998b;
            arrayList.add(mVar != null ? mVar.f22025e : null);
            int[] iArr = this.f21915a;
            iArr[i11] = j0Var.f21999c ? 1 : 0;
            iArr[i4 + 2] = j0Var.f22000d;
            iArr[i4 + 3] = j0Var.f22001e;
            int i12 = i4 + 5;
            iArr[i4 + 4] = j0Var.f22002f;
            i4 += 6;
            iArr[i12] = j0Var.f22003g;
            this.f21917c[i10] = j0Var.f22004h.ordinal();
            this.f21918d[i10] = j0Var.f22005i.ordinal();
        }
        this.f21919e = aVar.f21903f;
        this.f21920f = aVar.f21905h;
        this.C = aVar.f21914r;
        this.D = aVar.f21906i;
        this.E = aVar.j;
        this.F = aVar.f21907k;
        this.G = aVar.f21908l;
        this.H = aVar.f21909m;
        this.I = aVar.f21910n;
        this.J = aVar.f21911o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeIntArray(this.f21915a);
        parcel.writeStringList(this.f21916b);
        parcel.writeIntArray(this.f21917c);
        parcel.writeIntArray(this.f21918d);
        parcel.writeInt(this.f21919e);
        parcel.writeString(this.f21920f);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        TextUtils.writeToParcel(this.E, parcel, 0);
        parcel.writeInt(this.F);
        TextUtils.writeToParcel(this.G, parcel, 0);
        parcel.writeStringList(this.H);
        parcel.writeStringList(this.I);
        parcel.writeInt(this.J ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f21915a = parcel.createIntArray();
        this.f21916b = parcel.createStringArrayList();
        this.f21917c = parcel.createIntArray();
        this.f21918d = parcel.createIntArray();
        this.f21919e = parcel.readInt();
        this.f21920f = parcel.readString();
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.E = (CharSequence) creator.createFromParcel(parcel);
        this.F = parcel.readInt();
        this.G = (CharSequence) creator.createFromParcel(parcel);
        this.H = parcel.createStringArrayList();
        this.I = parcel.createStringArrayList();
        this.J = parcel.readInt() != 0;
    }
}
