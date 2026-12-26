package h8;

import android.net.Uri;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.cs;
import com.google.android.gms.internal.ads.ph0;
import com.google.android.gms.internal.ads.qv;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.y41;
import com.google.android.gms.internal.ads.y91;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStreamReader;
import java.util.ArrayList;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23150b;

    public /* synthetic */ e(Object obj, int i4) {
        this.f23149a = i4;
        this.f23150b = obj;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        switch (this.f23149a) {
            case 0:
                i iVar = (i) this.f23150b;
                return r41.V(iVar.o4("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new cs(2, iVar, (ArrayList) obj), iVar.C);
            case 1:
                i iVar2 = (i) this.f23150b;
                final Uri uri = (Uri) obj;
                return r41.V(iVar2.o4("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new y41() { // from class: h8.f
                    @Override // com.google.android.gms.internal.ads.y41
                    public final /* synthetic */ Object apply(Object obj2) {
                        String str = (String) obj2;
                        boolean zIsEmpty = TextUtils.isEmpty(str);
                        Uri uri2 = uri;
                        return !zIsEmpty ? i.p4(uri2, "nas", str) : uri2;
                    }
                }, iVar2.C);
            default:
                ph0 ph0Var = (ph0) obj;
                m mVar = new m(new JsonReader(new InputStreamReader(ph0Var.f11654a)), ph0Var.f11655b);
                try {
                    mVar.f23178b = v7.p.f34156g.f34157a.m(((qv) this.f23150b).f12171a).toString();
                    break;
                } catch (JSONException unused) {
                    mVar.f23178b = "{}";
                }
                return r41.f(mVar);
        }
    }
}
