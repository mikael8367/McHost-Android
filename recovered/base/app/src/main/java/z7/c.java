package z7;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f36971b;

    public /* synthetic */ c(g gVar, int i4) {
        this.f36970a = i4;
        this.f36971b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36970a) {
            case 0:
                g gVar = this.f36971b;
                gVar.d(gVar.f36999a);
                return;
            case 1:
                g gVar2 = this.f36971b;
                u7.k kVar = u7.k.C;
                j jVar = kVar.f33320o;
                Context context = gVar2.f36999a;
                String str = gVar2.f37002d;
                String str2 = gVar2.f37003e;
                jVar.getClass();
                ul ulVar = yl.f15047j6;
                v7.r rVar = v7.r.f34166e;
                String strJ = j.j(context, jVar.k(context, (String) rVar.f34169c.a(ulVar), str, str2).toString(), str2);
                if (!TextUtils.isEmpty(strJ)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strJ.trim());
                        String strOptString = jSONObject.optString("gct");
                        jVar.f37021f = jSONObject.optString("status");
                        if (((Boolean) rVar.f34169c.a(yl.Ra)).booleanValue()) {
                            String str3 = jVar.f37021f;
                            boolean z2 = "0".equals(str3) || CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(str3);
                            jVar.f(z2);
                            kVar.f33314h.g().f(!z2 ? "" : str);
                        }
                        synchronized (jVar.f37016a) {
                            jVar.f37018c = strOptString;
                            break;
                        }
                        String str4 = jVar.f37021f;
                        if (CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(str4)) {
                            int i4 = z.f37050b;
                            a8.m.a("Creative is not pushed for this device.");
                            jVar.i(context, "There was no creative pushed from DFP to the device.", false, false);
                            return;
                        } else if (UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(str4)) {
                            int i10 = z.f37050b;
                            a8.m.a("The app is not linked for creative preview.");
                            jVar.c(context, str, str2);
                            return;
                        } else {
                            if ("0".equals(str4)) {
                                int i11 = z.f37050b;
                                a8.m.a("Device is linked for in app preview.");
                                jVar.i(context, "The device is successfully linked for creative preview.", false, true);
                                return;
                            }
                            return;
                        }
                    } catch (JSONException e10) {
                        int i12 = z.f37050b;
                        a8.m.g("Fail to get in app preview response json.", e10);
                    }
                    break;
                } else {
                    int i13 = z.f37050b;
                    a8.m.a("Not linked for in app preview.");
                }
                jVar.i(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
                return;
            case 2:
                g gVar3 = this.f36971b;
                gVar3.getClass();
                j jVar2 = u7.k.C.f33320o;
                String str5 = gVar3.f37002d;
                String str6 = gVar3.f37003e;
                String str7 = gVar3.f37004f;
                boolean zH = jVar2.h();
                Context context2 = gVar3.f36999a;
                boolean zB = jVar2.b(context2, str5, str6);
                synchronized (jVar2.f37016a) {
                    jVar2.f37019d = zB;
                    break;
                }
                if (!jVar2.h()) {
                    jVar2.c(context2, str5, str6);
                    return;
                }
                if (!zH && !TextUtils.isEmpty(str7)) {
                    jVar2.e(context2, str6, str7, str5);
                }
                int i14 = z.f37050b;
                a8.m.a("Device is linked for debug signals.");
                jVar2.i(context2, "The device is successfully linked for troubleshooting.", false, true);
                return;
            case 3:
                g gVar4 = this.f36971b;
                gVar4.d(gVar4.f36999a);
                return;
            case 4:
                g gVar5 = this.f36971b;
                gVar5.getClass();
                u7.k.C.f33320o.a(gVar5.f36999a);
                return;
            case 5:
                g gVar6 = this.f36971b;
                gVar6.getClass();
                u7.k.C.f33320o.a(gVar6.f36999a);
                return;
            default:
                g gVar7 = this.f36971b;
                gVar7.f37005g = 4;
                gVar7.b();
                return;
        }
    }
}
