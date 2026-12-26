package t1;

import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import cf.pj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f32634b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(s sVar, int i4) {
        super(1);
        this.f32633a = i4;
        this.f32634b = sVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        b1.b bVar;
        switch (this.f32633a) {
            case 0:
                kg.a aVar = (kg.a) obj;
                n0.f fVar = this.f32634b.J0;
                if (!fVar.g(aVar)) {
                    fVar.b(aVar);
                }
                return vf.r.f34459a;
            case 1:
                KeyEvent keyEvent = ((l1.b) obj).f26498a;
                long jE = pj.e(keyEvent.getKeyCode());
                if (l1.a.a(jE, l1.a.f26491h)) {
                    bVar = new b1.b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (l1.a.a(jE, l1.a.f26489f)) {
                    bVar = new b1.b(4);
                } else if (l1.a.a(jE, l1.a.f26488e)) {
                    bVar = new b1.b(3);
                } else {
                    if (l1.a.a(jE, l1.a.f26486c) ? true : l1.a.a(jE, l1.a.f26493k)) {
                        bVar = new b1.b(5);
                    } else {
                        if (l1.a.a(jE, l1.a.f26487d) ? true : l1.a.a(jE, l1.a.f26494l)) {
                            bVar = new b1.b(6);
                        } else {
                            if (l1.a.a(jE, l1.a.f26490g) ? true : l1.a.a(jE, l1.a.f26492i) ? true : l1.a.a(jE, l1.a.f26495m)) {
                                bVar = new b1.b(7);
                            } else {
                                bVar = l1.a.a(jE, l1.a.f26485b) ? true : l1.a.a(jE, l1.a.j) ? new b1.b(8) : null;
                            }
                        }
                    }
                }
                if (bVar != null) {
                    if (androidx.datastore.preferences.protobuf.l1.m(keyEvent) == 2) {
                        return Boolean.valueOf(((b1.f) this.f32634b.getFocusOwner()).b(bVar.f1813a));
                    }
                }
                return Boolean.FALSE;
            default:
                kg.a aVar2 = (kg.a) obj;
                s sVar = this.f32634b;
                Handler handler = sVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar2.invoke();
                } else {
                    Handler handler2 = sVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new p2.a(5, aVar2));
                    }
                }
                return vf.r.f34459a;
        }
    }
}
