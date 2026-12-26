package p2;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import l0.r;
import s1.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f29611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f29612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f29613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0.j f29614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f29616f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, kg.c cVar, l0.m mVar, u0.j jVar, int i4, View view) {
        super(0);
        this.f29611a = context;
        this.f29612b = cVar;
        this.f29613c = mVar;
        this.f29614d = jVar;
        this.f29615e = i4;
        this.f29616f = view;
    }

    @Override // kg.a
    public final Object invoke() {
        KeyEvent.Callback callback = this.f29616f;
        kotlin.jvm.internal.m.d(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        return new n(this.f29611a, this.f29612b, this.f29613c, this.f29614d, this.f29615e, (b1) callback).getLayoutNode();
    }
}
