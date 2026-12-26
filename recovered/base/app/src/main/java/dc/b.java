package dc;

import t.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f19507h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19514g;

    static {
        byte b10 = (byte) (((byte) (0 | 2)) | 1);
        if (b10 == 3) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    public b(String str, int i4, String str2, String str3, long j, long j10, String str4) {
        this.f19508a = str;
        this.f19509b = i4;
        this.f19510c = str2;
        this.f19511d = str3;
        this.f19512e = j;
        this.f19513f = j10;
        this.f19514g = str4;
    }

    public final a a() {
        a aVar = new a();
        aVar.f19499a = this.f19508a;
        aVar.f19500b = this.f19509b;
        aVar.f19501c = this.f19510c;
        aVar.f19502d = this.f19511d;
        aVar.f19503e = this.f19512e;
        aVar.f19504f = this.f19513f;
        aVar.f19505g = this.f19514g;
        aVar.f19506h = (byte) 3;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = bVar.f19514g;
        String str2 = bVar.f19511d;
        String str3 = bVar.f19510c;
        String str4 = bVar.f19508a;
        String str5 = this.f19508a;
        if (str5 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str5.equals(str4)) {
            return false;
        }
        if (!f.b(this.f19509b, bVar.f19509b)) {
            return false;
        }
        String str6 = this.f19510c;
        if (str6 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str6.equals(str3)) {
            return false;
        }
        String str7 = this.f19511d;
        if (str7 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str7.equals(str2)) {
            return false;
        }
        if (this.f19512e != bVar.f19512e || this.f19513f != bVar.f19513f) {
            return false;
        }
        String str8 = this.f19514g;
        if (str8 == null) {
            return str == null;
        }
        return str8.equals(str);
    }

    public final int hashCode() {
        String str = this.f19508a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ f.d(this.f19509b)) * 1000003;
        String str2 = this.f19510c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f19511d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f19512e;
        int i4 = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j10 = this.f19513f;
        int i10 = (i4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        String str4 = this.f19514g;
        return (str4 != null ? str4.hashCode() : 0) ^ i10;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f19508a);
        sb2.append(", registrationStatus=");
        int i4 = this.f19509b;
        if (i4 == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i4 == 2) {
            str = "NOT_GENERATED";
        } else if (i4 == 3) {
            str = "UNREGISTERED";
        } else if (i4 != 4) {
            str = i4 != 5 ? "null" : "REGISTER_ERROR";
        } else {
            str = "REGISTERED";
        }
        sb2.append(str);
        sb2.append(", authToken=");
        sb2.append(this.f19510c);
        sb2.append(", refreshToken=");
        sb2.append(this.f19511d);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f19512e);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f19513f);
        sb2.append(", fisError=");
        return l.c.n(sb2, this.f19514g, "}");
    }
}
