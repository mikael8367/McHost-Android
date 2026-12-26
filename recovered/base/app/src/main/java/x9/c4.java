package x9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c4 extends x8.a {
    public static final Parcelable.Creator<c4> CREATOR = new v(5);
    public final Double C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f35417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35419f;

    public c4(int i4, String str, long j, Long l10, Float f10, String str2, String str3, Double d10) {
        this.f35414a = i4;
        this.f35415b = str;
        this.f35416c = j;
        this.f35417d = l10;
        this.C = i4 == 1 ? f10 != null ? Double.valueOf(f10.doubleValue()) : null : d10;
        this.f35418e = str2;
        this.f35419f = str3;
    }

    public final Object e() {
        Long l10 = this.f35417d;
        if (l10 != null) {
            return l10;
        }
        Double d10 = this.C;
        if (d10 != null) {
            return d10;
        }
        String str = this.f35418e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        v.b(this, parcel);
    }

    public c4(long j, Object obj, String str, String str2) {
        w8.z.e(str);
        this.f35414a = 2;
        this.f35415b = str;
        this.f35416c = j;
        this.f35419f = str2;
        if (obj == null) {
            this.f35417d = null;
            this.C = null;
            this.f35418e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f35417d = (Long) obj;
            this.C = null;
            this.f35418e = null;
        } else if (obj instanceof String) {
            this.f35417d = null;
            this.C = null;
            this.f35418e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f35417d = null;
                this.C = (Double) obj;
                this.f35418e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    public c4(d4 d4Var) {
        this(d4Var.f35441d, d4Var.f35442e, d4Var.f35440c, d4Var.f35439b);
    }
}
