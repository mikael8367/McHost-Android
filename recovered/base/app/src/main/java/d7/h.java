package d7;

import com.google.android.gms.internal.ads.p20;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f19447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f19448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f19451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f19452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f19454i;
    public final byte[] j;

    public h(String str, Integer num, m mVar, long j, long j10, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f19446a = str;
        this.f19447b = num;
        this.f19448c = mVar;
        this.f19449d = j;
        this.f19450e = j10;
        this.f19451f = map;
        this.f19452g = num2;
        this.f19453h = str2;
        this.f19454i = bArr;
        this.j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f19451f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f19451f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final p20 c() {
        p20 p20Var = new p20();
        String str = this.f19446a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        p20Var.f11494a = str;
        p20Var.f11495b = this.f19447b;
        p20Var.f11500g = this.f19452g;
        p20Var.f11501h = this.f19453h;
        p20Var.f11502i = this.f19454i;
        p20Var.j = this.j;
        m mVar = this.f19448c;
        if (mVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        p20Var.f11496c = mVar;
        p20Var.f11497d = Long.valueOf(this.f19449d);
        p20Var.f11498e = Long.valueOf(this.f19450e);
        p20Var.f11499f = new HashMap(this.f19451f);
        return p20Var;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String str2 = hVar.f19453h;
            Integer num3 = hVar.f19452g;
            Integer num4 = hVar.f19447b;
            if (this.f19446a.equals(hVar.f19446a) && ((num = this.f19447b) != null ? num.equals(num4) : num4 == null) && this.f19448c.equals(hVar.f19448c) && this.f19449d == hVar.f19449d && this.f19450e == hVar.f19450e && this.f19451f.equals(hVar.f19451f) && ((num2 = this.f19452g) != null ? num2.equals(num3) : num3 == null) && ((str = this.f19453h) != null ? str.equals(str2) : str2 == null) && Arrays.equals(this.f19454i, hVar.f19454i) && Arrays.equals(this.j, hVar.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f19446a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f19447b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f19448c.hashCode()) * 1000003;
        long j = this.f19449d;
        int i4 = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j10 = this.f19450e;
        int iHashCode3 = (((i4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f19451f.hashCode()) * 1000003;
        Integer num2 = this.f19452g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f19453h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f19454i)) * 1000003) ^ Arrays.hashCode(this.j);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f19446a + ", code=" + this.f19447b + ", encodedPayload=" + this.f19448c + ", eventMillis=" + this.f19449d + ", uptimeMillis=" + this.f19450e + ", autoMetadata=" + this.f19451f + ", productId=" + this.f19452g + ", pseudonymousId=" + this.f19453h + ", experimentIdsClear=" + Arrays.toString(this.f19454i) + ", experimentIdsEncrypted=" + Arrays.toString(this.j) + "}";
    }
}
