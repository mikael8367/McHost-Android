package ea;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.yo0;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends com.google.android.gms.internal.play_billing.h {
    public final /* synthetic */ n6.a C;
    public final /* synthetic */ HashMap D;
    public final /* synthetic */ x E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IBinder f20827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20829f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, String str, String str2, IBinder iBinder, int i4, int i10, n6.a aVar, HashMap map) {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener", 7);
        this.f20825b = str;
        this.f20826c = str2;
        this.f20827d = iBinder;
        this.f20828e = i4;
        this.f20829f = i10;
        this.C = aVar;
        this.D = map;
        Objects.requireNonNull(xVar);
        this.E = xVar;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean g1(Parcel parcel, int i4) {
        if (i4 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) s9.a.a(parcel);
        s9.a.b(parcel);
        int i10 = bundle.getInt("statusCode", 9270);
        if (i10 == 9281) {
            Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
            return true;
        }
        String str = this.f20826c;
        String str2 = this.f20825b;
        x xVar = this.E;
        if (i10 == 9282) {
            Activity activity = xVar.f20831b;
            String packageName = activity.getPackageName();
            HashMap map = this.D;
            Intent intentR = we.c.r(str2, str, packageName, map);
            intentR.addFlags(536870912);
            if (activity.getPackageManager().resolveActivity(intentR, 65536) != null) {
                activity.startActivityForResult(intentR, 0);
                return true;
            }
            activity.startActivity(we.c.n(str2, str, map));
            return true;
        }
        switch (i10) {
            case 9271:
                Log.i("HpoaClientImpl", "HPOA session started");
                t tVar = xVar.f20830a;
                if (tVar == null) {
                    Log.e("HpoaClientImpl", "HPOA service is not available");
                    return true;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("appId", str2);
                bundle2.putString("callerId", str);
                bundle2.putBinder("windowToken", this.f20827d);
                bundle2.putInt("clientWindowWidthPx", this.f20828e);
                bundle2.putInt("clientWindowHeightPx", this.f20829f);
                tVar.a(new yo0(21, xVar, bundle2));
                return true;
            case 9272:
                Log.i("HpoaClientImpl", "HPOA session ended");
                t tVar2 = xVar.f20830a;
                if (tVar2 != null) {
                    tVar2.c(new q(tVar2, 0));
                }
                return true;
            case 9273:
                Log.i("HpoaClientImpl", "HPOA UI to be added");
                return true;
            case 9274:
                Log.i("HpoaClientImpl", "HPOA UI attached");
                return true;
            case 9275:
                Log.i("HpoaClientImpl", "HPOA UI to be removed");
                return true;
            case 9276:
                Log.i("HpoaClientImpl", "HPOA UI detached");
                return true;
            case 9277:
                Log.i("HpoaClientImpl", "HPOA service requests to be disconnected");
                t tVar3 = xVar.f20830a;
                if (tVar3 == null) {
                    Log.e("HpoaClientImpl", "HPOA service is not available");
                    return true;
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("appId", str2);
                bundle3.putString("callerId", str);
                tVar3.a(new cr0(17, xVar, bundle3));
                return true;
            default:
                Log.e("HpoaClientImpl", "HPOA error: " + i10);
                Bundle bundle4 = new Bundle();
                if (i10 == 9278) {
                    bundle4.putString("errorMessage", "HPOA internal error");
                } else if (i10 == 9279) {
                    bundle4.putString("errorMessage", "HPOA authentication error");
                } else if (i10 == 9280) {
                    bundle4.putString("errorMessage", "HPOA invalid parameter");
                } else {
                    bundle4.putString("errorMessage", "HPOA unknown error");
                }
                this.C.r(bundle4);
                t tVar4 = xVar.f20830a;
                if (tVar4 != null) {
                    tVar4.c(new q(tVar4, 0));
                    return true;
                }
                return true;
        }
    }
}
