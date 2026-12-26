package ue;

import android.content.Intent;
import com.mcdroid.MainActivity;
import gf.l2;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33493b;

    public /* synthetic */ s(MainActivity mainActivity, int i4) {
        this.f33492a = i4;
        this.f33493b = mainActivity;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f33492a;
        vf.r rVar = vf.r.f34459a;
        MainActivity mainActivity = this.f33493b;
        switch (i4) {
            case 0:
                Intent intent = (Intent) obj;
                int i10 = MainActivity.F;
                kotlin.jvm.internal.m.f(intent, "intent");
                mainActivity.D.a(intent);
                break;
            case 1:
                String it = (String) obj;
                int i11 = MainActivity.F;
                kotlin.jvm.internal.m.f(it, "it");
                l2 l2VarJ = mainActivity.j();
                Set set = l2.Q1;
                l2VarJ.b0(it, false);
                break;
            default:
                String it2 = (String) obj;
                int i12 = MainActivity.F;
                kotlin.jvm.internal.m.f(it2, "it");
                mainActivity.j().b0(it2, true);
                break;
        }
        return rVar;
    }
}
