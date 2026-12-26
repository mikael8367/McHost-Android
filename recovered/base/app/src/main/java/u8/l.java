package u8;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.ads.ur;
import com.google.android.gms.tasks.TaskCompletionSource;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f33368b = new TaskCompletionSource();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f33370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33371e;

    public l(int i4, int i10, Bundle bundle, int i11) {
        this.f33371e = i11;
        this.f33367a = i4;
        this.f33369c = i10;
        this.f33370d = bundle;
    }

    public final boolean a() {
        switch (this.f33371e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String strValueOf = String.valueOf(bundle);
            Log.d("MessengerIpcClient", f0.q(new StringBuilder(string.length() + 16 + strValueOf.length()), "Finishing ", string, " with ", strValueOf));
        }
        this.f33368b.setResult(bundle);
    }

    public final void c(ur urVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String string2 = urVar.toString();
            Log.d("MessengerIpcClient", f0.q(new StringBuilder(string.length() + 14 + string2.length()), "Failing ", string, " with ", string2));
        }
        this.f33368b.setException(urVar);
    }

    public final String toString() {
        int i4 = this.f33369c;
        int length = String.valueOf(i4).length();
        int i10 = this.f33367a;
        int length2 = String.valueOf(i10).length();
        boolean zA = a();
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 19, length2, 8, String.valueOf(zA).length()) + 1);
        a4.a.t(sb2, "Request { what=", i4, " id=", i10);
        sb2.append(" oneWay=");
        sb2.append(zA);
        sb2.append("}");
        return sb2.toString();
    }
}
