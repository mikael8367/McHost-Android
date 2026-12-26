package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.Util;
import yf.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectionSpec {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConnectionSpec f28908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConnectionSpec f28909f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f28912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f28913d;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f28914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f28915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String[] f28916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f28917d;

        public Builder(boolean z2) {
            this.f28914a = z2;
        }

        public final ConnectionSpec a() {
            return new ConnectionSpec(this.f28914a, this.f28917d, this.f28915b, this.f28916c);
        }

        public final void b(String... cipherSuites) {
            m.f(cipherSuites, "cipherSuites");
            if (!this.f28914a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f28915b = (String[]) cipherSuites.clone();
        }

        public final void c(CipherSuite... cipherSuites) {
            m.f(cipherSuites, "cipherSuites");
            if (!this.f28914a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (CipherSuite cipherSuite : cipherSuites) {
                arrayList.add(cipherSuite.f28906a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final void d(String... tlsVersions) {
            m.f(tlsVersions, "tlsVersions");
            if (!this.f28914a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f28916c = (String[]) tlsVersions.clone();
        }

        public final void e(TlsVersion... tlsVersionArr) {
            if (!this.f28914a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersionArr.length);
            for (TlsVersion tlsVersion : tlsVersionArr) {
                arrayList.add(tlsVersion.f29066a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            d((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        CipherSuite cipherSuite = CipherSuite.f28903r;
        CipherSuite cipherSuite2 = CipherSuite.f28904s;
        CipherSuite cipherSuite3 = CipherSuite.f28905t;
        CipherSuite cipherSuite4 = CipherSuite.f28897l;
        CipherSuite cipherSuite5 = CipherSuite.f28899n;
        CipherSuite cipherSuite6 = CipherSuite.f28898m;
        CipherSuite cipherSuite7 = CipherSuite.f28900o;
        CipherSuite cipherSuite8 = CipherSuite.f28902q;
        CipherSuite cipherSuite9 = CipherSuite.f28901p;
        CipherSuite[] cipherSuiteArr = {cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9};
        CipherSuite[] cipherSuiteArr2 = {cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9, CipherSuite.j, CipherSuite.f28896k, CipherSuite.f28894h, CipherSuite.f28895i, CipherSuite.f28892f, CipherSuite.f28893g, CipherSuite.f28891e};
        Builder builder = new Builder(true);
        builder.c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr, 9));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        builder.e(tlsVersion, tlsVersion2);
        builder.f28917d = true;
        builder.a();
        Builder builder2 = new Builder(true);
        builder2.c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, 16));
        builder2.e(tlsVersion, tlsVersion2);
        builder2.f28917d = true;
        f28908e = builder2.a();
        Builder builder3 = new Builder(true);
        builder3.c((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, 16));
        builder3.e(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        builder3.f28917d = true;
        builder3.a();
        f28909f = new Builder(false).a();
    }

    public ConnectionSpec(boolean z2, boolean z8, String[] strArr, String[] strArr2) {
        this.f28910a = z2;
        this.f28911b = z8;
        this.f28912c = strArr;
        this.f28913d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f28912c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(CipherSuite.f28888b.b(str));
        }
        return wf.m.N0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f28910a) {
            return false;
        }
        String[] strArr = this.f28913d;
        if (strArr != null && !Util.i(strArr, sSLSocket.getEnabledProtocols(), a.f36611b)) {
            return false;
        }
        String[] strArr2 = this.f28912c;
        if (strArr2 == null) {
            return true;
        }
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        CipherSuite.f28888b.getClass();
        return Util.i(strArr2, enabledCipherSuites, CipherSuite.f28889c);
    }

    public final List c() {
        String[] strArr = this.f28913d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            TlsVersion.f29061b.getClass();
            arrayList.add(TlsVersion.Companion.a(str));
        }
        return wf.m.N0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        boolean z2 = connectionSpec.f28910a;
        boolean z8 = this.f28910a;
        if (z8 != z2) {
            return false;
        }
        if (z8) {
            return Arrays.equals(this.f28912c, connectionSpec.f28912c) && Arrays.equals(this.f28913d, connectionSpec.f28913d) && this.f28911b == connectionSpec.f28911b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f28910a) {
            return 17;
        }
        String[] strArr = this.f28912c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f28913d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f28911b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f28910a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return c.o(sb2, this.f28911b, ')');
    }
}
