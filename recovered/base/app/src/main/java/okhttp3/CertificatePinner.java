package okhttp3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kg.a;
import okhttp3.internal.tls.CertificateChainCleaner;
import sg.r;
import wf.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CertificatePinner {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f28878c = new Companion(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CertificatePinner f28879d = new CertificatePinner(m.S0(new Builder().f28882a), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f28880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CertificateChainCleaner f28881b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f28882a = new ArrayList();
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Pin {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pin);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner) {
        this.f28880a = set;
        this.f28881b = certificateChainCleaner;
    }

    public final void a(String hostname, List peerCertificates) {
        kotlin.jvm.internal.m.f(hostname, "hostname");
        kotlin.jvm.internal.m.f(peerCertificates, "peerCertificates");
        b(hostname, new CertificatePinner$check$1(this, peerCertificates, hostname));
    }

    public final void b(String hostname, a aVar) {
        kotlin.jvm.internal.m.f(hostname, "hostname");
        Iterator it = this.f28880a.iterator();
        if (it.hasNext()) {
            ((Pin) it.next()).getClass();
            r.Y(null, "**.", false);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return kotlin.jvm.internal.m.a(certificatePinner.f28880a, this.f28880a) && kotlin.jvm.internal.m.a(certificatePinner.f28881b, this.f28881b);
    }

    public final int hashCode() {
        int iHashCode = (this.f28880a.hashCode() + 1517) * 41;
        CertificateChainCleaner certificateChainCleaner = this.f28881b;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }
}
