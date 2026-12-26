package t1;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 implements View.OnDragListener, z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0.d f32584a = new z0.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q.f f32585b = new q.f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f32586c = new s1.s0() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // s1.s0
        public final n f() {
            return this.f1221a.f32584a;
        }

        @Override // s1.s0
        public final int hashCode() {
            return this.f1221a.f32584a.hashCode();
        }

        @Override // s1.s0
        public final /* bridge */ /* synthetic */ void m(n nVar) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        n6.a aVar = new n6.a(dragEvent, 23);
        int action = dragEvent.getAction();
        z0.d dVar = this.f32584a;
        switch (action) {
            case 1:
                boolean zZ0 = dVar.z0(aVar);
                q.f fVar = this.f32585b;
                fVar.getClass();
                q.a aVar2 = new q.a(fVar);
                while (aVar2.hasNext()) {
                    ((z0.d) aVar2.next()).F0(aVar);
                }
                return zZ0;
            case 2:
                dVar.E0(aVar);
                return false;
            case 3:
                return dVar.A0(aVar);
            case 4:
                dVar.B0(aVar);
                return false;
            case 5:
                dVar.C0(aVar);
                return false;
            case 6:
                dVar.D0(aVar);
                return false;
            default:
                return false;
        }
    }
}
