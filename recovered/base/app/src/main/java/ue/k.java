package ue;

import bf.c2;
import com.mcdroid.MainActivity;
import dagger.hilt.internal.UnsafeCasts;
import qf.h5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33489a;

    public k(MainActivity mainActivity) {
        this.f33489a = mainActivity;
    }

    @Override // f.b
    public final void a(d.o oVar) {
        MainActivity mainActivity = this.f33489a;
        if (mainActivity.f18717c) {
            return;
        }
        mainActivity.f18717c = true;
        f0 f0Var = (f0) mainActivity.generatedComponent();
        MainActivity mainActivity2 = (MainActivity) UnsafeCasts.unsafeCast(mainActivity);
        f fVar = ((a) f0Var).f33420a;
        mainActivity2.f18719e = (c2) fVar.f33463t.get();
        mainActivity2.f18720f = (h5) fVar.f33464u.get();
    }
}
