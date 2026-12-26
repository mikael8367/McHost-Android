package l9;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import cf.j3;
import cf.t5;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.measurement.sa;
import com.google.android.gms.tasks.Task;
import java.util.List;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends com.google.android.gms.common.api.i {
    public static final zu H = new zu("Auth.Api.Identity.Authorization.API", (t5) new sa(4), new com.google.android.gms.common.api.d());

    public final Task d(AuthorizationRequest authorizationRequest) {
        Bundle bundle;
        Object obj;
        boolean z2;
        String str;
        boolean z8;
        boolean z10;
        int i4;
        List list = authorizationRequest.f5908a;
        z.a("requestedScopes cannot be null or empty", (list == null || list.isEmpty()) ? false : true);
        Bundle bundle2 = authorizationRequest.E;
        String str2 = null;
        if (bundle2 != null) {
            Bundle bundle3 = null;
            for (String str3 : bundle2.keySet()) {
                String string = bundle2.getString(str3);
                int[] iArrE = t.f.e(2);
                int length = iArrE.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i4 = 0;
                        break;
                    }
                    i4 = iArrE[i10];
                    if (l.c.a(i4).equals(str3)) {
                        break;
                    }
                    i10++;
                }
                if (string != null && i4 != 0) {
                    if (bundle3 == null) {
                        bundle3 = new Bundle();
                    }
                    bundle3.putString(l.c.a(i4), string);
                }
            }
            bundle = bundle3;
        } else {
            bundle = null;
        }
        boolean z11 = authorizationRequest.D;
        String str4 = authorizationRequest.f5913f;
        Account account = authorizationRequest.f5912e;
        String str5 = authorizationRequest.f5909b;
        if (str4 != null) {
            z.e(str4);
        } else {
            str4 = null;
        }
        if (account == null) {
            account = null;
        }
        if (!authorizationRequest.f5911d || str5 == null) {
            obj = str5;
            z2 = false;
        } else {
            str2 = str5;
            obj = str2;
            z2 = true;
        }
        if (!authorizationRequest.f5910c || obj == null) {
            str = str2;
            z8 = false;
            z10 = false;
        } else {
            z.a("two different server client ids provided", str2 == null || str2.equals(obj));
            z8 = true;
            z10 = z11;
            str = obj;
        }
        AuthorizationRequest authorizationRequest2 = new AuthorizationRequest(list, str, z8, z2, account, str4, ((p8.j) this.f5958e).f29808a, z10, bundle);
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6018a = new v8.d[]{e.f26549b};
        mVarD.f6021d = new q5.j(this, authorizationRequest2);
        mVarD.f6019b = false;
        mVarD.f6020c = 1534;
        return c(0, mVarD.c());
    }

    public final p8.a e(Intent intent) throws com.google.android.gms.common.api.e {
        Status status = Status.C;
        if (intent == null) {
            throw new com.google.android.gms.common.api.e(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : j3.g(byteArrayExtra, creator));
        if (status2 == null) {
            throw new com.google.android.gms.common.api.e(Status.E);
        }
        if (!status2.e()) {
            throw new com.google.android.gms.common.api.e(status2);
        }
        Parcelable.Creator<p8.a> creator2 = p8.a.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("authorization_result");
        p8.a aVar = (p8.a) (byteArrayExtra2 != null ? j3.g(byteArrayExtra2, creator2) : null);
        if (aVar != null) {
            return aVar;
        }
        throw new com.google.android.gms.common.api.e(status);
    }
}
