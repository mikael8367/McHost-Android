package j7;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import bf.x0;
import d7.i;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f24880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f24881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f24883d;

    public /* synthetic */ d(com.google.android.gms.internal.consent_sdk.d dVar, i iVar, int i4, Runnable runnable) {
        this.f24880a = dVar;
        this.f24881b = iVar;
        this.f24882c = i4;
        this.f24883d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final i iVar = this.f24881b;
        final int i4 = this.f24882c;
        Runnable runnable = this.f24883d;
        final com.google.android.gms.internal.consent_sdk.d dVar = this.f24880a;
        l7.c cVar = (l7.c) dVar.f15912f;
        try {
            k7.d dVar2 = (k7.d) dVar.f15909c;
            Objects.requireNonNull(dVar2);
            ((k7.i) cVar).m0(new b7.b(dVar2, 16));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) dVar.f15907a).getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                ((k7.i) cVar).m0(new l7.b() { // from class: j7.e
                    @Override // l7.b
                    public final Object a() {
                        ((x0) dVar.f15910d).y(iVar, i4 + 1, false);
                        return null;
                    }
                });
            } else {
                dVar.c(iVar, i4);
            }
        } catch (l7.a unused) {
            ((x0) dVar.f15910d).y(iVar, i4 + 1, false);
        } finally {
            runnable.run();
        }
    }
}
