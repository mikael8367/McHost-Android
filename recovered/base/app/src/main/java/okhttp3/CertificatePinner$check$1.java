package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kg.a;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
final class CertificatePinner$check$1 extends n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CertificatePinner f28883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f28884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28885c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CertificatePinner$check$1(CertificatePinner certificatePinner, List list, String str) {
        super(0);
        this.f28883a = certificatePinner;
        this.f28884b = list;
        this.f28885c = str;
    }

    @Override // kg.a
    public final Object invoke() {
        CertificateChainCleaner certificateChainCleaner = this.f28883a.f28881b;
        List<Certificate> listA = this.f28884b;
        if (certificateChainCleaner != null) {
            listA = certificateChainCleaner.a(this.f28885c, listA);
        }
        ArrayList arrayList = new ArrayList(wf.n.T(listA, 10));
        for (Certificate certificate : listA) {
            m.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
