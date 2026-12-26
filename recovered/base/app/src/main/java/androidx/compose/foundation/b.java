package androidx.compose.foundation;

import s1.s0;
import u.a0;
import w.k;
import x0.l;
import x0.n;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FocusableKt$FocusableInNonTouchModeElement$1 f1108a = new s0() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
        public final boolean equals(Object obj) {
            return this == obj;
        }

        @Override // s1.s0
        public final n f() {
            return new a0();
        }

        @Override // s1.s0
        public final int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // s1.s0
        public final /* bridge */ /* synthetic */ void m(n nVar) {
        }
    };

    public static final o a(o oVar, boolean z2, k kVar) {
        return oVar.j(z2 ? new FocusableElement(kVar).j(new s0() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
            public final boolean equals(Object obj) {
                return obj == this;
            }

            @Override // s1.s0
            public final n f() {
                return new b1.o();
            }

            @Override // s1.s0
            public final int hashCode() {
                return 1739042953;
            }

            @Override // s1.s0
            public final /* bridge */ /* synthetic */ void m(n nVar) {
            }
        }) : l.f35300a);
    }
}
