package qf;

import android.content.Context;
import com.mcdroid.util.TrialReminderWorker;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e6 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p2 f30621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f30622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f30623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TrialReminderWorker f30624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(TrialReminderWorker trialReminderWorker, cg.c cVar) {
        super(cVar);
        this.f30624e = trialReminderWorker;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30623d = obj;
        this.f30625f |= Integer.MIN_VALUE;
        return this.f30624e.doWork(this);
    }
}
