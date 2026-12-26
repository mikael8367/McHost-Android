package h8;

import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.vu;
import com.google.android.gms.internal.ads.wt0;
import com.google.android.gms.internal.ads.xu;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ja1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xu f23145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f23147d;

    public /* synthetic */ c(i iVar, xu xuVar, boolean z2, int i4) {
        this.f23144a = i4;
        this.f23145b = xuVar;
        this.f23146c = z2;
        this.f23147d = iVar;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public final void g(Throwable th2) {
        int i4 = this.f23144a;
        xu xuVar = this.f23145b;
        switch (i4) {
            case 0:
                try {
                    String message = th2.getMessage();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 16);
                    sb2.append("Internal error: ");
                    sb2.append(message);
                    String string = sb2.toString();
                    vu vuVar = (vu) xuVar;
                    Parcel parcelG1 = vuVar.g1();
                    parcelG1.writeString(string);
                    vuVar.G1(parcelG1, 2);
                } catch (RemoteException e10) {
                    int i10 = z.f37050b;
                    a8.m.d("", e10);
                }
                break;
            default:
                try {
                    String message2 = th2.getMessage();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 16);
                    sb3.append("Internal error: ");
                    sb3.append(message2);
                    String string2 = sb3.toString();
                    vu vuVar2 = (vu) xuVar;
                    Parcel parcelG2 = vuVar2.g1();
                    parcelG2.writeString(string2);
                    vuVar2.G1(parcelG2, 2);
                } catch (RemoteException e11) {
                    int i11 = z.f37050b;
                    a8.m.d("", e11);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b2 A[Catch: RemoteException -> 0x00cc, TryCatch #0 {RemoteException -> 0x00cc, blocks: (B:23:0x0072, B:24:0x007f, B:26:0x0085, B:28:0x0091, B:29:0x0096, B:32:0x00a8, B:33:0x00ac, B:35:0x00b2, B:37:0x00be, B:40:0x00ce, B:42:0x00e0), top: B:46:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public final void mo41zzb(Object obj) {
        int i4 = this.f23144a;
        boolean z2 = this.f23146c;
        i iVar = this.f23147d;
        xu xuVar = this.f23145b;
        switch (i4) {
            case 0:
                List<Uri> list = (List) obj;
                try {
                    iVar.getClass();
                    ArrayList arrayList = iVar.U;
                    ArrayList arrayList2 = iVar.T;
                    wt0 wt0Var = iVar.I;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (i.m4((Uri) it.next(), arrayList2, arrayList)) {
                            iVar.P.getAndIncrement();
                            vu vuVar = (vu) xuVar;
                            Parcel parcelG1 = vuVar.g1();
                            parcelG1.writeTypedList(list);
                            vuVar.G1(parcelG1, 1);
                            if (!iVar.K || z2) {
                                for (Uri uri : list) {
                                    if (i.m4(uri, arrayList2, arrayList)) {
                                        wt0Var.b(i.p4(uri, iVar.S, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION).toString(), null, null, null);
                                    } else {
                                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.J8)).booleanValue()) {
                                            wt0Var.b(uri.toString(), null, null, null);
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                    vu vuVar2 = (vu) xuVar;
                    Parcel parcelG2 = vuVar2.g1();
                    parcelG2.writeTypedList(list);
                    vuVar2.G1(parcelG2, 1);
                    if (!iVar.K) {
                    }
                    while (r13.hasNext()) {
                        if (i.m4(uri, arrayList2, arrayList)) {
                            wt0Var.b(i.p4(uri, iVar.S, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION).toString(), null, null, null);
                        } else {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.J8)).booleanValue()) {
                                wt0Var.b(uri.toString(), null, null, null);
                            }
                        }
                    }
                } catch (RemoteException e10) {
                    int i10 = z.f37050b;
                    a8.m.d("", e10);
                    return;
                }
                break;
            default:
                ArrayList arrayList3 = (ArrayList) obj;
                try {
                    vu vuVar3 = (vu) xuVar;
                    Parcel parcelG3 = vuVar3.g1();
                    parcelG3.writeTypedList(arrayList3);
                    vuVar3.G1(parcelG3, 1);
                    boolean z8 = iVar.J;
                    wt0 wt0Var2 = iVar.I;
                    if (z8 || z2) {
                        int size = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj2 = arrayList3.get(i11);
                            i11++;
                            Uri uri2 = (Uri) obj2;
                            if (i.m4(uri2, iVar.V, iVar.W)) {
                                wt0Var2.b(i.p4(uri2, iVar.S, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION).toString(), null, null, null);
                            } else {
                                if (((Boolean) v7.r.f34166e.f34169c.a(yl.J8)).booleanValue()) {
                                    wt0Var2.b(uri2.toString(), null, null, null);
                                }
                            }
                        }
                    }
                } catch (RemoteException e11) {
                    int i12 = z.f37050b;
                    a8.m.d("", e11);
                }
                break;
        }
    }
}
