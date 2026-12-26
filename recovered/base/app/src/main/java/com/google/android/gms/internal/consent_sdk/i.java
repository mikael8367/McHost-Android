package com.google.android.gms.internal.consent_sdk;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.internal.ads.of;
import com.google.android.gms.internal.ads.rf;
import com.google.android.gms.internal.ads.tq0;
import com.google.android.gms.internal.ads.xx;
import com.google.android.gms.internal.ads.yl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15968d;

    public /* synthetic */ i(int i4, Object obj, Object obj2, Object obj3) {
        this.f15965a = i4;
        this.f15966b = obj;
        this.f15967c = obj2;
        this.f15968d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        tq0 tq0Var;
        int i4 = this.f15965a;
        Object obj = this.f15968d;
        Object obj2 = this.f15967c;
        Object obj3 = this.f15966b;
        switch (i4) {
            case 0:
                return Boolean.valueOf(((g0) obj3).b((String) obj2, (JSONObject) obj));
            case 1:
                h8.i iVar = (h8.i) obj3;
                List<Uri> list = (List) obj2;
                e9.a aVar = (e9.a) obj;
                of ofVar = iVar.f23166d.f12042b;
                String strI = ofVar != null ? ofVar.i(iVar.f23164c, (View) e9.b.G1(aVar), null) : "";
                if (TextUtils.isEmpty(strI)) {
                    throw new Exception("Failed to get view signals.");
                }
                ArrayList arrayList = new ArrayList();
                for (Uri uri : list) {
                    if (h8.i.m4(uri, iVar.V, iVar.W)) {
                        arrayList.add(h8.i.p4(uri, "ms", strI));
                    } else {
                        String strValueOf = String.valueOf(uri);
                        int i10 = z7.z.f37050b;
                        a8.m.f("Not a Google URL: ".concat(strValueOf));
                        arrayList.add(uri);
                    }
                }
                if (arrayList.isEmpty()) {
                    throw new Exception("Empty impression URLs result.");
                }
                return arrayList;
            case 2:
                h8.i iVar2 = (h8.i) obj3;
                Uri uriB = (Uri) obj2;
                e9.a aVar2 = (e9.a) obj;
                try {
                    uriB = (!((Boolean) v7.r.f34166e.f34169c.a(yl.Qd)).booleanValue() || (tq0Var = iVar2.f23167e) == null) ? iVar2.f23166d.b(uriB, iVar2.f23164c, (View) e9.b.G1(aVar2), null) : tq0Var.a(uriB, iVar2.f23164c, (View) e9.b.G1(aVar2), null);
                    break;
                } catch (rf e10) {
                    int i11 = z7.z.f37050b;
                    a8.m.g("", e10);
                }
                if (uriB.getQueryParameter("ms") != null) {
                    return uriB;
                }
                throw new Exception("Failed to append spam signals to click url.");
            case 3:
                h8.i iVar3 = (h8.i) obj3;
                xx xxVar = (xx) obj2;
                return iVar3.n4(iVar3.f23164c, xxVar.f14657a, xxVar.f14658b, xxVar.f14659c, xxVar.f14660d, (Bundle) obj);
            default:
                r8.i.d(((h8.q) obj3).f23195c, (p7.f) obj2, (h8.r) obj);
                return Boolean.TRUE;
        }
    }
}
