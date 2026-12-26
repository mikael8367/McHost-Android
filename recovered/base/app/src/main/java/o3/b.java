package o3;

import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Parcel;
import android.os.ResultReceiver;
import cf.pj;
import i3.f;
import java.util.Set;
import java.util.concurrent.Executor;
import kg.e;
import kotlin.jvm.internal.m;
import lf.t4;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28527a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f28528b = l.W(new Integer[]{7, 20});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f28529c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f28530d = 0;

    public static void a(ResultReceiver resultReceiver, Intent intent, String str) {
        m.f(resultReceiver, "resultReceiver");
        intent.putExtra("TYPE", str);
        intent.putExtra("ACTIVITY_REQUEST_CODE", f28529c);
        Parcel parcelObtain = Parcel.obtain();
        m.e(parcelObtain, "obtain(...)");
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        intent.putExtra("RESULT_RECEIVER", resultReceiver2);
        intent.setFlags(65536);
    }

    public static boolean b(Bundle bundle, e eVar, Executor executor, f fVar, CancellationSignal cancellationSignal) {
        if (!bundle.getBoolean("FAILURE_RESPONSE")) {
            return false;
        }
        pj.i(cancellationSignal, new t4(3, executor, fVar, eVar.invoke(bundle.getString("EXCEPTION_TYPE"), bundle.getString("EXCEPTION_MESSAGE"))));
        return true;
    }
}
