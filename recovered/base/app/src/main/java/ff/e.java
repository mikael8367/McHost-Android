package ff;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21751a;

    public /* synthetic */ e(int i4) {
        this.f21751a = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21751a) {
            case 0:
                a8.g gVar = f.f21752a;
                f.g(true);
                break;
            default:
                int i4 = AlarmManagerSchedulerBroadcastReceiver.f5889a;
                break;
        }
    }
}
