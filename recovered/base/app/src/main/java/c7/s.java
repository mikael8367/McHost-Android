package c7;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f3047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f3048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f3050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f3053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f3054i;

    public s(long j, Integer num, a0 a0Var, long j10, byte[] bArr, String str, long j11, i0 i0Var, b0 b0Var) {
        this.f3046a = j;
        this.f3047b = num;
        this.f3048c = a0Var;
        this.f3049d = j10;
        this.f3050e = bArr;
        this.f3051f = str;
        this.f3052g = j11;
        this.f3053h = i0Var;
        this.f3054i = b0Var;
    }

    public final boolean equals(Object obj) {
        Integer num;
        a0 a0Var;
        String str;
        i0 i0Var;
        b0 b0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            s sVar = (s) e0Var;
            b0 b0Var2 = sVar.f3054i;
            i0 i0Var2 = sVar.f3053h;
            String str2 = sVar.f3051f;
            a0 a0Var2 = sVar.f3048c;
            Integer num2 = sVar.f3047b;
            if (this.f3046a == sVar.f3046a && ((num = this.f3047b) != null ? num.equals(num2) : num2 == null) && ((a0Var = this.f3048c) != null ? a0Var.equals(a0Var2) : a0Var2 == null) && this.f3049d == sVar.f3049d) {
                if (Arrays.equals(this.f3050e, e0Var instanceof s ? ((s) e0Var).f3050e : sVar.f3050e) && ((str = this.f3051f) != null ? str.equals(str2) : str2 == null) && this.f3052g == sVar.f3052g && ((i0Var = this.f3053h) != null ? i0Var.equals(i0Var2) : i0Var2 == null) && ((b0Var = this.f3054i) != null ? b0Var.equals(b0Var2) : b0Var2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3046a;
        int i4 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f3047b;
        int iHashCode = (i4 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        a0 a0Var = this.f3048c;
        int iHashCode2 = (iHashCode ^ (a0Var == null ? 0 : a0Var.hashCode())) * 1000003;
        long j10 = this.f3049d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3050e)) * 1000003;
        String str = this.f3051f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f3052g;
        int i10 = (iHashCode4 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        i0 i0Var = this.f3053h;
        int iHashCode5 = (i10 ^ (i0Var == null ? 0 : i0Var.hashCode())) * 1000003;
        b0 b0Var = this.f3054i;
        return iHashCode5 ^ (b0Var != null ? b0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f3046a + ", eventCode=" + this.f3047b + ", complianceData=" + this.f3048c + ", eventUptimeMs=" + this.f3049d + ", sourceExtension=" + Arrays.toString(this.f3050e) + ", sourceExtensionJsonProto3=" + this.f3051f + ", timezoneOffsetSeconds=" + this.f3052g + ", networkConnectionInfo=" + this.f3053h + ", experimentIds=" + this.f3054i + "}";
    }
}
