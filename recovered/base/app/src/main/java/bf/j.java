package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f2498b;

    public /* synthetic */ j(l0 l0Var, int i4) {
        this.f2497a = i4;
        this.f2498b = l0Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        Object objI;
        switch (this.f2497a) {
            case 0:
                l0 l0Var = this.f2498b;
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                return new h0(l0Var, 1);
            case 1:
                String str = (String) obj;
                xg.h1 h1Var = this.f2498b.j;
                if (kotlin.jvm.internal.m.a(str, "Ad closed before the end.")) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.win_friend_note);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Without watching the ad to the end nothing changes.";
                        }
                    } else {
                        str = "Without watching the ad to the end nothing changes.";
                    }
                    break;
                }
                h1Var.j(str);
                return vf.r.f34459a;
            default:
                this.f2498b.j.j((String) obj);
                return vf.r.f34459a;
        }
    }
}
