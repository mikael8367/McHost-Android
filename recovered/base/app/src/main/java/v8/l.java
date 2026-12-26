package v8;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends tx0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f34220c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e eVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 3);
        this.f34220c = eVar;
        this.f34219b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i4 = message.what;
        if (i4 != 1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 39);
            sb2.append("Don't know how to handle this message: ");
            sb2.append(i4);
            Log.w("GoogleApiAvailability", sb2.toString());
            return;
        }
        int i10 = f.f34209a;
        e eVar = this.f34220c;
        Context context = this.f34219b;
        int iD = eVar.d(context, i10);
        int i11 = i.f34215e;
        if (iD == 1 || iD == 2 || iD == 3 || iD == 9) {
            Intent intentB = eVar.b(iD, context, "n");
            eVar.i(context, iD, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, 201326592));
        }
    }
}
