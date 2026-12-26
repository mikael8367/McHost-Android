package o5;

import android.os.Parcel;
import android.util.SparseIntArray;
import q.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f28543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f28544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28548i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28549k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new e(0), new e(0), new e(0));
    }

    @Override // o5.a
    public final b a() {
        Parcel parcel = this.f28544e;
        int iDataPosition = parcel.dataPosition();
        int i4 = this.j;
        if (i4 == this.f28545f) {
            i4 = this.f28546g;
        }
        return new b(parcel, iDataPosition, i4, l.c.n(new StringBuilder(), this.f28547h, "  "), this.f28540a, this.f28541b, this.f28542c);
    }

    @Override // o5.a
    public final boolean e(int i4) {
        while (this.j < this.f28546g) {
            int i10 = this.f28549k;
            if (i10 == i4) {
                return true;
            }
            if (String.valueOf(i10).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i11 = this.j;
            Parcel parcel = this.f28544e;
            parcel.setDataPosition(i11);
            int i12 = parcel.readInt();
            this.f28549k = parcel.readInt();
            this.j += i12;
        }
        return this.f28549k == i4;
    }

    @Override // o5.a
    public final void h(int i4) {
        int i10 = this.f28548i;
        SparseIntArray sparseIntArray = this.f28543d;
        Parcel parcel = this.f28544e;
        if (i10 >= 0) {
            int i11 = sparseIntArray.get(i10);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
        this.f28548i = i4;
        sparseIntArray.put(i4, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i4);
    }

    public b(Parcel parcel, int i4, int i10, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.f28543d = new SparseIntArray();
        this.f28548i = -1;
        this.f28549k = -1;
        this.f28544e = parcel;
        this.f28545f = i4;
        this.f28546g = i10;
        this.j = i4;
        this.f28547h = str;
    }
}
