package dagger.hilt.android.lifecycle;

import androidx.lifecycle.z0;
import kg.c;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HiltViewModelExtensions$addCreationCallback$1$1 extends n implements c {
    final /* synthetic */ c $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HiltViewModelExtensions$addCreationCallback$1$1(c cVar) {
        super(1);
        this.$callback = cVar;
    }

    @Override // kg.c
    public final z0 invoke(Object obj) {
        return (z0) this.$callback.invoke(obj);
    }
}
